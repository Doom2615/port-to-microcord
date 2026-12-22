package dev.doom2615.equicord

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import com.discord.api.channel.Channel
import com.discord.api.message.LocalAttachment
import com.discord.api.message.MessageReference
import com.discord.api.message.embed.MessageEmbed
import com.discord.api.sticker.Sticker
import com.discord.api.voice.state.VoiceState
import com.discord.models.message.Message
import com.discord.models.user.User
import com.discord.api.presence.ClientStatus
import com.discord.stores.Dispatcher
import com.discord.stores.StoreStream
import com.discord.stores.UserSettings
import com.discord.stores.updates.ObservationDeckProvider
import com.discord.utilities.attachments.UploadAttachment
import com.discord.utilities.rest.RestAPI
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.PluginUi
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import android.media.MediaPlayer
import com.discord.api.user.UserProfile
import com.discord.models.domain.ModelCustomStatusSetting
import com.discord.models.domain.ModelUserRelationship
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLConnection
import java.net.URLEncoder
import org.json.JSONObject
import rx.Observable
import rx.schedulers.Schedulers

val api get() = RestAPI.api
val myId: Long get() = StoreStream.getUsers().getMe().id
val openChannelId: Long get() = StoreStream.getChannelsSelected().getId()
fun channel(id: Long?): Channel? = id?.let { StoreStream.getChannels().getChannel(it) }
fun user(id: Long?): User? = id?.let { StoreStream.getUsers().getUsers()[it] }
fun userName(id: Long?): String = user(id)?.let { it.globalName ?: it.username } ?: id.toString()
fun guildName(id: Long?): String = id?.let { StoreStream.getGuilds().getGuild(it)?.name } ?: "Direct Messages"

fun channelName(id: Long?): String {
    val channel = channel(id) ?: return id.toString()
    val people = channel.recipients.orEmpty().joinToString { it.globalName ?: it.username }
    return channel.name?.takeIf(String::isNotEmpty) ?: people.ifEmpty { channel.id.toString() }
}

fun isDm(id: Long?): Boolean = channel(id)?.type.let { it == Channel.DM || it == Channel.GROUP_DM }

fun voiceStates(): List<VoiceState> = StoreStream.getVoiceStates().get().values.flatMap { it.values }

/** The receive hook also runs for edits and embeds; this is only true for a message sent just now. */
fun isNewMessage(messageId: Long, now: Long = System.currentTimeMillis()) = now - snowflakeTime(messageId) < 60_000

/** New messages from other people, once each. */
fun PluginScope.onNewMessage(block: (Message) -> Unit) {
    val seen = RecentIds()
    ui.registerMessageInterceptor(pluginMessageInterceptor("new_messages", PluginMessageInterceptionType.RECEIVE, transform = {
        if (isNewMessage(it.id) && it.author?.id != myId && seen.add(it.id)) guard { block(it) }
        it
    }))
}

fun messageLink(guildId: Long?, channelId: Long, messageId: Long? = null) =
    "https://discord.com/channels/${guildId?.takeIf { it > 0 } ?: "@me"}/$channelId${messageId?.let { "/$it" }.orEmpty()}"

/** Opens a channel or message. Microcord handles discord.com channel links itself. */
fun PluginScope.open(channelId: Long, messageId: Long? = null) = runOnMainThread {
    val link = messageLink(channel(channelId)?.guildId, channelId, messageId)
    it.startActivity(
        Intent(Intent.ACTION_VIEW, Uri.parse(link)).setPackage(it.packageName).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
    )
}

/** Runs a request off the main thread; a failure shows as a toast. */
fun <T> Observable<T>.request(scope: PluginScope, done: (T) -> Unit = {}) {
    subscribeOn(Schedulers.io()).subscribe({ done(it) }, { scope.toast("Request failed: ${it.message}") })
}

fun sendText(
    channelId: Long,
    text: String,
    stickers: List<Sticker>? = null,
    reference: MessageReference? = null,
    flags: Long? = null,
) {
    StoreStream.getMessages().sendMessage(
        channelId = channelId,
        author = StoreStream.getUsers().getMe(),
        content = text,
        stickers = stickers,
        messageReference = reference,
        guildId = channel(channelId)?.guildId?.takeIf { it > 0 },
        flags = flags,
    ).subscribe({}, {})
}

fun onMain(block: () -> Unit) {
    Handler(Looper.getMainLooper()).post { guard(block) }
}

/** Embed transformers came after the published SDK, so they are reached by name. */
@Suppress("UNCHECKED_CAST")
fun PluginScope.embeds(transform: (Message, MessageEmbed, Int) -> MessageEmbed) {
    val factory = Class.forName("dev.mantikafasi.manticord.plugins.api.PluginEmbedTransformerExtensionsKt")
        .methods.first { it.name == "pluginEmbedTransformer" }
    val transformer = factory.invoke(null, "embeds", transform, { _: Any -> })
    PluginUi::class.java.methods.first { it.name == "registerEmbedTransformer" }.invoke(ui, transformer)
}

