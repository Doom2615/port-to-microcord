plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customcommands")
    entrypoint.set("dev.doom2615.equicord.customcommands.CustomCommandsPlugin")
    description.set("Your own slash commands that send saved text")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomCommands"
