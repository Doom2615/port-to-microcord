plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.morecommands")
    entrypoint.set("dev.doom2615.equicord.morecommands.MoreCommandsPlugin")
    description.set("Adds choose, gettime, mock, morse and systeminfo commands")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MoreCommands"
