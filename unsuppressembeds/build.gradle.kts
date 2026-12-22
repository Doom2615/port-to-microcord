plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.unsuppressembeds")
    entrypoint.set("dev.doom2615.equicord.unsuppressembeds.UnsuppressEmbedsPlugin")
    description.set("Hides or brings back the embeds of a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UnsuppressEmbeds"
