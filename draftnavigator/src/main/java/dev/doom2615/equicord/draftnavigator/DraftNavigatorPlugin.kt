package dev.doom2615.equicord.draftnavigator

import com.discord.utilities.cache.SharedPreferencesProvider
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

private const val PREFIX = "CHAT_DRAFT_"

/** Port of Equicord's DraftNavigator. */
class DraftNavigatorPlugin : Port() {
    override fun PluginScope.load() = action("drafts", "Show your unsent messages") {
        val drafts = SharedPreferencesProvider.getPrefsSessionDurable().all.mapNotNull { (key, value) ->
            val id = key.removePrefix(PREFIX).toLongOrNull()?.takeIf { key.startsWith(PREFIX) } ?: return@mapNotNull null
            (value as? String)?.takeIf(String::isNotBlank)?.let { id to it }
        }
        listPage("Drafts", "", drafts.map { (id, text) -> Entry("${channelName(id)}  ·  ${guildName(channel(id)?.guildId)}\n${text.take(200)}") { it.closePage(); open(id) } })
    }
}
