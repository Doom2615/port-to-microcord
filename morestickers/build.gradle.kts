plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.morestickers")
    entrypoint.set("dev.doom2615.equicord.morestickers.MoreStickersPlugin")
    description.set("Adds LINE sticker packs and sends their stickers")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MoreStickers"
