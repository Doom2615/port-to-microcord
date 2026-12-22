package dev.doom2615.equicord.tidalembeds

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openUrl
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's TidalEmbeds (vmohammad). */
class TidalEmbedsPlugin : Port() {
    override fun PluginScope.load() = menu("play", "Play On TIDAL", MESSAGE, visible = {
        player(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()) != null
    }) { context -> player(loadedMessage(context.channelId, context.messageId)?.content.orEmpty())?.let { link -> runOnMainThread { it.openUrl(link) } } }
}

internal fun player(text: String): String? = Regex("https://(?:www\\.|listen\\.)?tidal\\.com/(?:browse/)?(track|album)/(\\d+)").find(text)
    ?.let { "https://embed.tidal.com/${it.groupValues[1]}s/${it.groupValues[2]}" }
