package dev.doom2615.equicord.showhiddenchannels

import com.discord.api.channel.Channel
import com.discord.api.permission.Permission
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.snowflakeTime
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.GUILD
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Vencord's ShowHiddenChannels (BigDuck, AverageReactEnjoyer, D3SOX, Ven, Nuckyz, Nickyux, dzshn). */
class ShowHiddenChannelsPlugin : Port() {
    override fun PluginScope.load() = menu("list", "Show Hidden Channels", GUILD, visible = { it.guildId != null }) { context ->
        val guildId = context.guildId ?: return@menu
        val roles = StoreStream.getGuilds().getRoles()[guildId].orEmpty()
        val hidden = StoreStream.getChannels().getChannelsForGuild(guildId).values
            .filter { it.type != Channel.CATEGORY && permissions(it.id) and Permission.VIEW_CHANNEL == 0L }.sortedBy { it.name }
        listPage("Hidden channels", guildName(guildId), hidden.map { channel ->
            Entry("#${channel.name}") {
                val allowed = channel.permissionOverwrites.orEmpty().filter { it.allow and Permission.VIEW_CHANNEL != 0L }
                    .map { roles[it.id]?.name ?: userName(it.id) }
                val last = channel.lastMessageId?.takeIf { it > 0 }?.let { DateFormat.getDateTimeInstance().format(Date(snowflakeTime(it))) }
                showText("#${channel.name}", listOfNotNull(
                    channel.topic?.takeIf(String::isNotBlank)?.let { "Topic: $it" },
                    "Created: ${DateFormat.getDateTimeInstance().format(Date(snowflakeTime(channel.id)))}",
                    last?.let { "Last message: $it" },
                    "Can see it: ${allowed.joinToString().ifEmpty { "administrators only" }}",
                    "ID: ${channel.id}",
                ).joinToString("\n"))
            }
        })
    }
}
