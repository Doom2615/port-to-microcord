package dev.doom2615.equicord.timezones

import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.parsePairs
import dev.doom2615.equicord.profileText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import rx.Completable

/** Port of Equicord's Timezones. */
private const val ZONES = "zones"

class TimezonesPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(ZONES, "Timezones", "userId=Europe/Berlin; userId=America/New_York")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun time(userId: Long?) = userId?.let {
            localTime(parsePairs(scope.settings.getString(ZONES))[it.toString()], System.currentTimeMillis())
        }
        scope.profileText("time", "Local time") { time(it.userId) }
        scope.messageText("time", "Local Time") { message -> time(message.authorId)?.let { "🕒 $it" } }
    }
}

/** Null when [zone] is missing or unknown, instead of the silent GMT TimeZone would give. */
internal fun localTime(zone: String?, now: Long): String? {
    if (zone == null || zone !in TimeZone.getAvailableIDs()) return null
    return SimpleDateFormat("HH:mm", Locale.US).apply { timeZone = TimeZone.getTimeZone(zone) }.format(Date(now))
}
