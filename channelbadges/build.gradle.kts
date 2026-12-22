plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.channelbadges")
    entrypoint.set("dev.doom2615.equicord.channelbadges.ChannelBadgesPlugin")
    description.set("Marks channels by type, such as announcement, forum or age-restricted")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ChannelBadges"
