package dev.doom2615.equicord.colorsighted

import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.OvalShape
import android.view.View
import com.discord.api.presence.ClientStatus
import com.discord.models.presence.Presence
import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.over
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's ColorSighted (lewisakura). */
class ColorSightedPlugin : Port() {
    override fun PluginScope.load() {
        fun dot(view: View?, presence: Presence?) {
            val color = when (presence?.status) {
                ClientStatus.ONLINE -> 0xFF23A55A.toInt()
                ClientStatus.IDLE -> 0xFFF0B232.toInt()
                ClientStatus.DND -> 0xFFF23F43.toInt()
                else -> 0xFF80848E.toInt()
            }
            val current = view?.foreground as? ShapeDrawable
            if (view != null && current?.paint?.color != color) view.over(ShapeDrawable(OvalShape()).apply { paint.color = color })
        }
        rows(MEMBERS) { row, item ->
            if (item is ChannelMembersListAdapter.Item.Member) dot(row.child("channel_members_list_item_presence"), item.presence)
        }
        rows("channels_list") { row, item ->
            if (item is ChannelListItemPrivate) dot(row.child("channel_list_item_private_status"), item.presence)
        }
    }
}
