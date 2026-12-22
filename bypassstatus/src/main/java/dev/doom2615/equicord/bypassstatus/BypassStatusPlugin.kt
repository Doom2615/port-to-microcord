package dev.doom2615.equicord.bypassstatus

import android.media.RingtoneManager
import com.discord.api.presence.ClientStatus
import com.discord.stores.UserSettings
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's BypassStatus (Inbestigator). */
class BypassStatusPlugin : Port() {
    override fun PluginScope.load() {
        val chosen = saved("chosen")
        fun toggle(id: Long?, name: String) {
            val add = chosen.text(id.toString()) == null
            chosen.edit { if (add) put(id.toString(), true) else remove(id.toString()) }
            toast(if (add) "$name can always reach you" else "$name follows your status again")
        }
        menu("user", "Bypass Do Not Disturb", USER, visible = { it.userId != null && it.userId != myId }) { toggle(it.userId, userName(it.userId)) }
        menu("channel", "Bypass Do Not Disturb", CHANNEL, visible = { it.channelId != null }) { toggle(it.channelId, channelName(it.channelId)) }
        onNewMessage { message ->
            val ids = listOf(message.author?.id, message.channelId).map { it.toString() }
            if (UserSettings.status.get() != ClientStatus.DND || message.channelId == openChannelId || ids.none { chosen.text(it) != null }) return@onNewMessage
            toast("${message.author?.username}: ${message.content.orEmpty().take(150)}")
            RingtoneManager.getRingtone(applicationContext, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))?.play()
        }
    }
}
