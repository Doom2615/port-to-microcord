package dev.doom2615.equicord.gameactivitytoggle

import com.discord.stores.UserSettings
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.show
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's GameActivityToggle (Nuckyz, RuukuLada). */
class GameActivityTogglePlugin : Port() {
    override fun PluginScope.load() = headerButton(
        "toggle", "Toggle activity sharing",
        icon = { if (UserSettings.showCurrentGame.get()) "🎮" else "🚫" },
    ) {
        val show = !UserSettings.showCurrentGame.get()
        UserSettings.showCurrentGame.set(show)
        toast(if (show) "Your activity is visible" else "Your activity is hidden")
    }
}
