package dev.doom2615.equicord.voicerejoin

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.joinVoice
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val MINUTES = "minutes"

/** Port of Equicord's VoiceRejoin (omaw). */
class VoiceRejoinPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(MINUTES, "Rejoin within (minutes)", default = "5")
    }

    override fun PluginScope.load() {
        val state = saved("last")
        val limit = (settings.getString(MINUTES, "5").toLongOrNull() ?: 5) * 60_000
        val channelId = state.text("channel")?.toLongOrNull() ?: 0
        val recent = System.currentTimeMillis() - (state.text("time")?.toLongOrNull() ?: 0) < limit
        // The gateway needs a moment before a channel can be joined.
        if (channelId > 0 && recent) later(5_000) {
            if (myVoiceChannel() == null && channel(channelId) != null) joinVoice(channelId)
        }
        later(10_000) {
            fun save() = state.edit {
                put("channel", myVoiceChannel() ?: 0)
                put("time", System.currentTimeMillis())
            }
            StoreStream.getVoiceChannelSelected().observeSelectedVoiceChannelId().distinctUntilChanged().each { save() }
            every(60_000) { if (myVoiceChannel() != null) save() }
        }
    }
}
