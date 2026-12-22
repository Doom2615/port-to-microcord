package dev.doom2615.equicord.writeuppercase

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

private const val BLOCKED = "blocked"
private const val DEFAULT_BLOCKED = "http, https, ok"

/** Port of Equicord's WriteUpperCase (Samwich, KrystalSkull). */
class WriteUpperCasePlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(BLOCKED, "Not capitalized", "Sentences starting with these stay as typed (comma separated)", DEFAULT_BLOCKED)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND) { capitalize(it, scope.settings.getString(BLOCKED, DEFAULT_BLOCKED)) }
    }
}

private val SENTENCE_START = Regex("(?<=^|[.!?]['\")\\]]{0,8}\\s{1,20})\\S+")

internal fun capitalize(content: String, blocked: String): String {
    val words = blocked.split(",").map(String::trim).filter(String::isNotEmpty)
    return SENTENCE_START.replace(content) { match ->
        val word = match.value
        if (words.any { word.startsWith(it, ignoreCase = true) }) word else word.replaceFirstChar(Char::uppercaseChar)
    }
}
