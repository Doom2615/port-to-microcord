plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.replypingcontrol")
    entrypoint.set("dev.doom2615.equicord.replypingcontrol.ReplyPingControlPlugin")
    description.set("Choose whether replies to you ping you")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ReplyPingControl"
