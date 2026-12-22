plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.jumpto")
    entrypoint.set("dev.doom2615.equicord.jumpto.JumpToPlugin")
    description.set("Adds Jump To First Message to channel menus")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "JumpTo"