/** A small JSON object kept in the plugin's own storage. */
class Saved(private val file: File) {
    private var json = runCatching { JSONObject(file.readText()) }.getOrElse { JSONObject() }

    @Synchronized fun <T> read(block: (JSONObject) -> T): T = block(json)

    @Synchronized fun edit(block: JSONObject.() -> Unit) {
        json.block()
        val next = File(file.path + ".new")
        next.writeText(json.toString())
        check(next.renameTo(file)) { "Could not save ${file.name}" }
    }

    fun keys(): List<String> = read { it.keys().asSequence().toList() }
    fun text(key: String): String? = read { if (it.has(key)) it.optString(key) else null }
}

fun PluginScope.saved(name: String = "data") = Saved(File(storage.filesDir, "$name.json"))

/** Sends [body] and returns the answer's text; [method] is GET when there is no body. */
fun http(
    url: String,
    body: String? = null,
    headers: Map<String, String> = emptyMap(),
    method: String = if (body == null) "GET" else "POST",
): String {
    val connection = URL(url).openConnection() as HttpURLConnection
    try {
        connection.connectTimeout = 10_000
        connection.readTimeout = 20_000
        connection.requestMethod = method
        for ((name, value) in headers) connection.setRequestProperty(name, value)
        if (body != null) {
            connection.doOutput = true
            if ("Content-Type" !in headers) connection.setRequestProperty("Content-Type", "application/json")
            connection.outputStream.use { it.write(body.toByteArray()) }
        }
        check(connection.responseCode in 200..299) { "HTTP ${connection.responseCode}" }
        return connection.inputStream.use { it.readBytes() }.decodeToString()
    } finally {
        connection.disconnect()
    }
}

fun Context.px(dp: Int): Int = (dp * (resources?.displayMetrics?.density ?: 1f)).toInt()

fun avatarUrl(user: User, size: Int = 256): String = user.avatar?.let {
    "https://cdn.discordapp.com/avatars/${user.id}/$it.png?size=$size"
} ?: "https://cdn.discordapp.com/embed/avatars/${(user.id ushr 22) % 6}.png"

/** Switches the user's status while something is going on and puts the old one back after. */
class StatusSwap {
    private var before: ClientStatus? = null

    @Synchronized fun set(on: Boolean, status: String) {
        val current = UserSettings.status.get()
        val wanted = ClientStatus.valueOf(status)
        if (on && before == null && current != ClientStatus.INVISIBLE && current != wanted) {
            before = current
            UserSettings.status.set(wanted)
        } else if (!on) {
            // Left alone when the user picked another status in the meantime.
            before?.takeIf { current == wanted }?.let { UserSettings.status.set(it) }
            before = null
        }
    }
}

val STATUSES = listOf("DND" to "Do Not Disturb", "IDLE" to "Idle", "INVISIBLE" to "Invisible", "ONLINE" to "Online")

/** Who is in the user's own voice channel, without the user. */
fun myVoiceChannel(): Long? = StoreStream.getVoiceChannelSelected().getSelectedVoiceChannelId().takeIf { it > 0 }

fun joinVoice(channelId: Long) {
    StoreStream.getVoiceChannelSelected().selectVoiceChannel(channelId).subscribe({}, {})
}

/** Every change in who is in which voice channel. */
fun observeVoice(): Observable<Map<Long, VoiceState>> = ObservationDeckProvider.get()
    .connectRx(StoreStream.getVoiceStates()) { voiceStates().associateBy { it.userId } }

fun setCustomStatus(text: String, expiresAt: Long?) {
    val end = expiresAt?.let {
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }.format(Date(it))
    }
    StoreStream.getUserSettings().updateCustomStatus(ModelCustomStatusSetting(text, null, null, end)).subscribe({}, {})
}

/** "1h30m" in milliseconds, or null when it is not a length of time. */
fun duration(text: String): Long? {
    val units = mapOf('s' to 1_000L, 'm' to 60_000L, 'h' to 3_600_000L, 'd' to 86_400_000L)
    val clean = text.lowercase().filterNot(Char::isWhitespace)
    if (!clean.matches(Regex("(\\d{1,6}[smhd])+"))) return null
    return Regex("(\\d+)([smhd])").findAll(clean).sumOf { it.groupValues[1].toLong() * units.getValue(it.groupValues[2][0]) }
}

/** The two largest units of a length of time: "2d 3h". */
fun length(ms: Long): String {
    val minutes = ms / 60_000
    val parts = listOf("d" to minutes / 1440, "h" to minutes / 60 % 24, "m" to minutes % 60).filter { it.second > 0 }
    return parts.take(2).joinToString(" ") { "${it.second}${it.first}" }.ifEmpty { "under 1m" }
}

fun playSound(source: String, volume: Float = 1f) = onMain {
    MediaPlayer().apply {
        setDataSource(source)
        setVolume(volume, volume)
        setOnPreparedListener { it.start() }
        setOnCompletionListener { it.release() }
        setOnErrorListener { player, _, _ -> player.release(); true }
        prepareAsync()
    }
}

