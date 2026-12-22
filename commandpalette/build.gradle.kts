plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.commandpalette")
    entrypoint.set("dev.doom2615.equicord.commandpalette.CommandPalettePlugin")
    description.set("Finds channels, people, servers and actions from one search box")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CommandPalette"
