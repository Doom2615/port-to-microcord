package dev.doom2615.equicord.silenceusers

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor

/** Port of Equicord's SilenceUsers. */
class SilenceUsersPlugin : Port() {
    override fun PluginScope.load() {
        val silenced = saved("silenced")
        menu("silence", "Silence / Unsilence Mentions", USER, visible = { it.userId != null && it.userId != myId }) { context ->
            val key = context.userId.toString()
            val silence = silenced.text(key) == null
            silenced.edit { if (silence) put(key, true) else remove(key) }
            toast(if (silence) "Mentions from ${userName(context.userId)} are silenced" else "Mentions from ${userName(context.userId)} are back")
        }
        ui.registerMessageInterceptor(pluginMessageInterceptor("mentions", RECEIVE, transform = { message ->
            if (silenced.text(message.author?.id.toString()) == null) message
            else message.copy(mentions = message.mentions.orEmpty().filter { it.id != myId }, mentionRoles = emptyList(), mentionEveryone = false)
        }))
    }
}
