package dev.doom2615.equicord.permissionsviewer

import com.discord.stores.StoreStream
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's PermissionsViewer. */
class PermissionsViewerPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu(
            "member", "View Permissions", PluginContextMenuSurface.MEMBER,
            visible = { it.guildId != null && it.userId != null },
        ) { context ->
            val guildId = context.guildId ?: return@menu
            val member = StoreStream.getGuilds().getMember(guildId, context.userId ?: return@menu) ?: return@menu
            val roles = StoreStream.getGuilds().getRoles()[guildId].orEmpty()
            // The @everyone role shares the server's ID and applies to every member.
            val held = (member.getRoles() + guildId).mapNotNull { roles[it] }
            val bits = held.fold(0L) { all, role -> all or role.permissions }
            val owner = StoreStream.getGuilds().getGuild(guildId)?.ownerId == member.userId
            scope.showText("Server permissions", if (owner) "Owner: everything" else permissionNames(bits))
        }
        scope.menu("roles", "View Role Permissions", PluginContextMenuSurface.GUILD) { context ->
            val roles = context.guildId?.let { StoreStream.getGuilds().getRoles()[it] }.orEmpty()
            val text = roles.values.sortedByDescending { it.position }
                .joinToString("\n\n") { "${it.name}\n${permissionNames(it.permissions)}" }
            scope.showText("Role permissions", text)
        }
    }
}

private val NAMES = listOf(
    "Create Invite", "Kick Members", "Ban Members", "Administrator", "Manage Channels", "Manage Server",
    "Add Reactions", "View Audit Log", "Priority Speaker", "Video", "View Channels", "Send Messages",
    "Send TTS Messages", "Manage Messages", "Embed Links", "Attach Files", "Read History", "Mention Everyone",
    "External Emojis", "View Insights", "Connect", "Speak", "Mute Members", "Deafen Members", "Move Members",
    "Use Voice Activity", "Change Nickname", "Manage Nicknames", "Manage Roles", "Manage Webhooks",
    "Manage Expressions", "Use Commands", "Request To Speak", "Manage Events", "Manage Threads",
    "Create Public Threads", "Create Private Threads", "External Stickers", "Send In Threads",
    "Use Activities", "Timeout Members",
)

internal fun permissionNames(bits: Long): String =
    NAMES.filterIndexed { index, _ -> bits and (1L shl index) != 0L }.joinToString(", ").ifEmpty { "None" }
