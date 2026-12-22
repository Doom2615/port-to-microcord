package dev.doom2615.equicord.waitforslot

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.joinVoice
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.observeVoice
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's WaitForSlot (omaw). */
class WaitForSlotPlugin : Port() {
    override fun PluginScope.load() {
        var waiting: Long? = null
        menu("wait", "Wait For A Slot", CHANNEL, visible = { isFull(it.channelId) }) {
            waiting = it.channelId
            toast("You will join ${channelName(waiting)} when a slot opens")
        }
        observeVoice().each {
            val target = waiting ?: return@each
            if (isFull(target)) return@each
            waiting = null
            joinVoice(target)
            toast("Joined ${channelName(target)}")
        }
    }
}

private fun isFull(channelId: Long?): Boolean {
    val limit = channel(channelId)?.userLimit ?: 0
    return limit > 0 && voiceStates().count { it.channelId == channelId } >= limit
}
