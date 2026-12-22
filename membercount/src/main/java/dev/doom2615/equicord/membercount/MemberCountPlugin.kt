package dev.doom2615.equicord.membercount

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's MemberCount (Ven, Commandtechno). */
class MemberCountPlugin : Port() {
    override fun PluginScope.load() {
        fun text(guildId: Long?): String? {
            val guild = StoreStream.getGuilds().getGuild(guildId ?: return null) ?: return null
            val total = guild.memberCount?.takeIf { it > 0 } ?: return null
            val voice = voiceStates().count { it.guildId == guildId }
            val online = guild.approximatePresenceCount?.takeIf { it > 0 }?.let { "🟢$it " }.orEmpty()
            return "$online👥$total" + if (voice > 0) " 🔊$voice" else ""
        }
        headerButton("count", "Members", { text(it.guildId).orEmpty() }, { text(it.guildId) != null }) { toast(text(it.guildId).orEmpty()) }
    }
}
