plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.textreplace")
    entrypoint.set("dev.doom2615.equicord.textreplace.TextReplacePlugin")
    description.set("Replaces text in messages using your own rules")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "TextReplace"
