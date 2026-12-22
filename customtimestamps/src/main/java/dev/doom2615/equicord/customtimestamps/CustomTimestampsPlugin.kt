package dev.doom2615.equicord.customtimestamps

import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.snowflakeTime
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import rx.Completable

/** Port of Equicord's CustomTimestamps. */
private const val FORMAT = "format"
private const val DEFAULT = "yyyy-MM-dd HH:mm:ss"

class CustomTimestampsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(FORMAT, "Time format", "Java date pattern, e.g. HH:mm:ss or EEE d MMM h:mm a", DEFAULT)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        var source: String? = null
        var format: SimpleDateFormat? = null
        scope.decorate { views, message ->
            val timestamp = views.timestamp ?: return@decorate
            val pattern = scope.settings.getString(FORMAT, DEFAULT)
            if (pattern != source) {
                source = pattern
                format = formatter(pattern)
            }
            format?.let { timestamp.text = it.format(Date(snowflakeTime(message.messageId))) }
        }
    }
}

/** Null for an invalid pattern, which leaves the app's own time. */
internal fun formatter(pattern: String) = runCatching { SimpleDateFormat(pattern, Locale.getDefault()) }.getOrNull()
