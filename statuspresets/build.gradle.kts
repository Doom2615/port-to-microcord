plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.statuspresets")
    entrypoint.set("dev.doom2615.equicord.statuspresets.StatusPresetsPlugin")
    description.set("Saves custom statuses and sets them again later")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "StatusPresets"
