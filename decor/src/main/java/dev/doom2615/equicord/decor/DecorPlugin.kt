package dev.doom2615.equicord.decor

import android.view.View
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import com.discord.widgets.chat.list.entries.MessageEntry
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.http
import dev.doom2615.equicord.show
import dev.doom2615.equicord.showOver
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import kotlin.concurrent.thread
import org.json.JSONArray
import org.json.JSONObject

private const val HOST = "https://decor.fieryflames.dev/api"

/** Port of Vencord's Decor (FieryFlames). */
class DecorPlugin : Port() {
    override fun PluginScope.load() {
        val hashes = ConcurrentHashMap<Long, String>()
        val asked = HashSet<Long>()
        val waiting = HashSet<Long>()
        // One request for everyone who came into view, not one per row.
        every(1_500) {
            val ids = synchronized(waiting) { waiting.take(50).also { waiting.removeAll(it.toSet()) } }
            if (ids.isEmpty()) return@every
            thread {
                runCatching {
                    val list = URLEncoder.encode(JSONArray(ids.map(Long::toString)).toString(), "UTF-8")
                    val answer = JSONObject(http("$HOST/users?ids=$list"))
                    answer.keys().forEach { id -> if (!answer.isNull(id)) hashes[id.toLong()] = answer.getString(id) }
                }
            }
        }
        fun show(view: View?, userId: Long?) {
            if (view == null || userId == null) return
            if (asked.add(userId)) synchronized(waiting) { waiting.add(userId) }
            view.showOver(hashes[userId]?.let { "https://ugc.decor.fieryflames.dev/${it.removePrefix("a_")}.png" }, round = false)
        }
        rows("chat_list_recycler") { row, item -> if (item is MessageEntry) show(row.child("chat_list_adapter_item_text_avatar"), item.message.author?.id) }
        rows(MEMBERS) { row, item ->
            if (item is ChannelMembersListAdapter.Item.Member) show(row.child("channel_members_list_item_avatar"), item.userId)
        }
    }
}
