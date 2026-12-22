plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.toneindicators")
    entrypoint.set("dev.doom2615.equicord.toneindicators.ToneIndicatorsPlugin")
    description.set("Explains tone indicators like /j under messages")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ToneIndicators"
