package dev.doom2615.equicord.stickerblocker

import com.discord.widgets.chat.list.entries.StickerEntry
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's StickerBlocker (Samwich). */
class StickerBlockerPlugin : Port() {
    override fun PluginScope.load() {
        val blocked = saved("blocked")
        menu("block", "Block Sticker", MESSAGE, visible = { !loadedMessage(it.channelId, it.messageId)?.stickers.isNullOrEmpty() }) { context ->
            val stickers = loadedMessage(context.channelId, context.messageId)?.stickers.orEmpty()
            blocked.edit { stickers.forEach { put(it.id.toString(), it.name) } }
            toast("Blocked ${stickers.joinToString { it.name }}")
        }
        action("blockedstickers", "Show or unblock stickers") {
            listPage("Blocked stickers", "Tap one to unblock it", blocked.keys().map { key ->
                Entry(blocked.text(key) ?: key) {
                    blocked.edit { remove(key) }
                    it.closePage()
                }
            })
        }
        rows("chat_list_recycler") { row, item ->
            row.hide(item is StickerEntry && blocked.text(item.sticker.getStickerId().toString()) != null)
        }
    }
}
