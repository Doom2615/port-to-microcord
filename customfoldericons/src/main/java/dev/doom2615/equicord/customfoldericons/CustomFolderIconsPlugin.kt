package dev.doom2615.equicord.customfoldericons

import com.discord.widgets.guilds.list.GuildListItem
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.child
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.showOver
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.FOLDER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CustomFolderIcons (sadan). */
class CustomFolderIconsPlugin : Port() {
    override fun PluginScope.load() {
        val icons = saved("icons")
        menu("icon", "Set Folder Icon", FOLDER, visible = { it.targetId != null }) { context ->
            val key = context.targetId.toString()
            askText("Picture link", "Empty for the usual icon", icons.text(key).orEmpty()) { link ->
                icons.edit { if (link.isBlank()) remove(key) else put(key, link.trim()) }
            }
        }
        rows("guild_list") { row, item ->
            if (item is GuildListItem.FolderItem) row.child("guilds_item_folder")?.showOver(icons.text(item.folderId.toString()), round = false)
        }
    }
}
