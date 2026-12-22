plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.songlink")
    entrypoint.set("dev.doom2615.equicord.songlink.SongLinkPlugin")
    description.set("Opens a song on a page with links to every music service")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SongLink"
