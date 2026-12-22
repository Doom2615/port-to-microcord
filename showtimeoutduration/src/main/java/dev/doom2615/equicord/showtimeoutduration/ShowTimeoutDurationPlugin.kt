package dev.doom2615.equicord.showtimeoutduration

import com.discord.stores.StoreStream
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.serverId
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's ShowTimeoutDuration (Ven, Sqaaakoi). */
class ShowTimeoutDurationPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("timeout", "Timeout Duration") { message ->
            val guildId = message.serverId ?: return@messageText null
            val member = message.authorId?.let { StoreStream.getGuilds().getMember(guildId, it) }
            val until = member?.communicationDisabledUntil?.dateTimeMillis ?: return@messageText null
            remaining(until - System.currentTimeMillis())?.let { "$it timeout remaining" }
        }
    }
}

/** The two largest units, or null once it is over. */
internal fun remaining(millis: Long): String? {
    if (millis <= 0) return null
    val seconds = millis / 1000
    return listOf(seconds / 86_400 to "d", seconds / 3600 % 24 to "h", seconds / 60 % 60 to "m", seconds % 60 to "s")
        .dropWhile { it.first == 0L }.take(2).joinToString(" ") { "${it.first}${it.second}" }
        .ifEmpty { "0s" }
}
