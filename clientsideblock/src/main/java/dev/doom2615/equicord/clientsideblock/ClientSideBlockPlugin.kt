package dev.doom2615.equicord.clientsideblock

import com.discord.api.channel.Channel
import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.entryMessage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ClientSideBlock (Samwich, KamiRu). */
class ClientSideBlockPlugin : Port() {
    override fun PluginScope.load() {
        val blocked = saved("blocked")
        fun has(id: Long?) = id != null && blocked.text(id.toString()) != null
        menu("block", "Hide / Show User", USER, visible = { it.userId != null && it.userId != myId }) { context ->
            val key = context.userId.toString()
            val hide = blocked.text(key) == null
            blocked.edit { if (hide) put(key, true) else remove(key) }
            toast(if (hide) "${userName(context.userId)} is hidden. Use /hiddenusers to undo." else "${userName(context.userId)} is visible")
        }
        action("hiddenusers", "Show or unhide people") {
            listPage("Hidden people", "Tap one to unhide", blocked.keys().map { key ->
                Entry(userName(key.toLongOrNull())) {
                    blocked.edit { remove(key) }
                    it.closePage()
                }
            })
        }
        rows("chat_list_recycler") { row, item -> row.hide(has(entryMessage(item)?.author?.id)) }
        rows(MEMBERS) { row, item -> row.hide(item is ChannelMembersListAdapter.Item.Member && has(item.userId)) }
        rows("channels_list") { row, item ->
            row.hide(item is ChannelListItemPrivate && item.channel.type == Channel.DM && has(item.channel.recipients?.firstOrNull()?.id))
        }
    }
}
