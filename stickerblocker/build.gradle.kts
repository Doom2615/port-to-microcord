plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.stickerblocker")
    entrypoint.set("dev.doom2615.equicord.stickerblocker.StickerBlockerPlugin")
    description.set("Hides stickers you block")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "StickerBlocker"
