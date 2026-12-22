plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bypasspinprompt")
    entrypoint.set("dev.doom2615.equicord.bypasspinprompt.BypassPinPromptPlugin")
    description.set("Pins or unpins a message without asking first")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BypassPinPrompt"
