plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.normalizemessagelinks")
    entrypoint.set("dev.doom2615.equicord.normalizemessagelinks.NormalizeMessageLinksPlugin")
    description.set("Removes canary and ptb from message links")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NormalizeMessageLinks"
