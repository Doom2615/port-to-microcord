package dev.doom2615.equicord.copyusermention

import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.menu
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's CopyUserMention. */
class CopyUserMentionPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu(
            "mention", "Copy User Mention", PluginContextMenuSurface.USER, PluginContextMenuSurface.MEMBER,
            visible = { it.userId != null },
        ) { scope.applicationContext.copyToClipboard("<@${it.userId}>") }
    }
}
