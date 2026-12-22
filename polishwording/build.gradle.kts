plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.polishwording")
    entrypoint.set("dev.doom2615.equicord.polishwording.PolishWordingPlugin")
    description.set("Fixes apostrophes, capitalization and punctuation in messages you send")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PolishWording"
