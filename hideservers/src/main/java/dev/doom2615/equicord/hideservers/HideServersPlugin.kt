package dev.doom2615.equicord.hideservers

import com.discord.widgets.guilds.list.GuildListItem
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.GUILD
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's HideServers (bep). */
class HideServersPlugin : Port() {
    override fun PluginScope.load() {
        val hidden = saved("hidden")
        menu("hide", "Hide Server", GUILD, visible = { it.guildId != null }) { context ->
            hidden.edit { put(context.guildId.toString(), true) }
            toast("Hidden. Use /hiddenservers to bring it back.")
        }
        action("hiddenservers", "Show or unhide servers") {
            listPage("Hidden servers", "Tap one to show it again", hidden.keys().map { key ->
                Entry(guildName(key.toLongOrNull())) {
                    hidden.edit { remove(key) }
                    it.closePage()
                }
            })
        }
        rows("guild_list") { row, item -> row.hide(item is GuildListItem.GuildItem && hidden.text(item.guild.id.toString()) != null) }
    }
}
