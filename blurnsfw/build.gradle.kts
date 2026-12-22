plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.blurnsfw")
    entrypoint.set("dev.doom2615.equicord.blurnsfw.BlurNsfwPlugin")
    description.set("Covers pictures in age-restricted channels until you tap them")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BlurNSFW"
