package dev.doom2615.equicord.recentdmswitcher

import com.discord.stores.StoreChannels
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.openChannelId
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's RecentDMSwitcher. */
class RecentDmSwitcherPlugin : Port() {
    override fun PluginScope.load() = headerButton("recent", "Recent direct messages", { "💬" }) {
        val recent = StoreStream.getChannels().getChannelsForGuild(StoreChannels.PRIVATE_CHANNELS_ID).values
            .filter { it.id != openChannelId }.sortedByDescending { it.lastMessageId ?: 0 }.take(20)
        listPage("Recent direct messages", "", recent.map { dm -> Entry(channelName(dm.id)) { it.closePage(); open(dm.id) } })
    }
}
