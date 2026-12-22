plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fixfileextensions")
    entrypoint.set("dev.doom2615.equicord.fixfileextensions.FixFileExtensionsPlugin")
    description.set("Gives files you upload the ending that lets Discord show them")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FixFileExtensions"
