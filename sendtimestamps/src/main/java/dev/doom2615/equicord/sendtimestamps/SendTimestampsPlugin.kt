package dev.doom2615.equicord.sendtimestamps

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.Calendar
import java.util.TimeZone
import rx.Completable

/** Port of the text shortcut of Equicord's SendTimestamps (Ven, Tyler, Grzesiek11). */
class SendTimestampsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND) { replaceTimes(it, System.currentTimeMillis()) }
    }
}

private val TIME = Regex("`(\\d{1,2}):(\\d{2}) ?(AM|PM)?`", RegexOption.IGNORE_CASE)

/** Each `HH:MM` becomes the next time the clock reads that, today or tomorrow. */
internal fun replaceTimes(content: String, now: Long, zone: TimeZone = TimeZone.getDefault()) =
    TIME.replace(content) { match ->
        var hour = match.groupValues[1].toInt()
        val minute = match.groupValues[2].toInt()
        val period = match.groupValues[3].uppercase()
        val valid = minute < 60 &&
            if (period.isEmpty()) hour < 24 || (hour == 24 && minute == 0) else hour <= 12
        if (!valid) return@replace match.value
        if (period.isNotEmpty()) hour = hour % 12 + if (period == "PM") 12 else 0

        val time = Calendar.getInstance(zone)
        time.timeInMillis = now
        time.set(Calendar.HOUR_OF_DAY, hour)
        time.set(Calendar.MINUTE, minute)
        time.set(Calendar.SECOND, 0)
        time.set(Calendar.MILLISECOND, 0)
        if (now > time.timeInMillis) time.add(Calendar.DATE, 1)
        "<t:${time.timeInMillis / 1000}:t>"
    }
