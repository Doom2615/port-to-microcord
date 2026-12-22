plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.declutter")
    entrypoint.set("dev.doom2615.equicord.declutter.DeclutterPlugin")
    description.set("Hides decorations such as name plates, server tags and boost icons")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Declutter"
