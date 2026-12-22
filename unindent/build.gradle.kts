plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.unindent")
    entrypoint.set("dev.doom2615.equicord.unindent.UnindentPlugin")
    description.set("Trims leading indentation from code blocks")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Unindent"
