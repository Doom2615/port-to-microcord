package dev.doom2615.equicord.keywordnotify

import com.discord.models.message.Message
import com.discord.stores.StoreStream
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

/** Port of Equicord's KeywordNotify. */
private const val WORDS = "words"
private const val IGNORE_BOTS = "ignore_bots"

class KeywordNotifyPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(WORDS, "Keywords", "Comma separated")
        toggle(IGNORE_BOTS, "Ignore bots", default = true)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val seen = RecentIds()
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("keywords", RECEIVE, transform = { message ->
            val keyword = matched(message.content.orEmpty(), parseList(scope.settings.getString(WORDS)))
            val author = message.author
            if (keyword != null && isNew(message.id, System.currentTimeMillis()) &&
                !(scope.settings.getBoolean(IGNORE_BOTS, true) && author?.bot == true) &&
                author?.id != StoreStream.getUsers().getMe().id && seen.add(message.id)
            ) {
                scope.toast("${author?.username}: \"$keyword\" was mentioned")
            }
            message
        }))
    }
}

internal fun matched(content: String, keywords: List<String>) =
    keywords.firstOrNull { content.contains(it, ignoreCase = true) }

/** The receive hook also runs for edits and embeds, so only new messages from others count. */
internal fun isNew(messageId: Long, now: Long) = now - snowflakeTime(messageId) < 60_000
