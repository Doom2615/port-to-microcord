package dev.doom2615.equicord.implicitrelationships

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.openUser
import dev.doom2615.equicord.user
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's ImplicitRelationships (Dolfies). */
class ImplicitRelationshipsPlugin : Port() {
    override fun PluginScope.load() = action("affinities", "Show people you interact with who are not friends") {
        val known = StoreStream.getUserRelationships().getRelationships().keys
        val ids = StoreStream.getUserAffinities().getUserAffinities().userAffinities.map { it.userId }.filter { it !in known }
        val missing = ids.filter { user(it) == null }
        if (missing.isNotEmpty()) StoreStream.getUsers().fetchUsers(missing.take(50))
        later(if (missing.isEmpty()) 0 else 1_500) {
            listPage("Implicit relationships", "Most active first", ids.map { id -> Entry(userName(id)) { openUser(id) } })
        }
    }
}
