package dev.doom2615.equicord.serverinfo

import com.discord.stores.StoreStream
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.snowflakeTime
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.Date
import rx.Completable

/** Port of Equicord's ServerInfo. */
class ServerInfoPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu("info", "Server Info", PluginContextMenuSurface.GUILD) { context ->
            val guild = context.guildId?.let { StoreStream.getGuilds().getGuild(it) } ?: return@menu
            val owner = StoreStream.getUsers().getUsers()[guild.ownerId]?.username ?: guild.ownerId.toString()
            scope.showText(
                guild.name,
                listOfNotNull(
                    "ID: ${guild.id}",
                    "Owner: $owner",
                    "Created: ${Date(snowflakeTime(guild.id))}",
                    "Members: ${maxOf(guild.memberCount, guild.approximatePresenceCount)}",
                    "Roles: ${StoreStream.getGuilds().getRoles()[guild.id]?.size ?: guild.roles.size}",
                    "Emojis: ${guild.emojis.size}",
                    "Boosts: ${guild.premiumSubscriptionCount} (level ${guild.premiumTier})",
                    guild.vanityUrlCode?.let { "Invite: discord.gg/$it" },
                    guild.description?.let { "\n$it" },
                ).joinToString("\n"),
            )
        }
    }
}
