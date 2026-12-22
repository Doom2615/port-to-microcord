plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.statuswhileactive")
    entrypoint.set("dev.doom2615.equicord.statuswhileactive.StatusWhileActivePlugin")
    description.set("Changes your status while you are in a voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "StatusWhileActive"
