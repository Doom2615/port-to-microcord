package dev.doom2615.equicord.noroleheaders

import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's NoRoleHeaders (Samwich). */
class NoRoleHeadersPlugin : Port() {
    override fun PluginScope.load() = rows(MEMBERS) { row, item ->
        row.hide(item is ChannelMembersListAdapter.Item.RoleHeader)
    }
}
