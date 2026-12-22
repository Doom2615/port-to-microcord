plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fastdeletechannels")
    entrypoint.set("dev.doom2615.equicord.fastdeletechannels.FastDeleteChannelsPlugin")
    description.set("Deletes a channel from its menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FastDeleteChannels"
