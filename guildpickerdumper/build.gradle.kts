plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.guildpickerdumper")
    entrypoint.set("dev.doom2615.equicord.guildpickerdumper.GuildPickerDumperPlugin")
    description.set("Downloads every emoji and sticker of a server as a zip")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GuildPickerDumper"
