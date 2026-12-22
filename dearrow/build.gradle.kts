plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.dearrow")
    entrypoint.set("dev.doom2615.equicord.dearrow.DearrowPlugin")
    description.set("Replaces clickbait YouTube titles and thumbnails with better ones")
    manticordVersionMinimum.set(4)
    manticordVersionMaximumExclusive.set(5)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Dearrow"
