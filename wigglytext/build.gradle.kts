plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.wigglytext")
    entrypoint.set("dev.doom2615.equicord.wigglytext.WigglyTextPlugin")
    description.set("Wiggles text written between `~` signs, like `~hello~`")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "WigglyText"
