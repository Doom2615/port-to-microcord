plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.cleanchannelname")
    entrypoint.set("dev.doom2615.equicord.cleanchannelname.CleanChannelNamePlugin")
    description.set("Removes emoji and decoration from channel names")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CleanChannelName"
