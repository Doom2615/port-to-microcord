plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.markdowntables")
    entrypoint.set("dev.doom2615.equicord.markdowntables.MarkdownTablesPlugin")
    description.set("Lines up tables written in Markdown")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MarkdownTables"
