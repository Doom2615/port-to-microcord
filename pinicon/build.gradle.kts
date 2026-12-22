plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.pinicon")
    entrypoint.set("dev.doom2615.equicord.pinicon.PinIconPlugin")
    description.set("Marks pinned messages with a pin")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PinIcon"
