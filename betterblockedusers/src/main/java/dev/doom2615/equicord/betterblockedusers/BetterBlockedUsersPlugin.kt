package dev.doom2615.equicord.betterblockedusers

import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.openUser
import dev.doom2615.equicord.text
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's BetterBlockedUsers (TheArmagan, Elvyra). */
class BetterBlockedUsersPlugin : Port() {
    override fun PluginScope.load() = action("blocked", "Search the people you blocked") {
        val ids = StoreStream.getUserRelationships().getRelationships().filterValues { it == ModelUserRelationship.TYPE_BLOCKED }.keys
        listPage("Blocked people", "Tap one to open the profile", ids.map { id -> Entry("${userName(id)}  $id") { openUser(id) } }.sortedBy { it.text.lowercase() })
    }
}
