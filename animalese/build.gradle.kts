plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.animalese")
    entrypoint.set("dev.doom2615.equicord.animalese.AnimalesePlugin")
    description.set("Speaks new messages in the open channel like an Animal Crossing villager")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Animalese"
