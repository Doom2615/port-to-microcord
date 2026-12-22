package dev.doom2615.equicord.autodndwhileplaying

import com.discord.api.activity.ActivityType
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.STATUSES
import dev.doom2615.equicord.StatusSwap
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val STATUS = "status"

/** Port of Equicord's AutoDNDWhilePlaying (thororen). */
class AutoDndWhilePlayingPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(STATUS, "Status while playing", "DND", STATUSES)
    }

    override fun PluginScope.load() {
        val swap = StatusSwap()
        StoreStream.getPresences().observeLocalPresence()
            .map { presence -> presence?.activities.orEmpty().any { it.type == ActivityType.PLAYING } }
            .distinctUntilChanged()
            .each { swap.set(it, settings.getString(STATUS, "DND")) }
        onStop { swap.set(false, settings.getString(STATUS, "DND")) }
    }
}
