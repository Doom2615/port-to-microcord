plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customfoldericons")
    entrypoint.set("dev.doom2615.equicord.customfoldericons.CustomFolderIconsPlugin")
    description.set("Shows a picture you choose on a server folder")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomFolderIcons"
