package dev.doom2615.equicord.nopendingcount

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val FRIENDS = "friends"
private const val HOME = "home"

/** Port of Vencord's NoPendingCount (amia). */
class NoPendingCountPlugin : Port() {
    override val settingsSchema = pluginSettings {
        toggle(FRIENDS, "Hide friend requests", default = true)
        toggle(HOME, "Hide mentions and unread messages", default = false)
    }

    override fun PluginScope.load() = beforeFrame { root ->
        root.child("tabs_host_bottom_nav_friends_notifications_badge")?.blank(settings.getBoolean(FRIENDS, true))
        root.child("tabs_host_bottom_nav_home_notifications_badge")?.blank(settings.getBoolean(HOME))
    }
}
