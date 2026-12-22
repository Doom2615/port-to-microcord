package dev.doom2615.equicord.textreplace

import com.discord.stores.StoreStream
import dev.doom2615.equicord.mapContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

private const val APPLY_TO = "apply_to"
private const val RULES = 5

/** Port of Equicord's TextReplace (Vendicated and contributors). */
class TextReplacePlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        choice(
            APPLY_TO, "Apply to", default = "mine",
            options = listOf("mine" to "My messages", "others" to "Others' messages", "all" to "All messages"),
        )
        for (i in 1..RULES) {
            section("Rule $i")
            text("find$i", "Find", "Plain text, or /regex/flags")
            text("replace$i", "Replace with", "\\n is a new line")
        }
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun replace(text: String) = applyRules(
            text, (1..RULES).map { scope.settings.getString("find$it") to scope.settings.getString("replace$it") },
        )
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("send", SEND, transform = {
            if (scope.settings.getString(APPLY_TO, "mine") == "others") it else it.mapContent(::replace)
        }))
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("receive", RECEIVE, transform = {
            if (scope.settings.getString(APPLY_TO, "mine") == "mine" ||
                it.author?.id == StoreStream.getUsers().getMe().id
            ) it else it.mapContent(::replace)
        }))
    }
}

private val REGEX_SYNTAX = Regex("^/(.+)/([a-z]*)$", RegexOption.DOT_MATCHES_ALL)

internal fun applyRules(content: String, rules: List<Pair<String, String>>): String {
    var text = content
    for ((find, replace) in rules) {
        if (find.isEmpty() || text.isEmpty()) continue
        val replacement = replace.replace("\\n", "\n")
        val regex = REGEX_SYNTAX.matchEntire(find)
        text = if (regex == null) {
            // Padded so a rule like " u " also matches at either end.
            " $text ".replace(find, replacement).removePrefix(" ").removeSuffix(" ")
        } else {
            val (pattern, flags) = regex.destructured
            // An invalid pattern or group reference leaves the text as it was.
            runCatching {
                val compiled = Regex(pattern, if ('i' in flags) setOf(RegexOption.IGNORE_CASE) else emptySet())
                // Rules use JavaScript syntax, where $$ is a literal dollar sign.
                val java = replacement.replace("\$\$", "\\\$")
                if ('g' in flags) compiled.replace(text, java) else compiled.replaceFirst(text, java)
            }.getOrDefault(text)
        }
    }
    return if (text == content) content else text.trim()
}
