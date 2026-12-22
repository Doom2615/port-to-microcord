package dev.doom2615.equicord.toastnotifications

import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val DMS = "dms"
private const val MENTIONS = "mentions"
private const val FRIENDS = "friends"
private const val CHANNELS = "channels"

/** Port of Equicord's ToastNotifications (Skully, Ethan, Buzzy). */
class ToastNotificationsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        toggle(DMS, "Direct messages", default = true)
        toggle(MENTIONS, "Mentions", default = true)
        toggle(FRIENDS, "Friends in servers")
        text(CHANNELS, "Always for these channel IDs", "Comma separated")
    }

    override fun PluginScope.load() = onNewMessage { message ->
        if (message.channelId == openChannelId) return@onNewMessage
        val friend = StoreStream.getUserRelationships().getRelationships()[message.author?.id] == ModelUserRelationship.TYPE_FRIEND
        val wanted = settings.getBoolean(DMS, true) && isDm(message.channelId) ||
            settings.getBoolean(MENTIONS, true) && message.mentions.orEmpty().any { it.id == myId } ||
            settings.getBoolean(FRIENDS) && friend ||
            message.channelId.toString() in parseList(settings.getString(CHANNELS))
        if (wanted && StoreStream.getUserRelationships().getRelationships()[message.author?.id] != ModelUserRelationship.TYPE_BLOCKED) {
            val place = if (isDm(message.channelId)) "" else " in ${channelName(message.channelId)}"
            toast("${message.author?.globalName ?: message.author?.username}$place: ${message.content.orEmpty().take(150)}")
        }
    }
}
