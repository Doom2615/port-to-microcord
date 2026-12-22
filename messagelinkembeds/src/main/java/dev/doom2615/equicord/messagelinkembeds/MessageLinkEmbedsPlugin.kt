package dev.doom2615.equicord.messagelinkembeds

import com.discord.api.permission.Permission
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.request
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginMessagePlacement
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.concurrent.ConcurrentHashMap

/** Port of Vencord's MessageLinkEmbeds (TheSun, Ven, RyanCaoDev). */
class MessageLinkEmbedsPlugin : Port() {
    override fun PluginScope.load() {
        val texts = ConcurrentHashMap<Long, String>()
        val asked = ConcurrentHashMap<Long, Boolean>()
        messageText("linked", "Linked messages", PluginMessagePlacement.CONTENT) { message ->
            links(message.content).take(3).mapNotNull { (channelId, messageId) ->
                val loaded = loadedMessage(channelId, messageId)
                if (loaded != null) return@mapNotNull line(loaded.author?.username, loaded.content)
                // Only ask for what the account may read.
                val readable = isDm(channelId) || permissions(channelId) and Permission.READ_MESSAGE_HISTORY != 0L
                if (readable && asked.put(messageId, true) == null) {
                    api.getChannelMessagesAround(channelId, 1, messageId).request(this) { found ->
                        found.firstOrNull { it.id == messageId }?.let {
                            texts[messageId] = line(it.author?.username, it.content)
                            ui.refreshMessages()
                        }
                    }
                }
                texts[messageId]
            }.joinToString("\n").ifEmpty { null }
        }
    }
}

private fun line(author: String?, text: String?) = "┃ $author: ${text.orEmpty().ifEmpty { "(no text)" }.take(300)}"

internal fun links(text: String): List<Pair<Long, Long>> =
    Regex("https://(?:\\w+\\.)?discord(?:app)?\\.com/channels/(?:\\d{17,20}|@me)/(\\d{17,20})/(\\d{17,20})").findAll(text)
        .map { it.groupValues[1].toLong() to it.groupValues[2].toLong() }.distinct().toList()
