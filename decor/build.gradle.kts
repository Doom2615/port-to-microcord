plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.decor")
    entrypoint.set("dev.doom2615.equicord.decor.DecorPlugin")
    description.set("Shows avatar decorations people made with Decor")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Decor"
