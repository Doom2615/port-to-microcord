plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.ignorecalls")
    entrypoint.set("dev.doom2615.equicord.ignorecalls.IgnoreCallsPlugin")
    description.set("Silences calls from people and groups you choose")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "IgnoreCalls"
