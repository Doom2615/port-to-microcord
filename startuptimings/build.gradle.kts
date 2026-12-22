plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.startuptimings")
    entrypoint.set("dev.doom2615.equicord.startuptimings.StartupTimingsPlugin")
    description.set("Adds `/startuptimings` to see how long the app took to start")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "StartupTimings"
