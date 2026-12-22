plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.platformindicators")
    entrypoint.set("dev.doom2615.equicord.platformindicators.PlatformIndicatorsPlugin")
    description.set("Shows which devices a message author is on")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PlatformIndicators"
