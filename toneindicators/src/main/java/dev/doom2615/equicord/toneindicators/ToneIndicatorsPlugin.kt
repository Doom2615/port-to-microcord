package dev.doom2615.equicord.toneindicators

import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.parsePairs
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessagePlacement
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's ToneIndicators. */
private const val CUSTOM = "custom"

class ToneIndicatorsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(CUSTOM, "Your indicators", "jk=Joking; srs=Serious")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("tone", "Tone Indicators", PluginMessagePlacement.CONTENT) {
            explain(it.content, parsePairs(scope.settings.getString(CUSTOM)))
        }
    }
}

private val TONES = mapOf(
    "j" to "Joking", "hj" to "Half joking", "s" to "Sarcastic", "sarc" to "Sarcastic", "gen" to "Genuine",
    "g" to "Genuine", "genq" to "Genuine question", "gq" to "Genuine question", "srs" to "Serious",
    "nsrs" to "Not serious", "pos" to "Positive", "pc" to "Positive", "neu" to "Neutral", "neg" to "Negative",
    "nc" to "Negative", "p" to "Platonic", "r" to "Romantic", "a" to "Alterous", "c" to "Copypasta",
    "l" to "Lyrics", "ly" to "Lyrics", "lh" to "Light hearted", "nm" to "Not mad", "lu" to "A little upset",
    "nbh" to "Not directed at anybody here", "nay" to "Not directed at you", "ay" to "Directed at you",
    "nsb" to "Not subtweeting", "x" to "Sexual intent", "sx" to "Sexual intent", "nx" to "Non-sexual intent",
    "nsx" to "Non-sexual intent", "rh" to "Rhetorical question", "rt" to "Rhetorical question",
    "t" to "Teasing", "ij" to "Inside joke", "m" to "Metaphorically", "li" to "Literally", "hyp" to "Hyperbole",
    "ex" to "Exaggeration", "f" to "Fake", "q" to "Quote", "th" to "Threat", "cb" to "Clickbait",
    "ref" to "Reference", "nf" to "Not forced", "nbr" to "Not being rude", "ot" to "Off topic",
    "nj" to "Not joking", "naj" to "Not a joke",
)

/** An indicator stands on its own, so paths and URLs do not count. */
private val INDICATOR = Regex("(?<=^|\\s)/([a-zA-Z]{1,5})(?=$|[\\s.,!?])")

internal fun explain(content: String, custom: Map<String, String>): String? =
    INDICATOR.findAll(content).mapNotNull { match ->
        val key = match.groupValues[1].lowercase()
        (custom[key] ?: TONES[key])?.let { "/$key = $it" }
    }.distinct().joinToString(" · ").ifEmpty { null }
