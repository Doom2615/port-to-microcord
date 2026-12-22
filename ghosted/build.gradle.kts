plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.ghosted")
    entrypoint.set("dev.doom2615.equicord.ghosted.GhostedPlugin")
    description.set("Shows which direct messages wait for your answer")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Ghosted"
