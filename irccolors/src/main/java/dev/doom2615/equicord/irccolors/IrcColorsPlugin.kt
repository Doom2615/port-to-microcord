package dev.doom2615.equicord.irccolors

import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.serverId
import dev.doom2615.equicord.setNameColor
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's IrcColors (Grzesiek11, jamesbt365). */
private const val SEED = "seed"
private const val DMS_ONLY = "dms_only"

class IrcColorsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(SEED, "Seed", "Change to shuffle the colors")
        toggle(DMS_ONLY, "Only in direct messages")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.decorate { views, message ->
            val author = message.authorId ?: return@decorate
            if (scope.settings.getBoolean(DMS_ONLY) && message.serverId != null) return@decorate
            views.author?.setNameColor(userColor(author, scope.settings.getString(SEED)))
        }
    }
}

/** A light, saturated color picked by the user's ID. */
internal fun userColor(userId: Long, seed: String): Int {
    val hue = "$userId$seed".hashCode().mod(360)
    // HSL with full saturation and 70% lightness.
    fun channel(offset: Int): Int {
        val k = (offset + hue / 30f) % 12
        val value = 0.7f - 0.3f * maxOf(-1f, minOf(k - 3, 9 - k, 1f))
        return (value * 255).toInt()
    }
    return (0xFF shl 24) or (channel(0) shl 16) or (channel(8) shl 8) or channel(4)
}
