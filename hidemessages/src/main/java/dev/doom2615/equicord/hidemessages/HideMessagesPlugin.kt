package dev.doom2615.equicord.hidemessages

import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.entryMessage
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.menu
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's HideMessages (Hanzy). */
class HideMessagesPlugin : Port() {
    override fun PluginScope.load() {
        val hidden = HashSet<Long>()
        menu("message", "Hide Message", MESSAGE, visible = { it.messageId != null }) { hidden.add(it.messageId!!) }
        menu("dm", "Hide Until Restart", CHANNEL, visible = { isDm(it.channelId) }) { hidden.add(it.channelId!!) }
        rows("chat_list_recycler") { row, item -> row.hide(entryMessage(item)?.id in hidden) }
        rows("channels_list") { row, item -> row.hide((item as? ChannelListItemPrivate)?.channel?.id in hidden) }
    }
}
