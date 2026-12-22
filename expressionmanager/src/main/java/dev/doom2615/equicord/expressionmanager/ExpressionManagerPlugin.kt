package dev.doom2615.equicord.expressionmanager

import android.util.Base64
import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.background
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.customEmojis
import dev.doom2615.equicord.download
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.guildPermissions
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

/** Port of Vencord's ExpressionManager (Ven, Nuckyz, thororen). */
class ExpressionManagerPlugin : Port() {
    override fun PluginScope.load() {
        fun pick(title: String, use: (Long) -> Unit) = listPage(title, "Pick a server", StoreStream.getGuilds().getGuilds().values
            .filter { guildPermissions(it.id) and (Permission.MANAGE_GUILD_EXPRESSIONS or Permission.CREATE_GUILD_EXPRESSIONS) != 0L }
            .map { guild -> Entry(guild.name) { it.closePage(); use(guild.id) } })
        menu("emoji", "Clone Emojis", MESSAGE, visible = {
            customEmojis(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()).isNotEmpty()
        }) { context ->
            val emojis = customEmojis(loadedMessage(context.channelId, context.messageId)?.content.orEmpty())
            pick("Clone ${emojis.joinToString { it.first }}") { guildId ->
                background("Clone emoji") {
                    emojis.forEach { (name, id, animated) ->
                        val type = if (animated) "gif" else "png"
                        val data = Base64.encodeToString(download("https://cdn.discordapp.com/emojis/$id.$type?size=128", 512 * 1024), Base64.NO_WRAP)
                        api.postGuildEmoji(guildId, RestAPIParams.PostGuildEmoji(name, "data:image/$type;base64,$data")).toBlocking().first()
                    }
                    toast("Added ${emojis.size} to ${guildName(guildId)}")
                }
            }
        }
        menu("sticker", "Clone Sticker", MESSAGE, visible = { !loadedMessage(it.channelId, it.messageId)?.stickers.isNullOrEmpty() }) { context ->
            val sticker = loadedMessage(context.channelId, context.messageId)?.stickers?.firstOrNull() ?: return@menu
            pick("Clone ${sticker.name}") { guildId ->
                background("Clone sticker") {
                    val bytes = download("https://media.discordapp.net/stickers/${sticker.id}.png", 512 * 1024)
                    val file = MultipartBody.Part.createFormData("file", "sticker.png", bytes.toRequestBody("image/png".toMediaType()))
                    api.postGuildSticker(guildId, sticker.name, "", sticker.name, file).toBlocking().first()
                    toast("Added to ${guildName(guildId)}")
                }
            }
        }
    }
}
