plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.autojumptomessage")
    entrypoint.set("dev.doom2615.equicord.autojumptomessage.AutoJumpToMessagePlugin")
    description.set("Opens the channel of a new message by itself")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AutoJumpToMessage"
