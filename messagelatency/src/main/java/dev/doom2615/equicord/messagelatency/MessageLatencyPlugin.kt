package dev.doom2615.equicord.messagelatency

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.snowflakeTime
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's MessageLatency (arHSM). */
private const val SECONDS = "seconds"

class MessageLatencyPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(SECONDS, "Threshold in seconds", default = "2")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("latency", "Message Latency") { context ->
            val message = loadedMessage(context.channelId, context.messageId)
            val threshold = scope.settings.getString(SECONDS, "2").toLongOrNull() ?: 2
            if (context.isAuthorBot) null else latency(context.messageId, message?.nonce, threshold)
        }
    }
}

/** The nonce is a snowflake made when the sender pressed send; the ID, when the server got it. */
internal fun latency(messageId: Long, nonce: String?, threshold: Long): String? {
    val sent = nonce?.toLongOrNull() ?: return null
    val seconds = (snowflakeTime(messageId) - snowflakeTime(sent)) / 1000
    // Anything over a day is a nonce that is not a time.
    return if (seconds in maxOf(threshold, 1)..86_400) "⏱ ${seconds}s" else null
}
