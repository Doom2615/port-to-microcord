plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.viewraw")
    entrypoint.set("dev.doom2615.equicord.viewraw.ViewRawPlugin")
    description.set("Adds View Raw to the message menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ViewRaw"
