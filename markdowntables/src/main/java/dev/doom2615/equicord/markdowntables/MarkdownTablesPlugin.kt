package dev.doom2615.equicord.markdowntables

import android.text.style.RelativeSizeSpan
import android.text.style.TypefaceSpan
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.addSpan
import dev.doom2615.equicord.decorate
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's MarkdownTables. */
class MarkdownTablesPlugin : Port() {
    override fun PluginScope.load() = decorate { views, message ->
        val view = views.content ?: return@decorate
        if ('|' !in message.content) return@decorate
        val table = table(view.text.toString()) ?: return@decorate
        view.text = table.first
        view.addSpan(table.second, TypefaceSpan("monospace"))
        view.addSpan(table.second, RelativeSizeSpan(0.8f))
    }
}

private fun cells(line: String) = line.trim().trim('|').split("|").map(String::trim)

/** The text with its first table drawn in columns, and where that table is. */
internal fun table(text: String): Pair<String, IntRange>? {
    val lines = text.split("\n")
    val divider = lines.indexOfFirst { it.contains('|') && it.matches(Regex("[\\s|:-]*-[\\s|:-]*")) }
    if (divider < 1 || !lines[divider - 1].contains('|')) return null
    var end = divider + 1
    while (end < lines.size && lines[end].contains('|')) end++
    val rows = (listOf(lines[divider - 1]) + lines.subList(divider + 1, end)).map(::cells)
    val widths = (0 until rows.maxOf { it.size }).map { column -> rows.maxOf { it.getOrElse(column) { "" }.length } }
    val drawn = rows.map { row -> widths.mapIndexed { column, width -> row.getOrElse(column) { "" }.padEnd(width) }.joinToString(" │ ").trimEnd() }
    val table = (listOf(drawn[0], widths.joinToString("─┼─") { "─".repeat(it) }) + drawn.drop(1)).joinToString("\n")
    val before = lines.subList(0, divider - 1).joinToString("") { "$it\n" }
    val after = lines.subList(end, lines.size).joinToString("") { "\n$it" }
    return before + table + after to (before.length until before.length + table.length)
}
