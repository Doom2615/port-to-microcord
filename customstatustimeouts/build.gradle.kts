plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customstatustimeouts")
    entrypoint.set("dev.doom2615.equicord.customstatustimeouts.CustomStatusTimeoutsPlugin")
    description.set("Sets a custom status that clears after any time you choose")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomStatusTimeouts"
