package dev.doom2615.equicord.voicestats

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.length
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.profileText
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's VoiceStats. */
class VoiceStatsPlugin : Port() {
    override fun PluginScope.load() {
        val times = saved("minutes")
        every(60_000) {
            val mine = myVoiceChannel() ?: return@every
            val people = voiceStates().filter { it.channelId == mine && it.userId != myId }
            if (people.isNotEmpty()) times.edit { people.forEach { put(it.userId.toString(), optInt(it.userId.toString()) + 1) } }
        }
        profileText("time", "Time in voice together") { profile ->
            times.text(profile.userId.toString())?.toLongOrNull()?.let { length(it * 60_000) }
        }
    }
}
