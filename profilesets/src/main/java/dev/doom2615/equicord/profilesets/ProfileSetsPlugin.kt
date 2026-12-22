package dev.doom2615.equicord.profilesets

import com.discord.api.user.PatchUserProfileBody
import com.discord.nullserializable.NullSerializable
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.api
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.request
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import org.json.JSONObject

/** Port of Equicord's ProfileSets (omaw, justjxke). */
class ProfileSetsPlugin : Port() {
    override fun PluginScope.load() {
        val sets = saved("sets")
        action("profileset", "Switch, save or delete a profile", {
            string("save", "Name to save your current profile as")
            string("delete", "Name of a saved profile to delete")
        }) { context ->
            val save = context.text("save")
            val delete = context.text("delete")
            when {
                delete.isNotEmpty() -> { sets.edit { remove(delete) }; toast("Deleted") }
                save.isNotEmpty() -> api.userProfileGet(myId).request(this) { profile ->
                    val now = profile.userProfile
                    sets.edit {
                        put(save, JSONObject().put("bio", now?.bio.orEmpty()).put("pronouns", now?.pronouns.orEmpty()).put("color", now?.accentColor ?: -1))
                    }
                    toast("Saved $save")
                }
                else -> listPage("Profiles", "Tap one to use it", sets.keys().map { name ->
                    Entry(name) {
                        val set = JSONObject(sets.text(name).orEmpty())
                        val color = set.getInt("color")
                        api.patchUserProfile(PatchUserProfileBody(
                            bio = set.getString("bio"), pronouns = set.getString("pronouns"),
                            accentColor = if (color < 0) NullSerializable.Null() else NullSerializable.Value(color),
                        )).request(this) { toast("Using $name") }
                        it.closePage()
                    }
                })
            }
        }
    }
}
