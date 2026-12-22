package dev.doom2615.equicord.ignorecalls

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's IgnoreCalls (TheArmagan). */
class IgnoreCallsPlugin : Port() {
    override fun PluginScope.load() {
        val ignored = saved("ignored")
        menu("ignore", "Ignore / Allow Calls", CHANNEL, visible = { isDm(it.channelId) }) { context ->
            val key = context.channelId.toString()
            val ignore = ignored.text(key) == null
            ignored.edit { if (ignore) put(key, true) else remove(key) }
            toast(if (ignore) "Calls from ${channelName(context.channelId)} are ignored" else "Calls from ${channelName(context.channelId)} ring again")
        }
        StoreStream.getCallsIncoming().observeIncoming().each { calls ->
            calls.filter { ignored.text(it.toString()) != null }.forEach(StoreStream.getCallsIncoming()::removeIncomingCall)
        }
    }
}
