plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.autodndwhileplaying")
    entrypoint.set("dev.doom2615.equicord.autodndwhileplaying.AutoDndWhilePlayingPlugin")
    description.set("Changes your status while you play a game")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AutoDNDWhilePlaying"
