package dev.doom2615.equicord.unitconverter

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.util.Locale
import rx.Completable

/** Port of Equicord's UnitConverter (sadan). */
private const val UNITS = "units"

class UnitConverterPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        choice(UNITS, "Your units", default = "metric", options = listOf("metric" to "Metric", "imperial" to "Imperial"))
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu("convert", "Convert Units", PluginContextMenuSurface.MESSAGE) { context ->
            val found = convertUnits(
                loadedMessage(context.channelId, context.messageId)?.content.orEmpty(),
                metric = scope.settings.getString(UNITS, "metric") == "metric",
            )
            if (found.isEmpty()) scope.dialogs.alert("Convert Units", "Nothing to convert in this message.")
            else scope.showText("Converted", found.joinToString("\n"))
        }
    }
}

private class Unit(pattern: String, val to: String, val convert: (Double) -> Double) {
    val regex = Regex("(-?\\d+(?:\\.\\d+)?)\\s*(?:$pattern)(?![A-Za-z])", RegexOption.IGNORE_CASE)
}

private val TO_METRIC = listOf(
    Unit("°\\s*F|F", "°C") { (it - 32) * 5 / 9 },
    Unit("miles?|mi", "km") { it * 1.609344 },
    Unit("feet|foot|ft", "m") { it * 0.3048 },
    Unit("inches|inch", "cm") { it * 2.54 },
    Unit("pounds?|lbs?", "kg") { it * 0.45359237 },
)
private val TO_IMPERIAL = listOf(
    Unit("°\\s*C|C", "°F") { it * 9 / 5 + 32 },
    Unit("kilometers?|km", "mi") { it / 1.609344 },
    Unit("meters?|m", "ft") { it / 0.3048 },
    Unit("centimeters?|cm", "in") { it / 2.54 },
    Unit("kilograms?|kg", "lb") { it / 0.45359237 },
)

/** "original = converted" lines, turning the other system into yours. */
internal fun convertUnits(content: String, metric: Boolean): List<String> =
    (if (metric) TO_METRIC else TO_IMPERIAL).flatMap { unit ->
        unit.regex.findAll(content).map {
            val value = String.format(Locale.US, "%.2f", unit.convert(it.groupValues[1].toDouble()))
            "${it.value} = $value ${unit.to}"
        }.toList()
    }
