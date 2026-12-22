plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.musiccontrols")
    entrypoint.set("dev.doom2615.equicord.musiccontrols.MusicControlsPlugin")
    description.set("Adds a header button with controls for whatever is playing on your phone")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MusicControls"
