package dev.doom2615.equicord.ingtoninator

import dev.doom2615.equicord.composerToggle
import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's Ingtoninator. */
class IngtoninatorPlugin : ManticordPlugin {
    @Volatile internal var enabled = false

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        enabled = false
        scope.composerToggle("🏛️", "Ingtoninator", { enabled }) { enabled = !enabled }
        scope.interceptContent(SEND) { content ->
            if (enabled) ingtoninate(content) { words -> words.indices.random() } else content
        }
    }
}

private val WORD = Regex("https?://\\S+|\\p{L}+")

internal fun ingtoninate(content: String, pick: (List<MatchResult>) -> Int): String {
    val words = WORD.findAll(content).filter {
        val word = it.value
        !word.startsWith("http") && !word.equals("i", true) && word.last().lowercaseChar() !in "aeouy"
    }.toList()
    if (words.isEmpty()) return content
    val match = words[pick(words)]
    val word = match.value
    val upper = word.uppercase()
    val ending = when {
        upper.endsWith("INGTON") -> ""
        upper.endsWith("INGTO") -> "N"
        upper.endsWith("INGT") -> "ON"
        upper.endsWith("ING") -> "TON"
        upper.endsWith("IN") -> "GTON"
        upper.endsWith("I") -> "NGTON"
        else -> "INGTON"
    }
    val suffix = if (word == upper) ending else ending.lowercase()
    val end = match.range.last + 1
    return content.substring(0, end) + suffix + content.substring(end)
}
