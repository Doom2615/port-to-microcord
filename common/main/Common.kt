package dev.doom2615.equicord

import android.app.Service
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.view.Gravity
import android.widget.TextView
import com.discord.models.message.Message
import dev.mantikafasi.manticord.plugins.api.PluginComposerZone
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginComposerContribution
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor

/** Lets Microcord's package query find the plugin APK. */
class DiscoveryService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}

/** The message with [transform] applied to its text; the same instance when nothing changed. */
fun Message.mapContent(transform: (String) -> String): Message {
    val old = content ?: return this
    val new = transform(old)
    return if (new == old) this else copy(content = new)
}

fun PluginScope.interceptContent(
    vararg types: PluginMessageInterceptionType,
    transform: (String) -> String,
) {
    ui.registerMessageInterceptor(
        pluginMessageInterceptor("content", *types, transform = { it.mapContent(transform) }),
    )
}

/** A composer button that flips between [off] and [on]. */
fun PluginScope.composerToggle(off: String, on: String, isOn: () -> Boolean, toggle: () -> Unit) {
    fun show(view: TextView) {
        view.text = if (isOn()) on else off
        view.alpha = if (isOn()) 1f else 0.5f
        view.contentDescription = "$on: ${if (isOn()) "enabled" else "disabled"}"
    }
    ui.registerComposer(
        pluginComposerContribution("toggle", PluginComposerZone.INSIDE_END, { context ->
            TextView(context).apply {
                gravity = Gravity.CENTER
                textSize = 18f
                val size = (40 * (context.resources?.displayMetrics?.density ?: 1f)).toInt()
                minWidth = size
                minHeight = size
                setOnClickListener {
                    toggle()
                    show(this)
                }
            }
        }) {
            title = on
            bind = { view, _ -> show(view as TextView) }
        },
    )
}

fun Context.copyToClipboard(text: String) {
    (getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(ClipData.newPlainText("Microcord", text))
}
