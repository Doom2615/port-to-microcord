plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.favoriteanything")
    entrypoint.set("dev.doom2615.equicord.favoriteanything.FavoriteAnythingPlugin")
    description.set("Keeps any picture, video or file and sends it again")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FavoriteAnything"
