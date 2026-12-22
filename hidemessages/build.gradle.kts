plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.hidemessages")
    entrypoint.set("dev.doom2615.equicord.hidemessages.HideMessagesPlugin")
    description.set("Hides messages and direct messages until you restart")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "HideMessages"
