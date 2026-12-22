package dev.doom2615.equicord.rolecoloreverywhere

import android.graphics.Color
import android.widget.TextView
import com.discord.stores.StoreStream
import com.discord.widgets.channels.list.items.ChannelListItemVoiceUser
import com.discord.widgets.chat.list.entries.MessageEntry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.child
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.util.WeakHashMap

private const val VOICE_LIST = "voice"
private const val TEXT = "text"

/** Port of Vencord's RoleColorEverywhere (KingFish, lewisakura, AutumnVN and others). */
class RoleColorEverywherePlugin : Port() {
    override val settingsSchema = pluginSettings {
        toggle(VOICE_LIST, "Voice channel users", default = true)
        toggle(TEXT, "Message text")
    }

    override fun PluginScope.load() {
        fun color(guildId: Long?, userId: Long?) =
            StoreStream.getGuilds().getMember(guildId ?: 0, userId ?: 0)?.color?.takeIf { it and 0xFFFFFF != 0 }?.let { it or Color.BLACK }
        rows("channels_list") { row, item ->
            if (item !is ChannelListItemVoiceUser || !settings.getBoolean(VOICE_LIST, true)) return@rows
            color(item.channel.guildId, item.user.id)?.let { (row.child("channels_item_voice_user_name") as? TextView)?.setTextColor(it) }
        }
        rows("chat_list_recycler") { row, item ->
            if (item !is MessageEntry || !settings.getBoolean(TEXT)) return@rows
            val color = color(channel(item.message.channelId)?.guildId, item.message.author?.id)
            val text = row.child("chat_list_adapter_item_text") as? TextView ?: return@rows
            // Rows are reused, so the usual color comes back for people without a role color.
            val usual = normal.getOrPut(text) { text.currentTextColor }
            text.setTextColor(color ?: usual)
        }
    }

    private val normal = WeakHashMap<TextView, Int>()
}
