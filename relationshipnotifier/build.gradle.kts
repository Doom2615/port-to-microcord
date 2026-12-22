plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.relationshipnotifier")
    entrypoint.set("dev.doom2615.equicord.relationshipnotifier.RelationshipNotifierPlugin")
    description.set("Tells you when a friend or server disappears from your list")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RelationshipNotifier"
