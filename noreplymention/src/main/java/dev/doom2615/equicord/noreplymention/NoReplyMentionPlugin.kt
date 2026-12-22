package dev.doom2615.equicord.noreplymention

import com.discord.api.message.allowedmentions.MessageAllowedMentions
import com.discord.api.message.allowedmentions.MessageAllowedMentionsTypes
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import rx.Completable

/** Port of Equicord's NoReplyMention. */
class NoReplyMentionPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("noping", SEND, transform = { message ->
            if (message.messageReference == null) return@pluginMessageInterceptor message
            // Without "parse" the server would also drop the mentions typed in the reply.
            val mentions = message.allowedMentions
                ?: MessageAllowedMentions(parse = MessageAllowedMentionsTypes.entries)
            message.copy(allowedMentions = mentions.copy(repliedUser = false))
        }))
    }
}
