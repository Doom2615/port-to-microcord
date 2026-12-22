package dev.doom2615.equicord.forceownercrown

import android.view.View
import com.discord.stores.StoreStream
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.serverId
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's ForceOwnerCrown (D3SOX, Nickyux). */
class ForceOwnerCrownPlugin : Port() {
    override fun PluginScope.load() {
        rows(MEMBERS) { row, item ->
            if (item !is ChannelMembersListAdapter.Item.Member) return@rows
            if (StoreStream.getGuilds().getGuild(item.guildId ?: 0)?.ownerId == item.userId) {
                row.child("channel_members_list_item_group_owner_indicator")?.visibility = View.VISIBLE
            }
        }
        messageText("crown", "Server owner") { message ->
            "👑".takeIf { message.authorId != null && StoreStream.getGuilds().getGuild(message.serverId ?: 0)?.ownerId == message.authorId }
        }
    }
}
