package dev.doom2615.equicord.bettertimemention

import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginAsyncSlashCommand
import java.util.Calendar
import java.util.TimeZone
import rx.Completable

/** Port of Equicord's BetterTimeMention (creations). */
class BetterTimeMentionPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerSlashCommand(pluginAsyncSlashCommand(
            "time", "time", "Sends a timestamp, e.g. 2h30m, -1d, UTC+2 15:00 or Europe/Berlin 9am",
            execute = { context, respond ->
                val time = parseTime(context.arguments["when"] as String, System.currentTimeMillis())
                if (time == null) scope.dialogs.alert("Time", "Could not understand that time.")
                respond(time?.let { "<t:${it / 1000}:f>" })
            },
        ) {
            string("when", "A duration or a time with its zone", required = true)
        })
    }
}

private val UNIT = "seconds?|secs?|s|minutes?|mins?|m|hours?|hrs?|h|days?|d|weeks?|wks?|w"
private val DURATION = Regex("([+-])?\\s*((?:\\d+(?:\\.\\d+)?\\s*(?:$UNIT)\\s*)+)", RegexOption.IGNORE_CASE)
private val PART = Regex("(\\d+(?:\\.\\d+)?)\\s*($UNIT)", RegexOption.IGNORE_CASE)
private val SECONDS = mapOf('s' to 1L, 'm' to 60L, 'h' to 3600L, 'd' to 86400L, 'w' to 604800L)
private val ZONE = "((?:utc|gmt)\\s*(?:[+-](?:1[0-4]|0?\\d)(?::?[0-5]\\d)?)?|[a-z_]+(?:/[a-z0-9_+-]+)+)"
private val CLOCK = "(\\d{1,2}):?(\\d{2})?\\s*(am|pm)?"
private val ZONE_FIRST = Regex("$ZONE\\s+$CLOCK", RegexOption.IGNORE_CASE)
private val ZONE_LAST = Regex("$CLOCK\\s+$ZONE", RegexOption.IGNORE_CASE)

private fun zone(name: String): TimeZone? {
    val offset = Regex("(?:utc|gmt)\\s*(?:([+-])(\\d{1,2}):?(\\d{2})?)?", RegexOption.IGNORE_CASE).matchEntire(name)
    if (offset != null) {
        val (sign, hours, minutes) = offset.destructured
        if (sign.isEmpty()) return TimeZone.getTimeZone("UTC")
        return TimeZone.getTimeZone("GMT$sign${hours.padStart(2, '0')}:${minutes.ifEmpty { "00" }}")
    }
    val id = TimeZone.getAvailableIDs().firstOrNull { it.equals(name, ignoreCase = true) } ?: return null
    return TimeZone.getTimeZone(id)
}

/** Unix milliseconds for a duration from [now], or the next time the zone's clock reads that. */
internal fun parseTime(query: String, now: Long): Long? {
    val text = query.trim()
    if (text.length > 64) return null
    DURATION.matchEntire(text)?.let { match ->
        val seconds = PART.findAll(match.groupValues[2]).sumOf {
            it.groupValues[1].toDouble() * SECONDS.getValue(it.groupValues[2].first().lowercaseChar())
        }
        val millis = (seconds * 1000).toLong()
        return if (match.groupValues[1] == "-") now - millis else now + millis
    }
    val first = ZONE_FIRST.matchEntire(text)
    val last = if (first == null) ZONE_LAST.matchEntire(text) ?: return null else null
    val groups = first?.groupValues ?: last!!.groupValues
    val zone = zone(if (first != null) groups[1] else groups[4]) ?: return null
    val start = if (first != null) 2 else 1
    var hour = groups[start].toInt()
    val minute = groups[start + 1].ifEmpty { "0" }.toInt()
    val period = groups[start + 2].lowercase()
    if (minute > 59 || if (period.isEmpty()) hour > 23 else hour !in 1..12) return null
    if (period.isNotEmpty()) hour = hour % 12 + if (period == "pm") 12 else 0
    val time = Calendar.getInstance(zone)
    time.timeInMillis = now
    time.set(Calendar.HOUR_OF_DAY, hour)
    time.set(Calendar.MINUTE, minute)
    time.set(Calendar.SECOND, 0)
    time.set(Calendar.MILLISECOND, 0)
    if (time.timeInMillis < now) time.add(Calendar.DATE, 1)
    return time.timeInMillis
}
