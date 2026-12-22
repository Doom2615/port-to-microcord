plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.contentwarning")
    entrypoint.set("dev.doom2615.equicord.contentwarning.ContentWarningPlugin")
    description.set("Covers messages with words you choose until you tap them")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ContentWarning"
