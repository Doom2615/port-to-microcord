plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.signature")
    entrypoint.set("dev.doom2615.equicord.signature.SignaturePlugin")
    description.set("Adds your signature to the end of messages you send")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Signature"
