plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customtimestamps")
    entrypoint.set("dev.doom2615.equicord.customtimestamps.CustomTimestampsPlugin")
    description.set("Shows message times in your own format")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomTimestamps"
