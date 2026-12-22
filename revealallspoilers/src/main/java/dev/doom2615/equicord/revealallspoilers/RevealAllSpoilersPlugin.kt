package dev.doom2615.equicord.revealallspoilers

import com.discord.models.message.Message
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's RevealAllSpoilers (whqwert). */
class RevealAllSpoilersPlugin : Port() {
    override fun PluginScope.load() {
        fun reveal(message: Message) {
            val state = StoreStream.getMessageState()
            repeat(message.content.orEmpty().split("||").size / 2) { state.revealSpoiler(message.id, it) }
            val media = message.attachments.orEmpty().size + message.embeds.orEmpty().size
            repeat(media) { state.revealSpoilerEmbed(message.id, it) }
        }
        fun hasSpoiler(message: Message) = message.content.orEmpty().contains("||") ||
            message.attachments.orEmpty().any { it.filename.startsWith("SPOILER_") }
        menu("one", "Reveal Spoilers", MESSAGE, visible = {
            loadedMessage(it.channelId, it.messageId)?.let(::hasSpoiler) == true
        }) { context -> loadedMessage(context.channelId, context.messageId)?.let(::reveal) }
        menu("all", "Reveal All Spoilers In Chat", MESSAGE) { context ->
            StoreStream.getMessages().getMessages(context.channelId ?: return@menu).filter(::hasSpoiler).forEach(::reveal)
        }
    }
}
