plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.gifcollections")
    entrypoint.set("dev.doom2615.equicord.gifcollections.GifCollectionsPlugin")
    description.set("Saves GIFs in named collections and sends them again")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GifCollections"
