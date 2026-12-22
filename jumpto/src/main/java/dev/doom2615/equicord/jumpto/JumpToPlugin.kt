package dev.doom2615.equicord.jumpto

import android.content.Intent
import android.net.Uri
import dev.doom2615.equicord.menu
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's JumpTo and JumpToTop. */
class JumpToPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu(
            "first", "Jump To First Message", PluginContextMenuSurface.CHANNEL, PluginContextMenuSurface.THREAD,
            visible = { it.channelId != null },
        ) { context ->
            val channelId = context.channelId ?: return@menu
            val link = firstMessageLink(context.guildId, channelId)
            // Kept inside Microcord, which handles discord.com channel links itself.
            scope.runOnMainThread {
                it.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(link))
                        .setPackage(it.packageName)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                )
            }
        }
    }
}

/** A channel is older than its first message, so its own ID lands at the start. */
internal fun firstMessageLink(guildId: Long?, channelId: Long) =
    "https://discord.com/channels/${guildId?.takeIf { it > 0 } ?: "@me"}/$channelId/$channelId"
