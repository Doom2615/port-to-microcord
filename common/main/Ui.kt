package dev.doom2615.equicord

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.text.Spannable
import android.widget.TextView
import android.widget.Toast
import com.discord.models.message.Message
import com.discord.stores.StoreStream
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuContext
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginMessageContext
import dev.mantikafasi.manticord.plugins.api.PluginMessagePlacement
import dev.mantikafasi.manticord.plugins.api.PluginMessageViews
import dev.mantikafasi.manticord.plugins.api.PluginProfileContext
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginContextMenuItem
import dev.mantikafasi.manticord.plugins.api.pluginMessageContribution
import dev.mantikafasi.manticord.plugins.api.pluginMessageDecorator
import dev.mantikafasi.manticord.plugins.api.pluginProfileContribution
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

private const val DISCORD_EPOCH = 1420070400000L

/** When the snowflake [id] was created, in Unix milliseconds. */
fun snowflakeTime(id: Long): Long = (id ushr 22) + DISCORD_EPOCH

/** "a=1; b=2" as a map. */
fun parsePairs(text: String): Map<String, String> = text.split(";").mapNotNull { entry ->
    val key = entry.substringBefore('=', "").trim()
    val value = entry.substringAfter('=', "").trim()
    if (key.isEmpty() || value.isEmpty()) null else key to value
}.toMap()

fun parseList(text: String): List<String> = text.split(",").map(String::trim).filter(String::isNotEmpty)

fun loadedMessage(channelId: Long?, messageId: Long?): Message? =
    if (channelId == null || messageId == null) null else StoreStream.getMessages().getMessage(channelId, messageId)

fun PluginScope.menu(
    id: String,
    title: String,
    vararg surfaces: PluginContextMenuSurface,
    visible: (PluginContextMenuContext) -> Boolean = { true },
    onClick: (PluginContextMenuContext) -> Unit,
) {
    ui.registerContextMenuItem(
        pluginContextMenuItem(id, title, *surfaces, onClick = onClick) { isVisible = visible },
    )
}

/** The message's server, or null in DMs. Messages loaded from history carry no server ID, their channel does. */
val PluginMessageContext.serverId: Long?
    get() = (guildId ?: StoreStream.getChannels().getChannel(channelId)?.guildId)?.takeIf { it > 0 }

/** Colors a name, dropping the role gradient that would otherwise hide the color. */
fun TextView.setNameColor(color: Int) {
    paint?.shader = null
    setTextColor(color)
}

/** Redraws the chat when a setting changes, so it shows without scrolling away and back. */
private fun PluginScope.refreshOnChange() {
    settings.observeChanges().subscribe({ ui.refreshMessages() }, {})
}

fun PluginScope.decorate(block: (PluginMessageViews, PluginMessageContext) -> Unit) {
    refreshOnChange()
    ui.registerMessageDecorator(pluginMessageDecorator("decorate", decorate = block))
}

/** A line of text on a message, shown when [text] is not null. */
fun PluginScope.messageText(
    id: String,
    title: String,
    placement: PluginMessagePlacement = PluginMessagePlacement.HEADER,
    text: (PluginMessageContext) -> String?,
) {
    refreshOnChange()
    ui.registerMessage(
        pluginMessageContribution(id, title, placement, { context ->
            TextView(context).apply {
                textSize = 12f
                alpha = 0.7f
                setPadding((4 * (context.resources?.displayMetrics?.density ?: 1f)).toInt(), 0, 0, 0)
            }
        }) {
            isVisible = { text(it) != null }
            bind = { view, message -> (view as TextView).text = text(message).orEmpty() }
        },
    )
}

/** A profile section holding one block of text, shown when [text] is not null. */
fun PluginScope.profileText(id: String, title: String, text: (PluginProfileContext) -> String?) {
    ui.registerProfile(
        pluginProfileContribution(id, title, { context -> TextView(context).apply { textSize = 14f } }) {
            isVisible = { text(it) != null }
            bind = { view, profile ->
                (view as TextView).setTextColor(profile.primaryTextColor)
                view.text = "$title\n${text(profile).orEmpty()}"
            }
        },
    )
}

/** Adds [span] over [range] of the view's text, keeping the spans the app put there. */
fun TextView.addSpan(range: IntRange, span: Any) {
    if (text !is Spannable) setText(text, TextView.BufferType.SPANNABLE)
    (text as? Spannable)?.setSpan(span, range.first, range.last + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
    invalidate()
}

fun Context.openUrl(url: String) {
    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
}

fun PluginScope.toast(text: String) = runOnMainThread { Toast.makeText(it, text, Toast.LENGTH_LONG).show() }

/** A dialog with [text] and a button that copies it. */
fun PluginScope.showText(title: String, text: String) {
    dialogs.confirm(title, text, "Copy") { applicationContext.copyToClipboard(text) }
}

/** Runs [block] off the main thread, reporting a failure in a dialog. */
fun PluginScope.background(title: String, block: () -> Unit) {
    thread(name = title) {
        runCatching(block).onFailure { dialogs.alert(title, it.message ?: "Something went wrong") }
    }
}

/** At most [limit] bytes of [url]; fails past that so a large file cannot exhaust memory. */
fun download(url: String, limit: Int): ByteArray {
    val connection = URL(url).openConnection() as HttpURLConnection
    try {
        connection.connectTimeout = 10_000
        connection.readTimeout = 20_000
        check(connection.responseCode == 200) { "Download failed: HTTP ${connection.responseCode}" }
        val out = java.io.ByteArrayOutputStream()
        val buffer = ByteArray(16 * 1024)
        connection.inputStream.use { input ->
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                check(out.size() + read <= limit) { "The file is too large" }
                out.write(buffer, 0, read)
            }
        }
        return out.toByteArray()
    } finally {
        connection.disconnect()
    }
}

/** Remembers the last [capacity] IDs; [add] is false for one already seen. */
class RecentIds(private val capacity: Int = 500) {
    private val ids = LinkedHashSet<Long>()

    @Synchronized fun add(id: Long): Boolean {
        if (!ids.add(id)) return false
        if (ids.size > capacity) ids.remove(ids.first())
        return true
    }
}
