package dev.doom2615.equicord.anonymisefilenames

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.text
import dev.doom2615.equicord.uploads
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val METHOD = "method"
private const val FIXED = "fixed"

/** Port of Vencord's AnonymiseFileNames (fawn). */
class AnonymiseFileNamesPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(METHOD, "New name", "random", listOf("random" to "Random letters", "time" to "Current time", "fixed" to "Always the same"))
        text(FIXED, "Fixed name", default = "image")
    }

    override fun PluginScope.load() = uploads { _, name ->
        val base = when (settings.getString(METHOD, "random")) {
            "time" -> System.currentTimeMillis().toString()
            "fixed" -> settings.getString(FIXED, "image")
            else -> (1..7).map { LETTERS.random() }.joinToString("")
        }
        renamed(name, base)
    }
}

private const val LETTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"

/** Keeps the spoiler mark and endings such as ".tar.gz". */
internal fun renamed(name: String, base: String): String {
    val spoiler = if (name.startsWith("SPOILER_")) "SPOILER_" else ""
    val ending = Regex("(\\.tar)?\\.[^.]+$").find(name.removePrefix("SPOILER_"))?.value.orEmpty()
    return spoiler + base + ending
}
