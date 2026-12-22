package dev.doom2615.equicord.copyprofilecolors

import com.discord.stores.StoreStream
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.menu
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's CopyProfileColors. */
class CopyProfileColorsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun colors(userId: Long?): List<Int>? = userId?.let {
            StoreStream.getUserProfiles().getUserProfile(it).userProfile?.themeColors?.takeIf { c -> c.isNotEmpty() }
        }
        scope.menu(
            "colors", "Copy Profile Colors", PluginContextMenuSurface.USER, PluginContextMenuSurface.MEMBER,
            visible = { colors(it.userId) != null },
        ) { context -> colors(context.userId)?.let { scope.applicationContext.copyToClipboard(hex(it)) } }
    }
}

internal fun hex(colors: List<Int>) = colors.joinToString(", ") { "#%06X".format(it and 0xFFFFFF) }
