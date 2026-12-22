plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.petpet")
    entrypoint.set("dev.doom2615.equicord.petpet.PetPetPlugin")
    description.set("Makes a head-pat GIF of someone's avatar")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PetPet"
