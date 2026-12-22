package dev.doom2615.equicord.customusercolors

import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.parsePairs
import dev.doom2615.equicord.setNameColor
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's CustomUserColors. */
private const val COLORS = "colors"

class CustomUserColorsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(COLORS, "Colors", "userId=#RRGGBB; userId=#RRGGBB")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        var source = ""
        var colors = emptyMap<Long, Int>()
        scope.decorate { views, message ->
            val text = scope.settings.getString(COLORS)
            if (text != source) {
                source = text
                colors = parseColors(text)
            }
            colors[message.authorId]?.let { views.author?.setNameColor(it) }
        }
    }
}

internal fun parseColors(text: String): Map<Long, Int> = parsePairs(text).mapNotNull { (id, color) ->
    val userId = id.toLongOrNull() ?: return@mapNotNull null
    val rgb = color.removePrefix("#").takeIf { it.length == 6 }?.toIntOrNull(16) ?: return@mapNotNull null
    userId to (rgb or (0xFF shl 24))
}.toMap()
