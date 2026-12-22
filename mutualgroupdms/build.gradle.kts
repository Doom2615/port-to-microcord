plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.mutualgroupdms")
    entrypoint.set("dev.doom2615.equicord.mutualgroupdms.MutualGroupDmsPlugin")
    description.set("Shows the group chats you share with a user on their profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MutualGroupDms"
