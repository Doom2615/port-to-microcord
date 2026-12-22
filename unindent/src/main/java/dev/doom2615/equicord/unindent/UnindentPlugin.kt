package dev.doom2615.equicord.unindent

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.EDIT
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's Unindent (Vendicated and contributors). */
class UnindentPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND, EDIT, RECEIVE, transform = ::unindentCodeBlocks)
    }
}

private val CODE_BLOCK = Regex("```[\\s\\S]*?```")
private val INDENT = Regex("^ *(?=\\S)", RegexOption.MULTILINE)

internal fun unindent(text: String): String {
    val spaced = text.replace("\t", "    ")
    val min = INDENT.findAll(spaced).minOfOrNull { it.value.length } ?: 0
    return if (min == 0) spaced else spaced.replace(Regex("^ {$min}", RegexOption.MULTILINE), "")
}

internal fun unindentCodeBlocks(content: String) = CODE_BLOCK.replace(content) { match ->
    val lines = match.value.split("\n").toMutableList()
    if (lines.size < 2) return@replace match.value
    val closing = if (lines.last() == "```") lines.removeAt(lines.lastIndex) else null
    val body = unindent(lines.drop(1).joinToString("\n"))
    lines.first() + "\n" + body + (closing?.let { "\n$it" } ?: "")
}
