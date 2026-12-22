package dev.doom2615.equicord.fontloader

import android.graphics.Typeface
import android.os.Build
import android.widget.TextView
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.eachView
import dev.doom2615.equicord.http
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.safeName
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.io.File
import java.net.URLEncoder
import java.util.WeakHashMap

private const val FONT = "font"

/** Port of Equicord's FontLoader (vmohammad). */
class FontLoaderPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(FONT, "Font name", "As on fonts.google.com, like Comic Neue. Turn the plugin off and on after a change.")
    }

    override fun PluginScope.load() {
        val name = settings.getString(FONT).trim()
        if (name.isEmpty()) return
        var fonts: List<Typeface>? = null
        background("Font") {
            fonts = listOf(400, 700).map { weight ->
                val file = File(storage.filesDir, "${safeName(name)}-$weight.ttf")
                if (!file.exists()) {
                    // Without a browser's name in the request, Google answers with plain TrueType files.
                    val css = http("https://fonts.googleapis.com/css2?family=${URLEncoder.encode(name, "UTF-8")}:wght@$weight")
                    file.writeBytes(download(checkNotNull(fontFile(css)) { "Google has no font called $name" }, 8 * 1024 * 1024))
                }
                Typeface.createFromFile(file)
            }
        }
        val before = WeakHashMap<TextView, Typeface?>()
        beforeFrame { root ->
            val (plain, bold) = fonts ?: return@beforeFrame
            root.eachView { view ->
                if (view !is TextView || view.typeface === plain || view.typeface === bold) return@eachView
                // Monospace text is code and stays as it is.
                if (view.typeface === Typeface.MONOSPACE) return@eachView
                before[view] = view.typeface
                view.typeface = if (view.typeface?.isBold == true || Build.VERSION.SDK_INT >= 28 && (view.typeface?.weight ?: 400) >= 600) bold else plain
            }
        }
        onStop { onMain { before.forEach { (view, typeface) -> view.typeface = typeface } } }
    }
}

internal fun fontFile(css: String) = Regex("url\\((https://fonts\\.gstatic\\.com/[^)]+)\\)").find(css)?.groupValues?.get(1)
