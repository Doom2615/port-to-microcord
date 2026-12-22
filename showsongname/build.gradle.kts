plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showsongname")
    entrypoint.set("dev.doom2615.equicord.showsongname.ShowSongNamePlugin")
    description.set("Shows the song instead of just Spotify in the member list")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowSongName"
