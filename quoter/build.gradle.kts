plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.quoter")
    entrypoint.set("dev.doom2615.equicord.quoter.QuoterPlugin")
    description.set("Makes a picture of a message as a quote and sends it")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Quoter"
