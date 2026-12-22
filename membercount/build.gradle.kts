plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.membercount")
    entrypoint.set("dev.doom2615.equicord.membercount.MemberCountPlugin")
    description.set("Shows how many members a server has and how many are online")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MemberCount"
