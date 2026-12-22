plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.alwaystrust")
    entrypoint.set("dev.doom2615.equicord.alwaystrust.AlwaysTrustPlugin")
    description.set("Opens links without asking whether you trust the site")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AlwaysTrust"
