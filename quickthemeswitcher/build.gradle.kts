plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.quickthemeswitcher")
    entrypoint.set("dev.doom2615.equicord.quickthemeswitcher.QuickThemeSwitcherPlugin")
    description.set("Switches between the app's themes from a header button")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "QuickThemeSwitcher"
