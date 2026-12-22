package dev.doom2615.equicord.showrolesinchat

import com.discord.stores.StoreStream
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.serverId
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's ShowRolesInChat. */
class ShowRolesInChatPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("role", "Highest Role") { message ->
            val guildId = message.serverId ?: return@messageText null
            val member = message.authorId?.let { StoreStream.getGuilds().getMember(guildId, it) }
            val roles = StoreStream.getGuilds().getRoles()[guildId]
            member?.getRoles()?.mapNotNull { roles?.get(it) }?.maxByOrNull { it.position }?.name
        }
    }
}
