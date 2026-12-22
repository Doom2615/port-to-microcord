package dev.doom2615.equicord.streaks

import android.widget.TextView
import com.discord.api.channel.Channel
import com.discord.widgets.channels.list.items.ChannelListItemPrivate
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.profileText
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import java.util.TimeZone

/** Port of Equicord's Streaks. */
class StreaksPlugin : Port() {
    override fun PluginScope.load() {
        val streaks = saved("streaks")
        fun note(userId: Long, mine: Boolean) {
            val key = userId.toString()
            val old = Streak.parse(streaks.text(key))
            val new = old.note(today(), mine)
            if (new != old) streaks.edit { put(key, new.toString()) }
        }
        fun friend(channelId: Long) = channel(channelId)?.takeIf { it.type == Channel.DM }?.recipients?.firstOrNull()?.id
        onNewMessage { message -> friend(message.channelId)?.let { note(it, mine = false) } }
        ui.registerMessageInterceptor(pluginMessageInterceptor("mine", SEND, transform = { message ->
            friend(message.channelId)?.let { note(it, mine = true) }
            message
        }))
        profileText("streak", "Streak") { profile ->
            Streak.parse(streaks.text(profile.userId.toString())).days(today()).takeIf { it > 1 }?.let { "🔥 $it days in a row" }
        }
        rows("channels_list") { row, item ->
            if (item !is ChannelListItemPrivate) return@rows
            val id = item.channel.recipients?.singleOrNull()?.id ?: return@rows
            val name = row.child("channels_list_item_private_name") as? TextView ?: return@rows
            val days = Streak.parse(streaks.text(id.toString())).days(today())
            name.show(name.text.toString().substringBefore(MARK) + if (days > 1) "$MARK$days" else "")
        }
    }
}

private const val MARK = "  🔥"

private fun today() = (System.currentTimeMillis() + TimeZone.getDefault().getOffset(System.currentTimeMillis())) / 86_400_000

/** A day counts once both people wrote on it. */
internal data class Streak(val count: Int, val lastFull: Long, val myDay: Long, val theirDay: Long) {
    fun note(day: Long, mine: Boolean): Streak {
        val next = if (mine) copy(myDay = day) else copy(theirDay = day)
        if (next.myDay != day || next.theirDay != day || lastFull == day) return next
        return next.copy(count = if (lastFull == day - 1) count + 1 else 1, lastFull = day)
    }

    fun days(day: Long) = if (lastFull >= day - 1) count else 0

    override fun toString() = "$count,$lastFull,$myDay,$theirDay"

    companion object {
        fun parse(text: String?): Streak = text?.split(",")?.mapNotNull(String::toLongOrNull)?.takeIf { it.size == 4 }
            ?.let { Streak(it[0].toInt(), it[1], it[2], it[3]) } ?: Streak(0, 0, 0, 0)
    }
}
