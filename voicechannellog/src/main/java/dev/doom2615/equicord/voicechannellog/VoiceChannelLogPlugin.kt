package dev.doom2615.equicord.voicechannellog

import com.discord.api.voice.state.VoiceState
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.observeVoice
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

private const val MAX_LINES = 500

/** Port of Equicord's VoiceChannelLog (Sqaaakoi and others). */
class VoiceChannelLogPlugin : Port() {
    override fun PluginScope.load() {
        val log = ArrayDeque<Pair<Set<Long>, String>>()
        var before: Map<Long, VoiceState>? = null
        observeVoice().each { now ->
            val time = DateFormat.getTimeInstance(DateFormat.SHORT).format(Date())
            before?.let { old ->
                (old.keys + now.keys).forEach { id ->
                    val change = change(old[id], now[id]) ?: return@forEach
                    val channels = setOfNotNull(old[id]?.channelId, now[id]?.channelId)
                    synchronized(log) {
                        log.addFirst(channels to "$time  ${userName(id)} $change")
                        if (log.size > MAX_LINES) log.removeLast()
                    }
                }
            }
            before = now
        }
        menu("log", "View Voice Log", CHANNEL, visible = { it.channelId != null && channel(it.channelId)?.type in setOf(1, 2, 3, 13) }) { context ->
            val lines = synchronized(log) { log.filter { context.channelId in it.first }.map { Entry(it.second) } }
            listPage("Voice log", channelName(context.channelId), lines)
        }
    }
}

internal fun change(old: VoiceState?, new: VoiceState?): String? = when {
    old?.channelId == null && new?.channelId == null -> null
    old?.channelId == null -> "joined"
    new?.channelId == null -> "left"
    old.channelId != new.channelId -> "moved to ${channelName(new.channelId)}"
    old.mute != new.mute -> if (new.mute) "was server muted" else "was server unmuted"
    old.deaf != new.deaf -> if (new.deaf) "was server deafened" else "was server undeafened"
    old.selfMute != new.selfMute -> if (new.selfMute) "muted" else "unmuted"
    old.selfDeaf != new.selfDeaf -> if (new.selfDeaf) "deafened" else "undeafened"
    old.selfVideo != new.selfVideo -> if (new.selfVideo) "turned camera on" else "turned camera off"
    old.selfStream != new.selfStream -> if (new.selfStream) "started streaming" else "stopped streaming"
    else -> null
}
