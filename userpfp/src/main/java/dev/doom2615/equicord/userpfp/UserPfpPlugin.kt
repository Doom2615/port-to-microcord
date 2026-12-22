package dev.doom2615.equicord.userpfp

import android.view.View
import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import com.discord.widgets.channels.list.items.ChannelListItemVoiceUser
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import com.discord.widgets.chat.list.entries.MessageEntry
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.http
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.show
import dev.doom2615.equicord.showOver
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope
import org.json.JSONObject

private const val DATABASE = "https://userpfp.github.io/UserPFP/source/data.json"

/** Port of Equicord's UserPFP (nexpid, thororen). */
class UserPfpPlugin : Port() {
    override fun PluginScope.load() {
        val own = saved("own")
        var shared = emptyMap<String, String>()
        background("UserPFP") { shared = avatars(http(DATABASE)) }
        menu("set", "Set Local Avatar", USER, visible = { it.userId != null }) { context ->
            val key = context.userId.toString()
            askText("Picture link", "Empty for the real avatar", own.text(key).orEmpty()) { link ->
                own.edit { if (link.isBlank()) remove(key) else put(key, link.trim()) }
            }
        }
        fun show(view: View?, userId: Long?) {
            if (view == null) return
            val url = userId?.let { own.text("$it") ?: shared["$it"] }
            view.showOver(url, round = true)
        }
        rows("chat_list_recycler") { row, item -> if (item is MessageEntry) show(row.child("chat_list_adapter_item_text_avatar"), item.message.author?.id) }
        rows(MEMBERS) { row, item ->
            if (item is ChannelMembersListAdapter.Item.Member) show(row.child("channel_members_list_item_avatar"), item.userId)
        }
        rows("channels_list") { row, item ->
            when (item) {
                is ChannelListItemPrivate -> show(row.child("channels_list_item_private_avatar"), item.channel.recipients?.singleOrNull()?.id)
                is ChannelListItemVoiceUser -> show(row.child("channels_item_voice_user_avatar"), item.user.id)
            }
        }
    }
}

internal fun avatars(json: String): Map<String, String> {
    val list = JSONObject(json).getJSONObject("avatars")
    return list.keys().asSequence().associateWith { list.getString(it) }.filterValues { it.startsWith("https://") }
}
