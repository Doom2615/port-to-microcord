package dev.doom2615.equicord.sortfriends

import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.openUser
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Vencord's SortFriends (Megu). */
class SortFriendsPlugin : Port() {
    override fun PluginScope.load() = action("friendrequests", "Show friend requests, newest first") {
        val store = StoreStream.getUserRelationships()
        val pending = store.getRelationships().filterValues {
            it == ModelUserRelationship.TYPE_INVITE_INCOMING || it == ModelUserRelationship.TYPE_INVITE_OUTGOING
        }.toList().sortedByDescending { store.getSince(it.first)?.dateTimeMillis ?: 0 }
        listPage("Friend requests", "Newest first", pending.map { (id, type) ->
            val day = store.getSince(id)?.let { DateFormat.getDateInstance().format(Date(it.dateTimeMillis)) } ?: "unknown day"
            Entry("${if (type == ModelUserRelationship.TYPE_INVITE_INCOMING) "from" else "to"} ${userName(id)} · $day") { openUser(id) }
        })
    }
}
