package dev.doom2615.equicord.wigglytext

import android.graphics.Canvas
import android.graphics.Paint
import android.text.style.ReplacementSpan
import android.widget.TextView
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.addSpan
import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import kotlin.math.roundToInt
import kotlin.math.sin

/** Port of Equicord's WigglyText (nexpid). */
class WigglyTextPlugin : Port() {
    override fun PluginScope.load() = decorate { views, message ->
        val text = views.content ?: return@decorate
        if ('~' !in message.content) return@decorate
        wiggly(text.text.toString()).forEach { range -> range.forEach { text.addSpan(it..it, Wiggle(it, text)) } }
    }
}

/** What stands between single `~` signs; two of them are Discord's strikethrough. */
internal fun wiggly(text: String): List<IntRange> =
    Regex("(?<![~\\\\])~(?!~)([^~\\n]+)(?<!~)~(?!~)").findAll(text).map { it.groups[1]!!.range }.toList()

private class Wiggle(private val index: Int, private val view: TextView) : ReplacementSpan() {
    override fun getSize(paint: Paint, text: CharSequence, start: Int, end: Int, metrics: Paint.FontMetricsInt?): Int {
        if (metrics != null) paint.getFontMetricsInt(metrics)
        return paint.measureText(text, start, end).roundToInt()
    }

    override fun draw(canvas: Canvas, text: CharSequence, start: Int, end: Int, x: Float, top: Int, y: Int, bottom: Int, paint: Paint) {
        val lift = sin(System.currentTimeMillis() % 100_000 / 120.0 + index * 0.7) * paint.textSize / 8
        canvas.drawText(text, start, end, x, y + lift.toFloat(), paint)
        view.postInvalidateDelayed(40)
    }
}
