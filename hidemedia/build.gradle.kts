plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.hidemedia")
    entrypoint.set("dev.doom2615.equicord.hidemedia.HideMediaPlugin")
    description.set("Hides or shows the attachments and embeds of a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "HideMedia"
