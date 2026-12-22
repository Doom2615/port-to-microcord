plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copyprofilecolors")
    entrypoint.set("dev.doom2615.equicord.copyprofilecolors.CopyProfileColorsPlugin")
    description.set("Copies the colors of a profile theme")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyProfileColors"
