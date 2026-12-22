package dev.doom2615.equicord.copystatusurls

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CopyStatusUrls (Joona). */
class CopyStatusUrlsPlugin : Port() {
    override fun PluginScope.load() {
        fun links(userId: Long?) = StoreStream.getPresences().getPresences()[userId]?.activities.orEmpty()
            .flatMap { listOfNotNull(it.state, it.url) }.flatMap { text -> LINK.findAll(text).map { it.value } }
        menu("copy", "Copy Status Link", USER, visible = { links(it.userId).isNotEmpty() }) { context ->
            applicationContext.copyToClipboard(links(context.userId).joinToString("\n"))
            toast("Copied")
        }
    }
}

private val LINK = Regex("https?://\\S+")
