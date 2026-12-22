plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.savefavoritegifs")
    entrypoint.set("dev.doom2615.equicord.savefavoritegifs.SaveFavoriteGifsPlugin")
    description.set("Saves the links of your favorite GIFs to a file")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SaveFavoriteGIFs"
