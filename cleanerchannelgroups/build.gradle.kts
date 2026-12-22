plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.cleanerchannelgroups")
    entrypoint.set("dev.doom2615.equicord.cleanerchannelgroups.CleanerChannelGroupsPlugin")
    description.set("Hides every channel of a collapsed category, unread ones too")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CleanerChannelGroups"
