package dev.doom2615.equicord.bettermutualservers

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.profileText
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Equicord's BetterMutualServers. */
class BetterMutualServersPlugin : Port() {
    override fun PluginScope.load() = profileText("mutual", "Mutual servers") { context ->
        if (context.isCurrentUser) return@profileText null
        val guilds = StoreStream.getGuilds()
        guilds.getMembers().mapNotNull { (guildId, members) ->
            val member = members[context.userId] ?: return@mapNotNull null
            val roles = member.getRoles().mapNotNull { guilds.getRoles()[guildId]?.get(it)?.name }
            val joined = member.joinedAt?.let { ", joined ${DateFormat.getDateInstance().format(Date(it.dateTimeMillis))}" }.orEmpty()
            "• ${guildName(guildId)}$joined" + if (roles.isEmpty()) "" else "\n   ${roles.take(5).joinToString()}"
        }.take(15).joinToString("\n").ifEmpty { null }
    }
}
