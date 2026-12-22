plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.channeltabs")
    entrypoint.set("dev.doom2615.equicord.channeltabs.ChannelTabsPlugin")
    description.set("Keeps the channels you choose one tap away")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ChannelTabs"
