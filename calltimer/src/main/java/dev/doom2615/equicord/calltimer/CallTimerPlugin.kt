package dev.doom2615.equicord.calltimer

import android.widget.TextView
import com.discord.widgets.channels.list.items.ChannelListItemVoiceUser
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.observeVoice
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.concurrent.ConcurrentHashMap

/** Port of Vencord's CallTimer (Max, maintained by Nuckyz). */
class CallTimerPlugin : Port() {
    override fun PluginScope.load() {
        val since = ConcurrentHashMap<Long, Pair<Long?, Long>>()
        observeVoice().each { states ->
            since.keys.retainAll(states.keys)
            states.values.forEach { state ->
                if (since[state.userId]?.first != state.channelId) since[state.userId] = state.channelId to System.currentTimeMillis()
            }
        }
        rows("channels_list") { row, item ->
            if (item !is ChannelListItemVoiceUser) return@rows
            val name = row.child("channels_item_voice_user_name") as? TextView ?: return@rows
            val start = since[item.user.id]?.second ?: return@rows
            name.show(name.text.toString().substringBefore(SEPARATOR) + SEPARATOR + clock(System.currentTimeMillis() - start))
        }
        // Rows only redraw on their own when something changes.
        onActivity { activity -> every(1_000) { activity.window.decorView.postInvalidate() } }
    }
}

private const val SEPARATOR = "  ·  "

internal fun clock(ms: Long): String {
    val seconds = ms / 1000
    val tail = "%02d:%02d".format(seconds / 60 % 60, seconds % 60)
    return if (seconds >= 3600) "${seconds / 3600}:$tail" else tail
}
