package dev.doom2615.equicord.declutter

import android.view.View
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private val PARTS = listOf(
    Triple("nameplates", "Name plates", listOf("channel_members_list_item_nameplate", "channels_list_item_private_nameplate")),
    Triple("decorations", "Avatar decorations", listOf(
        "channel_members_list_item_avatar_decoration", "channels_list_item_private_avatar_decoration", "chat_list_adapter_item_text_avatar_decoration",
    )),
    Triple("tags", "Server tags", listOf("channels_list_item_private_guild_tag", "chat_list_adapter_item_text_guild_tag", "chat_list_adapter_item_text_reply_guild_tag")),
    Triple("boosts", "Boost icons", listOf("channel_members_list_item_boosted_indicator")),
    Triple("role_icons", "Role icons", listOf("chat_list_adapter_item_text_role_icon")),
)

/** Port of Equicord's Declutter (Leon135, prism). */
class DeclutterPlugin : Port() {
    override val settingsSchema = pluginSettings { PARTS.forEach { (key, title) -> toggle(key, "Hide ${title.lowercase()}", default = true) } }

    override fun PluginScope.load() {
        listOf(MEMBERS, "channels_list", "chat_list_recycler").forEach { list ->
            rows(list) { row, _ ->
                PARTS.filter { settings.getBoolean(it.first, true) }.forEach { (_, _, ids) ->
                    ids.forEach { id -> row.child(id)?.takeIf { it.visibility == View.VISIBLE }?.visibility = View.GONE }
                }
            }
        }
    }
}
