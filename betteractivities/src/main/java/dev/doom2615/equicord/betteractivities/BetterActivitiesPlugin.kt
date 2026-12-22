package dev.doom2615.equicord.betteractivities

import com.discord.api.activity.ActivityType
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.profileText
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's BetterActivities (D3SOX, Arjix, AutumnVN, thororen). */
class BetterActivitiesPlugin : Port() {
    override fun PluginScope.load() = profileText("all", "All activities") { context ->
        StoreStream.getPresences().getPresences()[context.userId]?.activities.orEmpty().filter { it.type != ActivityType.CUSTOM_STATUS }
            .takeIf { it.size > 1 }?.joinToString("\n") { "• " + listOfNotNull(it.name, it.details, it.state).joinToString(" · ") }
    }
}
