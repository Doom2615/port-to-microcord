package dev.doom2615.equicord.richmagnetlinks

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.openUrl
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginMessagePlacement
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.net.URLDecoder

/** Port of Equicord's RichMagnetLinks. */
class RichMagnetLinksPlugin : Port() {
    override fun PluginScope.load() {
        messageText("magnet", "Magnet links", PluginMessagePlacement.CONTENT) { message -> magnets(message.content).joinToString("\n") { "🧲 ${name(it)}" }.ifEmpty { null } }
        menu("open", "Open Magnet Link", MESSAGE, visible = { magnets(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()).isNotEmpty() }) { context ->
            val link = magnets(loadedMessage(context.channelId, context.messageId)?.content.orEmpty()).first()
            runOnMainThread { app -> runCatching { app.openUrl(link) }.onFailure { toast("No torrent app is installed") } }
        }
    }
}

internal fun magnets(text: String) = Regex("magnet:\\?[^\\s<>]*xt=urn:[^\\s<>]+").findAll(text).map { it.value }.toList()

internal fun name(link: String): String = Regex("[?&]dn=([^&]+)").find(link)?.groupValues?.get(1)?.let { URLDecoder.decode(it, "UTF-8") } ?: "Torrent"
