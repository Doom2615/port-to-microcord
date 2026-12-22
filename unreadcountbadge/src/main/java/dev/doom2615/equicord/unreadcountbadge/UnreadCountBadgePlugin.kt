package dev.doom2615.equicord.unreadcountbadge

import android.widget.TextView
import com.discord.stores.StoreStream
import com.discord.widgets.channels.list.items.ChannelListItemTextChannel
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.concurrent.ConcurrentHashMap

/** Port of Equicord's UnreadCountBadge (Joona). */
class UnreadCountBadgePlugin : Port() {
    override fun PluginScope.load() {
        val counts = ConcurrentHashMap<Long, Int>()
        val watched = HashSet<Long>()
        rows("channels_list") { row, item ->
            if (item !is ChannelListItemTextChannel) return@rows
            val id = item.channel.id
            if (item.isUnread && watched.add(id)) StoreStream.getReadStates().observeUnreadCountForChannel(id).each { counts[id] = it }
            val name = row.child("channels_item_channel_name") as? TextView ?: return@rows
            val count = counts[id] ?: 0
            val plain = name.text.toString().substringBefore(SEPARATOR)
            name.show(if (item.isUnread && count > 0) plain + SEPARATOR + (if (count >= 50) "50+" else "$count") else plain)
        }
    }
}

private const val SEPARATOR = "  · "
