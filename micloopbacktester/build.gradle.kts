plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.micloopbacktester")
    entrypoint.set("dev.doom2615.equicord.micloopbacktester.MicLoopbackTesterPlugin")
    description.set("Plays your microphone back to you")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MicLoopbackTester"
