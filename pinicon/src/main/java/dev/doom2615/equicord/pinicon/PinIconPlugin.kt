package dev.doom2615.equicord.pinicon

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's PinIcon. */
class PinIconPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("pin", "Pinned") {
            if (loadedMessage(it.channelId, it.messageId)?.pinned == true) "📌" else null
        }
    }
}
