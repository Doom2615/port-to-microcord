plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.colorsighted")
    entrypoint.set("dev.doom2615.equicord.colorsighted.ColorSightedPlugin")
    description.set("Makes every status icon a plain colored dot")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ColorSighted"
