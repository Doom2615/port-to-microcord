plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.disablecameras")
    entrypoint.set("dev.doom2615.equicord.disablecameras.DisableCamerasPlugin")
    description.set("Turns everyone's camera off when you join a call")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "DisableCameras"
