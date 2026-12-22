package dev.doom2615.equicord.moreusertags

import com.discord.stores.StoreStream
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.serverId
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's MoreUserTags. */
class MoreUserTagsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("tag", "User Tag") { context ->
            if (loadedMessage(context.channelId, context.messageId)?.webhookId != null) return@messageText "WEBHOOK"
            val guildId = context.serverId ?: return@messageText null
            val userId = context.authorId ?: return@messageText null
            val guilds = StoreStream.getGuilds()
            if (guilds.getGuild(guildId)?.ownerId == userId) return@messageText "OWNER"
            val member = guilds.getMember(guildId, userId) ?: return@messageText null
            val roles = guilds.getRoles()[guildId] ?: return@messageText null
            tag(member.getRoles().fold(0L) { all, id -> all or (roles[id]?.permissions ?: 0L) })
        }
    }
}

private const val KICK_OR_BAN_OR_TIMEOUT = (1L shl 1) or (1L shl 2) or (1L shl 40)

internal fun tag(permissions: Long): String? = when {
    permissions and (1L shl 3) != 0L -> "ADMIN"
    permissions and KICK_OR_BAN_OR_TIMEOUT != 0L -> "MOD"
    else -> null
}
