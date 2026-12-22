package dev.doom2615.equicord.usermessagespronouns

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.profile
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's UserMessagesPronouns (Tyman, TheKodeToad, Ven, Elvyra). */
class UserMessagesPronounsPlugin : Port() {
    override fun PluginScope.load() {
        val wanted = LinkedHashSet<Long>()
        val asked = HashSet<Long>()
        messageText("pronouns", "Pronouns") { message ->
            val id = message.authorId ?: return@messageText null
            if (message.isAuthorBot) return@messageText null
            val profile = profile(id)
            if (profile == null && id !in asked) synchronized(wanted) { wanted.add(id) }
            profile?.userProfile?.pronouns?.ifBlank { null }
        }
        // Slow on purpose: Discord limits how fast profiles may be loaded.
        every(2_000) {
            val id = synchronized(wanted) { wanted.lastOrNull()?.also { wanted.remove(it) } } ?: return@every
            if (asked.add(id)) StoreStream.getUserProfiles().fetchProfileIfMissing(id)
            later(1_500) { if (!profile(id)?.userProfile?.pronouns.isNullOrBlank()) ui.refreshMessages() }
        }
    }
}
