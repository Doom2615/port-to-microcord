package dev.doom2615.equicord.gifcollections

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.mediaLink
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.sendText
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's GifCollections (Aria, Creations). */
class GifCollectionsPlugin : Port() {
    override fun PluginScope.load() {
        val gifs = saved("gifs")
        menu("save", "Save GIF To Collection", MESSAGE, visible = { mediaLink(loadedMessage(it.channelId, it.messageId)) != null }) { context ->
            val link = mediaLink(loadedMessage(context.channelId, context.messageId)) ?: return@menu
            askText("Collection", "Name", "Favorites") { name -> gifs.edit { put(link, name.trim().ifEmpty { "Favorites" }) } }
        }
        action("gifs", "Send a GIF from your collections") { context ->
            val channelId = context.channel.channelId
            listPage("GIFs", "Search a collection or name. Tap one to send it.", gifs.keys().sortedBy { gifs.text(it) }.map { link ->
                Entry("${gifs.text(link)}: ${link.substringBefore('?').substringAfterLast('/')}") { it.closePage(); sendText(channelId, link) }
            })
        }
        action("removegif", "Remove a GIF from your collections") {
            listPage("Remove a GIF", "Tap one to remove it", gifs.keys().map { link ->
                Entry("${gifs.text(link)}: ${link.substringBefore('?').substringAfterLast('/')}") { gifs.edit { remove(link) }; it.closePage() }
            })
        }
    }
}
