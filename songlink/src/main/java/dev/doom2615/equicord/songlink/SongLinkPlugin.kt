package dev.doom2615.equicord.songlink

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openUrl
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's SongLink (Cooper). */
class SongLinkPlugin : Port() {
    override fun PluginScope.load() = menu("song", "Open Song Elsewhere", MESSAGE, visible = {
        songUrl(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()) != null
    }) { context ->
        songUrl(loadedMessage(context.channelId, context.messageId)?.content.orEmpty())?.let { song -> runOnMainThread { it.openUrl("https://song.link/$song") } }
    }
}

internal fun songUrl(text: String): String? = Regex(
    "https://(?:(?:open|play)\\.spotify\\.com/(?:intl-\\w+/)?(?:track|album)/\\w+|(?:music|itunes)\\.apple\\.com/[a-z]{2}/album/\\S+|" +
        "music\\.youtube\\.com/watch\\?v=[\\w-]+|(?:www\\.|listen\\.)?tidal\\.com/(?:browse/)?track/\\d+|(?:www\\.)?deezer\\.com/(?:\\w+/)?track/\\d+)",
).find(text)?.value
