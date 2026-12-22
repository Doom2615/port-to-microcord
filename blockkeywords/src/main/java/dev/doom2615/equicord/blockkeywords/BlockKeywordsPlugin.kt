package dev.doom2615.equicord.blockkeywords

import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.parseList
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's BlockKeywords. */
private const val WORDS = "words"

class BlockKeywordsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(WORDS, "Blocked words", "Comma separated")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        var source = ""
        var pattern: Regex? = null
        scope.decorate { views, message ->
            val words = scope.settings.getString(WORDS)
            if (words != source) {
                source = words
                pattern = keywordPattern(parseList(words))
            }
            if (pattern?.containsMatchIn(message.content) == true) views.content.text = "[blocked keyword]"
        }
    }
}

/** Matches any of [words] as a whole word, ignoring case. */
internal fun keywordPattern(words: List<String>): Regex? =
    if (words.isEmpty()) null else Regex(
        "(?<![\\p{L}\\p{N}])(?:${words.joinToString("|") { Regex.escape(it) }})(?![\\p{L}\\p{N}])",
        RegexOption.IGNORE_CASE,
    )
