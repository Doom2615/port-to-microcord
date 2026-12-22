plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showmessageembeds")
    entrypoint.set("dev.doom2615.equicord.showmessageembeds.ShowMessageEmbedsPlugin")
    description.set("Shows the title, text and picture of a link that has no embed")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowMessageEmbeds"
