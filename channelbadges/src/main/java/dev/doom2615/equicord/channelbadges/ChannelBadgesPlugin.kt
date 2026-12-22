package dev.doom2615.equicord.channelbadges

import android.widget.TextView
import com.discord.widgets.channels.list.items.ChannelListItemTextChannel
import com.discord.widgets.channels.list.items.ChannelListItemVoiceChannel
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ChannelBadges (Creations). */
class ChannelBadgesPlugin : Port() {
    override fun PluginScope.load() = rows("channels_list") { row, item ->
        val channel = when (item) {
            is ChannelListItemTextChannel -> item.channel
            is ChannelListItemVoiceChannel -> item.channel
            else -> return@rows
        }
        val name = (row.child("channels_item_channel_name") ?: row.child("channels_item_voice_channel_name")) as? TextView ?: return@rows
        name.show(name.text.toString().substringBefore(SEPARATOR) + badge(channel.type, channel.nsfw == true)?.let { SEPARATOR + it }.orEmpty())
    }
}

private const val SEPARATOR = "   "

internal fun badge(type: Int, nsfw: Boolean): String? = when {
    nsfw -> "NSFW"
    type == 2 -> "Voice"
    type == 5 -> "News"
    type == 13 -> "Stage"
    type == 14 -> "Directory"
    type == 15 -> "Forum"
    type == 16 -> "Media"
    else -> null
}
