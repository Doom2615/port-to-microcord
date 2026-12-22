plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.timezones")
    entrypoint.set("dev.doom2615.equicord.timezones.TimezonesPlugin")
    description.set("Shows the local time of people you choose")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Timezones"
