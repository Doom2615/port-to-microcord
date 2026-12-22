plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.talkinreverse")
    entrypoint.set("dev.doom2615.equicord.talkinreverse.TalkInReversePlugin")
    description.set("Adds a button that reverses the messages you send")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "TalkInReverse"
