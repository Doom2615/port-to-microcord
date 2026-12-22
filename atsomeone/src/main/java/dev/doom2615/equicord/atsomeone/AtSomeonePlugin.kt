package dev.doom2615.equicord.atsomeone

import com.discord.stores.StoreStream
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import rx.Completable

/** Port of Equicord's AtSomeone (Joona). */
class AtSomeonePlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("atsomeone", SEND, transform = { message ->
            val content = message.content
            if (content == null || "@someone" !in content) return@pluginMessageInterceptor message
            val guildId = message.guildId
            val ids = if (guildId != null && guildId > 0) {
                StoreStream.getGuilds().getMembers()[guildId]?.keys?.toList()
            } else {
                StoreStream.getChannels().getChannel(message.channelId)?.recipientIds
            }.orEmpty()
            if (ids.isEmpty()) message else message.copy(content = replaceSomeone(content) { ids.random() })
        }))
    }
}

internal fun replaceSomeone(content: String, pick: () -> Long) =
    Regex("@someone\\b").replace(content) { "<@${pick()}>" }
