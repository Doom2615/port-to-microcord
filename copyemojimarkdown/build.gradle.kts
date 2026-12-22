plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copyemojimarkdown")
    entrypoint.set("dev.doom2615.equicord.copyemojimarkdown.CopyEmojiMarkdownPlugin")
    description.set("Copies the custom emojis of a message as text you can paste")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyEmojiMarkdown"
