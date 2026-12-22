package dev.doom2615.equicord.quickthemeswitcher

import com.discord.models.domain.ModelUserSettings
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's QuickThemeSwitcher. */
class QuickThemeSwitcherPlugin : Port() {
    override fun PluginScope.load() = headerButton("theme", "Switch theme", { "🎨" }) {
        listPage("Themes", "", listOf(ModelUserSettings.THEME_LIGHT, ModelUserSettings.THEME_DARK, ModelUserSettings.THEME_DARKER, ModelUserSettings.THEME_MIDNIGHT).map { theme ->
            Entry(theme.replaceFirstChar(Char::uppercase)) { it.closePage(); StoreStream.getUserSettingsSystem().setTheme(theme, true) }
        })
    }
}
