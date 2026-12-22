plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customusercolors")
    entrypoint.set("dev.doom2615.equicord.customusercolors.CustomUserColorsPlugin")
    description.set("Colors chosen usernames the way you want")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomUserColors"
