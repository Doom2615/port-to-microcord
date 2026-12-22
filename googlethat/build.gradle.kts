plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.googlethat")
    entrypoint.set("dev.doom2615.equicord.googlethat.GoogleThatPlugin")
    description.set("Adds /googlethat to send a search link")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GoogleThat"
