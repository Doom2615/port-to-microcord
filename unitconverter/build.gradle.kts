plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.unitconverter")
    entrypoint.set("dev.doom2615.equicord.unitconverter.UnitConverterPlugin")
    description.set("Converts the units in a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UnitConverter"
