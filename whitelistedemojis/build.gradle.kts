plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.whitelistedemojis")
    entrypoint.set("dev.doom2615.equicord.whitelistedemojis.WhitelistedEmojisPlugin")
    description.set("Shows custom emojis as text except the ones you allow")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "WhitelistedEmojis"
