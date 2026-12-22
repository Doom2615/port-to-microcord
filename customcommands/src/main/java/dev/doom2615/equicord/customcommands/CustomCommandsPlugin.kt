package dev.doom2615.equicord.customcommands

import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import dev.mantikafasi.manticord.plugins.api.pluginSlashCommand
import rx.Completable

/** Port of Equicord's CustomCommands. */
private const val SLOTS = 5
private val VALID_NAME = Regex("[a-z0-9_-]{1,32}")
private val ARGUMENT = Regex("\\{\\{(.+?)\\}\\}")

class CustomCommandsPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        for (i in 1..SLOTS) {
            section("Command $i")
            text("name$i", "Name", "Lowercase, no spaces. Turn the plugin off and on after changing")
            text("message$i", "Message", "{{arg}} or {{arg=default}} become options, \\n a new line")
        }
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val used = HashSet<String>()
        for (i in 1..SLOTS) {
            val name = scope.settings.getString("name$i").trim()
            val template = scope.settings.getString("message$i")
            if (!VALID_NAME.matches(name) || template.isEmpty() || !used.add(name)) continue
            scope.ui.registerSlashCommand(pluginSlashCommand("tag$i", name, "Custom command", { context ->
                fill(template, context.arguments)
            }) {
                arguments(template).forEach { (argument, default) ->
                    string(argument, argument, required = default == null)
                }
            })
        }
    }
}

private fun parse(body: String) =
    body.substringBefore('=').trim().lowercase() to if ('=' in body) body.substringAfter('=').trim() else null

/** The option names a template asks for, with their defaults. */
internal fun arguments(template: String): Map<String, String?> = ARGUMENT.findAll(template)
    .map { parse(it.groupValues[1]) }
    .filter { VALID_NAME.matches(it.first) }
    .distinctBy { it.first }
    .toMap()

internal fun fill(template: String, values: Map<String, Any?>): String {
    val defaults = arguments(template)
    return ARGUMENT.replace(template.replace("\\n", "\n")) { match ->
        val name = parse(match.groupValues[1]).first
        if (name !in defaults) match.value else (values[name] ?: defaults[name] ?: "").toString()
    }
}
