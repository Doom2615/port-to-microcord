package dev.doom2615.equicord.messagenotifier

import com.discord.models.message.Message
import dev.doom2615.equicord.RecentIds
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.snowflakeTime
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's MessageNotifier. */
private const val USERS = "users"

class MessageNotifierPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(USERS, "User IDs", "Comma separated")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val seen = RecentIds()
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("watch", RECEIVE, transform = { message ->
            val author = message.author
            if (author != null && author.id.toString() in parseList(scope.settings.getString(USERS)) &&
                isNew(message.id, System.currentTimeMillis()) && seen.add(message.id)
            ) {
                scope.toast("${author.username}: ${message.content.orEmpty().take(100)}")
            }
            message
        }))
    }
}

/** The receive hook also runs for edits and embeds, so only new messages from others count. */
internal fun isNew(messageId: Long, now: Long) = now - snowflakeTime(messageId) < 60_000
