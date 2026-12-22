package dev.doom2615.equicord.partymode

import android.graphics.Canvas
import android.graphics.Color
import dev.doom2615.equicord.Animation
import dev.doom2615.equicord.Port
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's PartyMode (UwUDev). */
class PartyModePlugin : Port() {
    override fun PluginScope.load() = overlay { Rainbow() }
}

private class Rainbow : Animation() {
    override fun draw(canvas: Canvas) {
        // Slow changes only: fast flashing colors can cause seizures.
        canvas.drawColor(Color.HSVToColor(50, floatArrayOf(System.currentTimeMillis() % 12_000 * 360f / 12_000, 1f, 1f)))
    }
}
