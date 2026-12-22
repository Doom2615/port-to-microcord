plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.nopendingcount")
    entrypoint.set("dev.doom2615.equicord.nopendingcount.NoPendingCountPlugin")
    description.set("Hides the counts on the friends and home tabs")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NoPendingCount"
