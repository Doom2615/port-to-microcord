package dev.doom2615.equicord.whoswatching

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's WhosWatching (Fres). */
class WhosWatchingPlugin : Port() {
    override fun PluginScope.load() {
        var viewers = emptyList<Long>()
        StoreStream.getApplicationStreaming().observeStreamSpectators().each { streams ->
            viewers = streams.entries.firstOrNull { it.key.endsWith(":$myId") }?.value.orEmpty()
        }
        headerButton("viewers", "Who is watching", { "👁" }, { StoreStream.getApplicationStreaming().isScreenSharing() }) {
            listPage("Watching you", "", viewers.map { Entry(userName(it)) })
        }
    }
}
