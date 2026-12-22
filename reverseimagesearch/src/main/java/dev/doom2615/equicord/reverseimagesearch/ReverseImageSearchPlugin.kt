package dev.doom2615.equicord.reverseimagesearch

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openUrl
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.net.URLEncoder
import rx.Completable

/** Port of Equicord's ReverseImageSearch. */
private const val ENGINE = "engine"
private val ENGINES = linkedMapOf(
    "lens" to ("Google Lens" to "https://lens.google.com/uploadbyurl?url="),
    "tineye" to ("TinEye" to "https://tineye.com/search?url="),
    "yandex" to ("Yandex" to "https://yandex.com/images/search?rpt=imageview&url="),
    "saucenao" to ("SauceNAO" to "https://saucenao.com/search.php?url="),
)

class ReverseImageSearchPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        choice(ENGINE, "Search with", default = "lens", options = ENGINES.map { it.key to it.value.first })
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun image(channelId: Long?, messageId: Long?) = loadedMessage(channelId, messageId)?.attachments.orEmpty()
            .firstOrNull { it.contentType?.startsWith("image/") == true }
        scope.menu(
            "reverse", "Search Image", PluginContextMenuSurface.MESSAGE,
            visible = { image(it.channelId, it.messageId) != null },
        ) { context ->
            val file = image(context.channelId, context.messageId) ?: return@menu
            val url = imageSearchUrl(scope.settings.getString(ENGINE, "lens"), file.url)
            scope.runOnMainThread { it.openUrl(url) }
        }
    }
}

internal fun imageSearchUrl(engine: String, image: String) =
    (ENGINES[engine] ?: ENGINES.getValue("lens")).second + URLEncoder.encode(image, "UTF-8")
