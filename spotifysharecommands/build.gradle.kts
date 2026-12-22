plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.spotifysharecommands")
    entrypoint.set("dev.doom2615.equicord.spotifysharecommands.SpotifyShareCommandsPlugin")
    description.set("Adds commands that send the song you play on Spotify")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SpotifyShareCommands"
