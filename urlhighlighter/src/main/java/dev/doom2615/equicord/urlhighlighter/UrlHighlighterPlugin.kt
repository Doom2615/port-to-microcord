package dev.doom2615.equicord.urlhighlighter

import android.text.style.BackgroundColorSpan
import dev.doom2615.equicord.addSpan
import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.parseList
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's UrlHighlighter. */
private const val PATTERNS = "patterns"
private const val HIGHLIGHT = 0x66FAA61A

class UrlHighlighterPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(PATTERNS, "URL patterns", "Comma separated, * matches anything, e.g. *github.com*")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        var source = ""
        var patterns = emptyList<Regex>()
        scope.decorate { views, _ ->
            val text = scope.settings.getString(PATTERNS)
            if (text != source) {
                source = text
                patterns = parseList(text).map(::glob)
            }
            if (patterns.isEmpty()) return@decorate
            matchingLinks(views.content.text, patterns).forEach {
                views.content.addSpan(it, BackgroundColorSpan(HIGHLIGHT))
            }
        }
    }
}

private val LINK = Regex("https?://[^\\s<>]+")

internal fun glob(pattern: String) =
    Regex(pattern.split("*").joinToString(".*") { Regex.escape(it) }, RegexOption.IGNORE_CASE)

internal fun matchingLinks(text: CharSequence, patterns: List<Regex>): List<IntRange> =
    LINK.findAll(text).filter { link -> patterns.any { it.matches(link.value) } }.map { it.range }.toList()
