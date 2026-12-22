package dev.doom2615.equicord.hidemedia

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.mediaMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's HideMedia (Ven). */
class HideMediaPlugin : Port() {
    override fun PluginScope.load() {
        val chosen = saved("hidden")
        menu("toggle", "Hide / Show Media", MESSAGE, visible = {
            loadedMessage(it.channelId, it.messageId)?.let { message -> !message.attachments.isNullOrEmpty() || !message.embeds.isNullOrEmpty() } == true
        }) { context ->
            val key = context.messageId.toString()
            val hide = chosen.text(key) == null
            chosen.edit { if (hide) put(key, true) else remove(key) }
        }
        rows("chat_list_recycler") { row, item -> row.hide(mediaMessage(item)?.let { chosen.text(it.id.toString()) != null } == true) }
    }
}
