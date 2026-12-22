plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.toastnotifications")
    entrypoint.set("dev.doom2615.equicord.toastnotifications.ToastNotificationsPlugin")
    description.set("Shows new messages as notices inside the app")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ToastNotifications"
