package dev.doom2615.equicord.repeatmessages

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.sendText
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's RepeatMessages (Tolgchu). */
class RepeatMessagesPlugin : Port() {
    override fun PluginScope.load() = menu("repeat", "Repeat", MESSAGE, visible = { context ->
        loadedMessage(context.channelId, context.messageId)?.let { !it.content.isNullOrEmpty() || !it.stickers.isNullOrEmpty() } == true
    }) { context ->
        val message = loadedMessage(context.channelId, context.messageId) ?: return@menu
        // Someone else's custom emojis may need Nitro; then Discord sends them as text.
        sendText(message.channelId, message.content.orEmpty())
    }
}
