plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.silenceusers")
    entrypoint.set("dev.doom2615.equicord.silenceusers.SilenceUsersPlugin")
    description.set("Ignores mentions from people you choose")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SilenceUsers"
