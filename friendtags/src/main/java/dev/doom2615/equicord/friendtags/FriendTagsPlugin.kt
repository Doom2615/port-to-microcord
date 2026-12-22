package dev.doom2615.equicord.friendtags

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.openUser
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FriendTags (Samwich). */
class FriendTagsPlugin : Port() {
    override fun PluginScope.load() {
        val tags = saved("tags")
        menu("tag", "Edit Tags", USER, visible = { it.userId != null && it.userId != myId }) { context ->
            val key = context.userId.toString()
            askText("Tags", "Comma separated", tags.text(key).orEmpty()) { text ->
                tags.edit { if (parseList(text).isEmpty()) remove(key) else put(key, parseList(text).joinToString()) }
            }
        }
        action("tagged", "Find people by your tags") {
            listPage("Tagged people", "Search a name or tag", tags.keys().map { key ->
                Entry("${userName(key.toLongOrNull())}\n${tags.text(key)}") { openUser(key.toLong()) }
            })
        }
    }
}
