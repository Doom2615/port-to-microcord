plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.hopon")
    entrypoint.set("dev.doom2615.equicord.hopon.HopOnPlugin")
    description.set("Opens a link when a message in the open channel matches your pattern")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "HopOn"
