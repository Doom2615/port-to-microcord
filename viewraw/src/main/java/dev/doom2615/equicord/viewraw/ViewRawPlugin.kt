package dev.doom2615.equicord.viewraw

import com.discord.stores.StoreStream
import dev.doom2615.equicord.copyToClipboard
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginContextMenuItem
import rx.Completable

/** Port of the message part of Equicord's ViewRaw (KingFish, Ven, rad, ImLvna). */
class ViewRawPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerContextMenuItem(pluginContextMenuItem(
            "view_raw", "View Raw", PluginContextMenuSurface.MESSAGE, onClick = { context ->
                val channelId = context.channelId
                val messageId = context.messageId
                val message = if (channelId != null && messageId != null) {
                    StoreStream.getMessages().getMessage(channelId, messageId)
                } else {
                    null
                }
                if (message == null) {
                    scope.dialogs.alert("View Raw", "This message is not loaded.")
                } else {
                    val content = message.content.orEmpty()
                    scope.dialogs.confirm(
                        "Raw Message",
                        "Content:\n$content\n\nData:\n${message.toString().replace(", ", ",\n")}",
                        "Copy Content",
                    ) { scope.applicationContext.copyToClipboard(content) }
                }
            },
        ))
    }
}
