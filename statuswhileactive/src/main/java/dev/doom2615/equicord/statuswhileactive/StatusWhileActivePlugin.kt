package dev.doom2615.equicord.statuswhileactive

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.STATUSES
import dev.doom2615.equicord.StatusSwap
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val STATUS = "status"

/** Port of Equicord's StatusWhileActive (smuki). */
class StatusWhileActivePlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(STATUS, "Status while in voice", "DND", STATUSES)
    }

    override fun PluginScope.load() {
        val swap = StatusSwap()
        StoreStream.getVoiceChannelSelected().observeSelectedVoiceChannelId().distinctUntilChanged()
            .each { swap.set(it > 0, settings.getString(STATUS, "DND")) }
        onStop { swap.set(false, settings.getString(STATUS, "DND")) }
    }
}
