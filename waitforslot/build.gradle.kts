plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.waitforslot")
    entrypoint.set("dev.doom2615.equicord.waitforslot.WaitForSlotPlugin")
    description.set("Joins a full voice channel as soon as someone leaves")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "WaitForSlot"
