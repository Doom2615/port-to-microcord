plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.richpresence")
    entrypoint.set("dev.doom2615.equicord.richpresence.RichPresencePlugin")
    description.set("Shows what you play on Navidrome, Jellyfin, osu!, stats.fm or Gensokyo Radio on your profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RichPresence"
