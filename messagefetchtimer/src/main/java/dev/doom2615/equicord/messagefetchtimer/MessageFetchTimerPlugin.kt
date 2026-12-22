package dev.doom2615.equicord.messagefetchtimer

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's MessageFetchTimer (GroupXyz). */
class MessageFetchTimerPlugin : Port() {
    override fun PluginScope.load() {
        var start = 0L
        var took = 0L
        StoreStream.getMessagesLoader().observeChannelMessagesLoading().each { loading ->
            if (loading) start = System.currentTimeMillis() else if (start > 0) { took = System.currentTimeMillis() - start; start = 0 }
        }
        headerButton("timer", "Message load time", { "${took}ms" }, { took > 0 }) { toast("The last messages took $took ms to load") }
    }
}
