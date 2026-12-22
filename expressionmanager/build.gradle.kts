plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.expressionmanager")
    entrypoint.set("dev.doom2615.equicord.expressionmanager.ExpressionManagerPlugin")
    description.set("Copies emojis and stickers from messages into your servers")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ExpressionManager"
