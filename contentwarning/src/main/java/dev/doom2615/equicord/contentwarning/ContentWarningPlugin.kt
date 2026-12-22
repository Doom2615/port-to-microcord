package dev.doom2615.equicord.contentwarning

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.cover
import dev.doom2615.equicord.entryMessage
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val WORDS = "words"

/** Port of Equicord's ContentWarning (camila314). */
class ContentWarningPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(WORDS, "Words", "Comma separated")
    }

    override fun PluginScope.load() {
        val shown = HashSet<Long>()
        fun covered(item: Any): Boolean {
            val message = entryMessage(item) ?: return false
            return message.id !in shown && parseList(settings.getString(WORDS)).any { message.content.orEmpty().contains(it, ignoreCase = true) }
        }
        rows("chat_list_recycler", onTap = { _, item ->
            covered(item).also { if (it) shown.add(entryMessage(item)!!.id) }
        }) { row, item -> row.cover(covered(item)) }
    }
}
