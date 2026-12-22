plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.volumebooster")
    entrypoint.set("dev.doom2615.equicord.volumebooster.VolumeBoosterPlugin")
    description.set("Raises a user's volume above the usual limit")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VolumeBooster"
