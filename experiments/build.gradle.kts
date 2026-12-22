plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.experiments")
    entrypoint.set("dev.doom2615.equicord.experiments.ExperimentsPlugin")
    description.set("Turns Discord experiments in Microcord on or off by name")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Experiments"
