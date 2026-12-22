plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.noprofilethemes")
    entrypoint.set("dev.doom2615.equicord.noprofilethemes.NoProfileThemesPlugin")
    description.set("Removes profile colors from everyone but you")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NoProfileThemes"
