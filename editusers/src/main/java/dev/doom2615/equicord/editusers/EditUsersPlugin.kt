package dev.doom2615.equicord.editusers

import android.graphics.Color
import android.view.View
import android.widget.TextView
import com.discord.api.channel.Channel
import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import com.discord.widgets.channels.list.items.ChannelListItemVoiceUser
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import com.discord.widgets.chat.list.entries.MessageEntry
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.eachView
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.setNameColor
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's EditUsers (Ven). */
class EditUsersPlugin : Port() {
    override fun PluginScope.load() {
        val names = saved("names")
        val colors = saved("colors")
        menu("name", "Edit Name", USER, visible = { it.userId != null }) { context ->
            val key = context.userId.toString()
            askText("Name", "Empty for the real name", names.text(key).orEmpty()) { name ->
                names.edit { if (name.isBlank()) remove(key) else put(key, name.trim()) }
            }
        }
        menu("color", "Edit Name Color", USER, visible = { it.userId != null }) { context ->
            val key = context.userId.toString()
            askText("Name color", "Like #ff8800, empty for the real color", colors.text(key).orEmpty()) { text ->
                val color = text.trim()
                if (color.isNotEmpty() && runCatching { Color.parseColor(color) }.isFailure) toast("That is not a color")
                else colors.edit { if (color.isEmpty()) remove(key) else put(key, color) }
            }
        }
        fun edit(view: View?, id: Long?) {
            if (view !is TextView || id == null) return
            names.text(id.toString())?.let(view::show)
            colors.text(id.toString())?.let { view.setNameColor(Color.parseColor(it)) }
        }
        rows("chat_list_recycler") { row, item ->
            if (item !is MessageEntry) return@rows
            edit(row.child("chat_list_adapter_item_text_name"), item.message.author?.id)
            edit(row.child("chat_list_adapter_item_text_decorator_reply_name"), item.message.referencedMessage?.author?.id)
        }
        rows("channels_list") { row, item ->
            when (item) {
                is ChannelListItemPrivate -> if (item.channel.type == Channel.DM) edit(row.child("channels_list_item_private_name"), item.channel.recipients?.firstOrNull()?.id)
                is ChannelListItemVoiceUser -> edit(row.child("channels_item_voice_user_name"), item.user.id)
            }
        }
        rows(MEMBERS) { row, item ->
            if (item is ChannelMembersListAdapter.Item.Member) {
                val name = row.child("channel_members_list_item_name")
                name?.eachView { if (it is TextView && it.text.toString() in listOf(item.name, names.text(item.userId.toString()))) edit(it, item.userId) }
            }
        }
    }
}
