package dev.doom2615.equicord.cleanerchannelgroups

import com.discord.widgets.channels.list.items.ChannelListItemCategory
import com.discord.widgets.channels.list.items.ChannelListItemTextChannel
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CleanerChannelGroups. */
class CleanerChannelGroupsPlugin : Port() {
    override fun PluginScope.load() {
        val collapsed = HashMap<Long, Boolean>()
        rows("channels_list") { row, item ->
            if (item is ChannelListItemCategory) collapsed[item.channel.id] = item.isCollapsed
            // The category scrolls away before its channels do, so its state is remembered.
            row.hide(item is ChannelListItemTextChannel && !item.selected && collapsed[item.channel.parentId] == true)
        }
    }
}
