plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showtimeoutduration")
    entrypoint.set("dev.doom2615.equicord.showtimeoutduration.ShowTimeoutDurationPlugin")
    description.set("Shows how much longer a timeout lasts next to names in chat")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowTimeoutDuration"
