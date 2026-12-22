package dev.doom2615.equicord.platformindicators

import com.discord.api.presence.ClientStatus
import com.discord.stores.StoreStream
import dev.doom2615.equicord.messageText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's PlatformIndicators. */
class PlatformIndicatorsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("platform", "Platform") { message ->
            val statuses = message.authorId
                ?.let { StoreStream.getPresences().getPresences()[it]?.clientStatuses }
                ?: return@messageText null
            platforms(statuses.desktopStatus(), statuses.mobileStatus(), statuses.webStatus())
        }
    }
}

internal fun platforms(desktop: ClientStatus, mobile: ClientStatus, web: ClientStatus): String? =
    listOf(desktop to "🖥️", mobile to "📱", web to "🌐")
        .filter { it.first != ClientStatus.OFFLINE && it.first != ClientStatus.INVISIBLE }
        .joinToString("") { it.second }
        .ifEmpty { null }
