package dev.doom2615.equicord.copyuserurls

import dev.doom2615.equicord.copyToClipboard
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginContextMenuItem
import rx.Completable

/** Port of Equicord's CopyUserURLs (castdrian). */
class CopyUserUrlsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerContextMenuItem(pluginContextMenuItem(
            "copy_user_url", "Copy User URL", PluginContextMenuSurface.USER, PluginContextMenuSurface.MEMBER,
            onClick = { context ->
                context.userId?.let { scope.applicationContext.copyToClipboard("<https://discord.com/users/$it>") }
            },
        ) {
            isVisible = { it.userId != null }
        })
    }
}
