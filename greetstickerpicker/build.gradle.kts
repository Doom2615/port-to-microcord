plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.greetstickerpicker")
    entrypoint.set("dev.doom2615.equicord.greetstickerpicker.GreetStickerPickerPlugin")
    description.set("Lets you pick which sticker to wave with")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GreetStickerPicker"
