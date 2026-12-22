plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.triviaai")
    entrypoint.set("dev.doom2615.equicord.triviaai.TriviaAiPlugin")
    description.set("Asks an AI for the answer to a question in a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "TriviaAI"
