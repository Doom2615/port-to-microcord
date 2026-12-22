package dev.doom2615.equicord.previewmessage

import com.discord.api.utcdatetime.UtcDateTime
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.composerButton
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.onStoreThread
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's PreviewMessage (Aria). */
class PreviewMessagePlugin : Port() {
    override fun PluginScope.load() = composerButton("preview", "Preview message", "👁") { composer ->
        val text = composer.text.toString()
        if (text.isBlank()) return@composerButton
        val me = StoreStream.getUsers().getMe()
        // A local message is drawn by the app itself, exactly like a sent one, and never leaves the phone.
        val id = (System.currentTimeMillis() - 1420070400000L) shl 22
        val template = StoreStream.getMessages().getMessages(composer.channel.channelId).lastOrNull { it.author?.id == me.id }
        if (template == null) {
            dialogs.alert("Preview", text)
        } else {
            val preview = template.copy(
                id = id, nonce = id.toString(), content = text, attachments = emptyList(), embeds = emptyList(),
                stickers = emptyList(), reactions = null, messageReference = null, referencedMessage = null,
                editedTimestamp = null, timestamp = UtcDateTime(System.currentTimeMillis()), flags = 64L,
            )
            onStoreThread { StoreStream.getMessages().handleLocalMessageCreate(preview) }
            later(20_000) { onStoreThread { StoreStream.getMessages().deleteLocalMessage(preview.channelId, id.toString()) } }
        }
    }
}
