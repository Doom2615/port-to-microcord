plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.equissant")
    entrypoint.set("dev.doom2615.equicord.equissant.EquissantPlugin")
    description.set("Shows a croissant after every few taps")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Equissant"
