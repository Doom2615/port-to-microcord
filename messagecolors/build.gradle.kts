plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.messagecolors")
    entrypoint.set("dev.doom2615.equicord.messagecolors.MessageColorsPlugin")
    description.set("Shows color codes in messages in their color")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MessageColors"
