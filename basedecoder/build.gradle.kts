plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.basedecoder")
    entrypoint.set("dev.doom2615.equicord.basedecoder.BaseDecoderPlugin")
    description.set("Decodes Base64 text found in a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BaseDecoder"
