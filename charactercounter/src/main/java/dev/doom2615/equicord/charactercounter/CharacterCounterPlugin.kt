package dev.doom2615.equicord.charactercounter

import android.view.Gravity
import android.widget.TextView
import com.discord.stores.StoreStream
import com.discord.utilities.messagesend.MessageSendCoordinator
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginComposerZone
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginComposerContribution
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's CharacterCounter (thororen, creations). */
private const val COLORS = "colors"

class CharacterCounterPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        toggle(COLORS, "Color near the limit", default = true)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerComposer(pluginComposerContribution("counter", PluginComposerZone.INSIDE_END, { context ->
            TextView(context).apply {
                textSize = 11f
                gravity = Gravity.CENTER_VERTICAL
            }
        }) {
            title = "Character Counter"
            isVisible = { it.text.isNotEmpty() }
            bind = { view, composer ->
                val limit = MessageSendCoordinator.characterLimit(StoreStream.getUsers().getMe().premiumTier)
                val length = composer.text.length
                (view as TextView).text = "$length/$limit"
                view.setTextColor(if (scope.settings.getBoolean(COLORS, true)) color(length, limit) else MUTED)
            }
        })
    }
}

private const val MUTED = 0xFF949BA4.toInt()

internal fun color(length: Int, limit: Int): Int = when (length * 100 / limit) {
    in 0 until 50 -> MUTED
    in 50 until 75 -> 0xFFF0B232.toInt()
    in 75 until 90 -> 0xFFF57731.toInt()
    else -> 0xFFF23F43.toInt()
}