/** Runs [block] on the thread that owns Microcord's data, which its handle… functions insist on. */
fun onStoreThread(block: () -> Unit) {
    val store = StoreStream.getMessages()
    val field = store.javaClass.declaredFields.first { it.type == Dispatcher::class.java }
    field.isAccessible = true
    (field.get(store) as Dispatcher).schedule { guard(block) }
}

/** Calls [name] on [target], leaving parameters added in other Microcord versions empty. */
@Suppress("UNCHECKED_CAST")
fun <T> call(target: Any, name: String, vararg arguments: Any?): T {
    val method = target.javaClass.methods.filter { it.name == name && it.parameterTypes.size >= arguments.size }
        .minByOrNull { it.parameterTypes.size } ?: error("This Microcord version has no $name")
    method.isAccessible = true
    return method.invoke(target, *arguments.copyOf(method.parameterTypes.size)) as T
}

/** A request body with only [name] set. Its Kotlin constructor differs between Microcord versions, the empty Java one does not. */
fun <T : Any> Class<T>.filled(name: String, value: Any?): T = getDeclaredConstructor().newInstance().also { body ->
    getDeclaredField(name).also { it.isAccessible = true }.set(body, value)
}

fun react(scope: PluginScope, message: Message, emoji: String) =
    call<Observable<Any?>>(api, "addReaction", message.channelId, message.id, URLEncoder.encode(emoji, "UTF-8")).request(scope)

fun friendIds(): Set<Long> = StoreStream.getUserRelationships().getRelationships()
    .filterValues { it == ModelUserRelationship.TYPE_FRIEND }.keys

fun permissions(channelId: Long?): Long = StoreStream.getPermissions().getPermissionsByChannel()[channelId] ?: 0

fun guildPermissions(guildId: Long?): Long = StoreStream.getPermissions().getGuildPermissions()[guildId] ?: 0

fun profile(userId: Long?): UserProfile? = userId?.let { StoreStream.getUserProfiles().getUserProfile(it) }

/** The text of every custom emoji in [content], as name to ID, with whether it moves. */
fun customEmojis(content: String): List<Triple<String, String, Boolean>> = Regex("<(a?):(\\w+):(\\d+)>").findAll(content)
    .map { Triple(it.groupValues[2], it.groupValues[3], it.groupValues[1] == "a") }.distinct().toList()

/** The first picture or GIF of a message: an uploaded file, or the link of an embed. */
fun mediaLink(message: Message?): String? = message?.attachments?.firstOrNull { it.width != null }?.url
    ?: message?.embeds?.firstOrNull { it.video != null || it.image != null || it.thumbnail != null }?.url

private fun typeOf(name: String) = URLConnection.guessContentTypeFromName(name) ?: "application/octet-stream"

/** Sends a file from the app's own storage. */
fun PluginScope.sendFile(channelId: Long, file: File, name: String) {
    val upload = UploadAttachment(file.lastModified(), Uri.fromFile(file), name, false, typeOf(name), file.length(), false)
    StoreStream.getMessages().sendMessage(
        channelId = channelId,
        author = StoreStream.getUsers().getMe(),
        content = "",
        attachments = listOf(upload),
        guildId = channel(channelId)?.guildId?.takeIf { it > 0 },
    ).subscribe({}, { toast("Could not send $name") })
}

private const val MAX_COPY = 25L * 1024 * 1024

/**
 * Renames files as they are sent, and rewrites them with [change] when the name changed. Microcord
 * takes the name from the file itself, so each one is copied under its new name first.
 */
fun PluginScope.uploads(
    change: (InputStream, String, OutputStream) -> Unit = { input, _, output -> input.copyTo(output) },
    rename: (LocalAttachment, String) -> String,
) {
    ui.registerMessageInterceptor(pluginMessageInterceptor("uploads", PluginMessageInterceptionType.SEND, transform = { message ->
        val files = message.localAttachments
        if (files.isNullOrEmpty()) return@pluginMessageInterceptor message
        val folder = File(storage.cacheDir, "uploads").apply { mkdirs() }
        // Copies of earlier messages; an hour is enough for the slowest upload.
        folder.listFiles().orEmpty().filter { System.currentTimeMillis() - it.lastModified() > 3_600_000 }.forEach { it.delete() }
        val changed = files.map { file ->
            val name = rename(file, file.displayName)
            // Voice messages carry their length and waveform, and must stay as they are.
            if (name == file.displayName || file.waveform != null || (file.size ?: 0) > MAX_COPY) return@map file
            runCatching {
                val copy = File(folder, "${System.nanoTime()}-${safeName(name)}")
                checkNotNull(applicationContext.contentResolver.openInputStream(Uri.parse(file.uriString))).use { input ->
                    copy.outputStream().use { change(input, file.displayName, it) }
                }
                file.copy(uriString = Uri.fromFile(copy).toString(), displayName = name, mimeType = typeOf(name), size = copy.length())
            }.getOrElse { file }
        }
        if (changed == files) message else message.copy(localAttachments = changed)
    }))
}
