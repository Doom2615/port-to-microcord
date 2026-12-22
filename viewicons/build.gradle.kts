plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.viewicons")
    entrypoint.set("dev.doom2615.equicord.viewicons.ViewIconsPlugin")
    description.set("Opens avatars and server icons at full size")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ViewIcons"
