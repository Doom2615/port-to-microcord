package dev.doom2615.equicord.showsongname

import android.widget.TextView
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.show
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ShowSongName. */
class ShowSongNamePlugin : Port() {
    override fun PluginScope.load() = rows(MEMBERS) { row, item ->
        if (item !is ChannelMembersListAdapter.Item.Member) return@rows
        val song = item.presence?.activities.orEmpty().firstOrNull { it.name == "Spotify" }?.details ?: return@rows
        (row.child("channel_members_list_item_game") as? TextView)?.takeIf { "Spotify" in it.text }?.show("🎵 $song")
    }
}
