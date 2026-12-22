plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.whoswatching")
    entrypoint.set("dev.doom2615.equicord.whoswatching.WhosWatchingPlugin")
    description.set("Shows who is watching your stream")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "WhosWatching"
