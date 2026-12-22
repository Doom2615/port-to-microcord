plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.notypinganimation")
    entrypoint.set("dev.doom2615.equicord.notypinganimation.NoTypingAnimationPlugin")
    description.set("Stops the moving typing dots")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NoTypingAnimation"
