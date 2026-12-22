package dev.doom2615.equicord.startuptimings

import android.os.Build
import android.os.Process
import android.os.SystemClock
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's StartupTimings (Megu). */
class StartupTimingsPlugin : Port() {
    override fun PluginScope.load() {
        // Android 6 does not tell when the app started, so it counts from here.
        val start = if (Build.VERSION.SDK_INT >= 24) Process.getStartElapsedRealtime() else SystemClock.elapsedRealtime()
        val plugins = SystemClock.elapsedRealtime() - start
        var screen = 0L
        beforeFrame { if (screen == 0L) screen = SystemClock.elapsedRealtime() - start }
        action("startuptimings", "Show how long the app took to start") {
            dialogs.alert("Startup timings", "Plugins loaded after $plugins ms\nFirst screen after $screen ms\n\nTurning this plugin on later counts from then.")
        }
    }
}
