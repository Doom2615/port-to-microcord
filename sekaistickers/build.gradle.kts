plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.sekaistickers")
    entrypoint.set("dev.doom2615.equicord.sekaistickers.SekaiStickersPlugin")
    description.set("Makes Project Sekai stickers with your own text")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SekaiStickers"
