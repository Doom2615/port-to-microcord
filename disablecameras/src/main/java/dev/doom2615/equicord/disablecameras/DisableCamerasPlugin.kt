package dev.doom2615.equicord.disablecameras

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.observeVoice
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's DisableCameras (Joona). */
class DisableCamerasPlugin : Port() {
    override fun PluginScope.load() {
        val done = HashSet<Long>()
        observeVoice().each { states ->
            val mine = myVoiceChannel()
            if (mine == null) done.clear()
            // Once per user and call, so a camera turned back on by hand stays on.
            states.values.filter { it.channelId == mine && mine != null && it.userId != myId && done.add(it.userId) }
                .forEach { StoreStream.getMediaSettings().setUserOffScreen(it.userId, true) }
        }
    }
}
