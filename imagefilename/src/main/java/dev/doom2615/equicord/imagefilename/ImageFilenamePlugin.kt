package dev.doom2615.equicord.imagefilename

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.mantikafasi.manticord.plugins.api.PluginMessagePlacement
import dev.mantikafasi.manticord.plugins.api.PluginScope

private val IMAGE = setOf("png", "jpg", "jpeg", "gif", "webp", "avif")

/** Port of Vencord's ImageFilename (Ven). */
class ImageFilenamePlugin : Port() {
    override fun PluginScope.load() = messageText("names", "Image names", PluginMessagePlacement.CONTENT) { context ->
        loadedMessage(context.channelId, context.messageId)?.attachments.orEmpty().map { it.filename }
            .filter { it.substringAfterLast('.').lowercase() in IMAGE }.joinToString("\n").ifEmpty { null }
    }
}
