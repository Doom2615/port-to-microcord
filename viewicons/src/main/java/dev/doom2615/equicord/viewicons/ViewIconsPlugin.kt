package dev.doom2615.equicord.viewicons

import com.discord.stores.StoreStream
import com.discord.utilities.icon.IconUtils
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openUrl
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's ViewIcons. */
class ViewIconsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu(
            "avatar", "View Avatar", PluginContextMenuSurface.USER, PluginContextMenuSurface.MEMBER,
            visible = { it.userId != null },
        ) { context ->
            val user = context.userId?.let { StoreStream.getUsers().getUsers()[it] }
            IconUtils.getForUser(user, true, null)?.let { url -> scope.runOnMainThread { it.openUrl(fullSize(url)) } }
        }
        scope.menu(
            "icon", "View Icon", PluginContextMenuSurface.GUILD,
            visible = { context -> context.guildId?.let { StoreStream.getGuilds().getGuild(it)?.icon } != null },
        ) { context ->
            val guild = context.guildId?.let { StoreStream.getGuilds().getGuild(it) } ?: return@menu
            val icon = guild.icon ?: return@menu
            val extension = if (icon.startsWith("a_")) "gif" else "png"
            val url = "https://cdn.discordapp.com/icons/${guild.id}/$icon.$extension?size=4096"
            scope.runOnMainThread { it.openUrl(url) }
        }
    }
}

internal fun fullSize(url: String) =
    if (url.startsWith("http")) url.substringBefore('?') + "?size=4096" else url
