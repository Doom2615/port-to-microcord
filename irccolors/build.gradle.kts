plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.irccolors")
    entrypoint.set("dev.doom2615.equicord.irccolors.IrcColorsPlugin")
    description.set("Gives every username its own color")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "IrcColors"
