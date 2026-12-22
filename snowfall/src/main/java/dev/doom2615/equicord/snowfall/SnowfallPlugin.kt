package dev.doom2615.equicord.snowfall

import android.graphics.Canvas
import android.graphics.Paint
import dev.doom2615.equicord.Animation
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import kotlin.math.sin
import kotlin.random.Random

private const val COUNT = "count"

/** Port of Equicord's Snowfall. */
class SnowfallPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(COUNT, "Flakes", "1 to 300", default = "60")
    }

    override fun PluginScope.load() = overlay { Snow((settings.getString(COUNT, "60").toIntOrNull() ?: 60).coerceIn(1, 300)) }
}

private class Snow(count: Int) : Animation() {
    private val flakes = List(count) { floatArrayOf(Random.nextFloat(), Random.nextFloat(), 0.4f + Random.nextFloat(), Random.nextFloat() * 6) }
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xCCFFFFFF.toInt() }

    override fun draw(canvas: Canvas) {
        val time = System.currentTimeMillis() % 1_000_000 / 1000f
        val size = bounds.width() / 250f
        flakes.forEach { (x, y, depth, phase) ->
            val down = (y + time * depth * 0.06f) % 1f
            canvas.drawCircle((x + sin(time * depth * 0.5f + phase) * 0.03f) * bounds.width(), down * bounds.height(), size * depth * 2, paint)
        }
    }
}
