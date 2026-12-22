package dev.doom2615.equicord.polishwording

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

private const val APOSTROPHES = "apostrophes"
private const val EXPAND = "expand"
private const val CAPITALIZE = "capitalize"
private const val PUNCTUATE = "punctuate"
private const val BLOCKED = "blocked"

/** Port of Equicord's PolishWording (Samwich, WKoA). */
class PolishWordingPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        toggle(APOSTROPHES, "Add missing apostrophes", "Also turns words like \"ill\" into \"i'll\"", true)
        toggle(EXPAND, "Expand contractions")
        toggle(CAPITALIZE, "Capitalize sentences")
        toggle(PUNCTUATE, "End lines with a period")
        text(BLOCKED, "Not capitalized", "Comma separated words")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND) { content ->
            val settings = scope.settings
            polish(
                content,
                apostrophes = settings.getBoolean(APOSTROPHES, true),
                expand = settings.getBoolean(EXPAND),
                capitalize = settings.getBoolean(CAPITALIZE),
                punctuate = settings.getBoolean(PUNCTUATE),
                blocked = settings.getString(BLOCKED),
            )
        }
    }
}

private val CONTRACTIONS = mapOf(
    "wasn't" to "was not", "can't" to "cannot", "don't" to "do not", "won't" to "will not", "isn't" to "is not",
    "aren't" to "are not", "haven't" to "have not", "hasn't" to "has not", "hadn't" to "had not",
    "doesn't" to "does not", "didn't" to "did not", "shouldn't" to "should not", "wouldn't" to "would not",
    "couldn't" to "could not", "that's" to "that is", "what's" to "what is", "there's" to "there is",
    "how's" to "how is", "where's" to "where is", "when's" to "when is", "who's" to "who is", "why's" to "why is",
    "you'll" to "you will", "i'll" to "I will", "they'll" to "they will", "it'll" to "it will", "i'm" to "I am",
    "you're" to "you are", "they're" to "they are", "he's" to "he is", "she's" to "she is", "i've" to "I have",
    "you've" to "you have", "we've" to "we have", "they've" to "they have", "you'd" to "you would",
    "he'd" to "he would", "she'd" to "she would", "it'd" to "it would", "we'd" to "we would",
    "they'd" to "they would", "y'all" to "you all", "here's" to "here is",
)
private val MISSING = CONTRACTIONS.keys.associateBy { it.replace("'", "") }

private fun words(keys: Set<String>) = Regex("\\b(${keys.joinToString("|")})\\b", RegexOption.IGNORE_CASE)
private val MISSING_WORDS = words(MISSING.keys)
private val CONTRACTION_WORDS = words(CONTRACTIONS.keys)

private val CODE = Regex("```[\\s\\S]*?```|`[\\s\\S]*?`")
private val PLACEHOLDER = Regex("__CODE_BLOCK_(\\d+)__")
private val SENTENCE_BREAK =
    Regex("(?<!\\w\\.\\w.)(?<!\\b[A-Z][a-z]\\.)(?<![A-Z]\\.)(?<!\\.)(?<=[.?!])\\s+|\\n+")
private val FIRST_WORD = Regex("^\\s*([\\w'-]+)")
private val LONE_I = Regex("\\bi\\b(?!\\s+is\\b)(?=['\\s]|$)")
private val ENDS_WITH_LINK = Regex("(https?://|www\\.)\\S+$")

/** [replacement] with the letter case of [original], the last letter's case carrying on. */
private fun matchCase(replacement: String, original: String): String {
    val cases = original.filter(Char::isLetter).map(Char::isUpperCase)
    var index = 0
    return replacement.map { char ->
        if (!char.isLetter()) return@map char
        val upper = cases[minOf(index++, cases.lastIndex)]
        if (upper) char.uppercaseChar() else char.lowercaseChar()
    }.joinToString("")
}

private fun capitalizeSentences(text: String, blocked: String): String {
    val skip = blocked.split(",").map { it.trim().lowercase() }.filter(String::isNotEmpty).toSet()
    fun sentence(part: String): String {
        val first = FIRST_WORD.find(part)?.groupValues?.get(1)?.lowercase()
        if (part.startsWith("http") || first in skip) return part
        val start = part.indexOfFirst { !it.isWhitespace() }
        return if (start < 0) part else part.substring(0, start) + part[start].uppercaseChar() + part.substring(start + 1)
    }
    val result = StringBuilder()
    var from = 0
    for (delimiter in SENTENCE_BREAK.findAll(text)) {
        result.append(sentence(text.substring(from, delimiter.range.first))).append(delimiter.value)
        from = delimiter.range.last + 1
    }
    result.append(sentence(text.substring(from)))
    return LONE_I.replace(result, "I")
}

private fun addPeriods(text: String) = text.split("\n").joinToString("\n") { line ->
    val stripped = line.trimEnd()
    val last = stripped.lastOrNull()
    if (last != null && (last in 'a'..'z' || last in 'A'..'Z' || last in '0'..'9') &&
        !ENDS_WITH_LINK.containsMatchIn(stripped)
    ) "$stripped." else stripped
}

internal fun polish(
    content: String,
    apostrophes: Boolean,
    expand: Boolean,
    capitalize: Boolean,
    punctuate: Boolean,
    blocked: String,
): String {
    val code = mutableListOf<String>()
    var text = CODE.replace(content) { "__CODE_BLOCK_${code.size}__".also { _ -> code += it.value } }
    if (apostrophes || expand) {
        text = MISSING_WORDS.replace(text) { matchCase(MISSING.getValue(it.value.lowercase()), it.value) }
    }
    if (capitalize) text = capitalizeSentences(text, blocked)
    if (punctuate) text = addPeriods(text)
    if (expand) {
        text = CONTRACTION_WORDS.replace(text) { matchCase(CONTRACTIONS.getValue(it.value.lowercase()), it.value) }
    }
    return PLACEHOLDER.replace(text) { code.getOrNull(it.groupValues[1].toInt()) ?: it.value }
}
