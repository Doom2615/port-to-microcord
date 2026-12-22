package dev.doom2615.equicord.equissant

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val TAPS = "taps"

/** Port of Equicord's Equissant (SomeAspy). */
class EquissantPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(TAPS, "Taps", default = "42")
    }

    override fun PluginScope.load() {
        var taps = 0
        rows("chat_list_recycler", onTap = { _, _ ->
            if (++taps % (settings.getString(TAPS, "42").toIntOrNull() ?: 42).coerceAtLeast(1) == 0) toast("🥐")
            false
        }) { _, _ -> }
    }
}
