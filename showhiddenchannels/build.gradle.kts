plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showhiddenchannels")
    entrypoint.set("dev.doom2615.equicord.showhiddenchannels.ShowHiddenChannelsPlugin")
    description.set("Lists the channels of a server you cannot open")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowHiddenChannels"
