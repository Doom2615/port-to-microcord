package dev.doom2615.equicord.messagecolors

import android.text.style.ForegroundColorSpan
import dev.doom2615.equicord.addSpan
import dev.doom2615.equicord.decorate
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's MessageColors (Hen). */
class MessageColorsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.decorate { views, _ ->
            findColors(views.content.text).forEach { (range, color) ->
                views.content.addSpan(range, ForegroundColorSpan(color))
            }
        }
    }
}

private val COLOR = Regex(
    "#([0-9a-fA-F]{6})(?![0-9a-fA-F])|rgb\\(\\s*(\\d{1,3})\\s*,\\s*(\\d{1,3})\\s*,\\s*(\\d{1,3})\\s*\\)",
)

internal fun findColors(text: CharSequence): List<Pair<IntRange, Int>> = COLOR.findAll(text).mapNotNull { match ->
    val hex = match.groupValues[1]
    val rgb = if (hex.isNotEmpty()) {
        hex.toInt(16)
    } else {
        val parts = (2..4).map { match.groupValues[it].toInt() }
        if (parts.any { it > 255 }) return@mapNotNull null
        (parts[0] shl 16) or (parts[1] shl 8) or parts[2]
    }
    match.range to (rgb or (0xFF shl 24))
}.toList()
