package dev.doom2615.equicord.commandpalette

import com.discord.api.channel.Channel
import com.discord.api.permission.Permission
import com.discord.api.presence.ClientStatus
import com.discord.stores.StoreChannels
import com.discord.stores.StoreStream
import com.discord.stores.UserSettings
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.STATUSES
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.friendIds
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.joinVoice
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.openUser
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CommandPalette (Ethan and others). */
class CommandPalettePlugin : Port() {
    override fun PluginScope.load() = headerButton("palette", "Command palette", { "⌘" }) {
        val actions = listOf(
            Entry("Action: leave voice") { it.closePage(); joinVoice(0) },
            Entry("Action: mark everything as read") {
                it.closePage()
                StoreStream.getMessageAck().bulkAck(StoreStream.getGuilds().getGuilds().keys + StoreChannels.PRIVATE_CHANNELS_ID) { id -> channel(id)?.type in setOf(15, 16) }
            },
            Entry("Action: scroll to newest message") { it.closePage(); StoreStream.getMessagesLoader().requestNewestMessages() },
        ) + STATUSES.map { (value, name) ->
            Entry("Action: status $name") { it.closePage(); UserSettings.status.set(ClientStatus.valueOf(value)) }
        }
        val visible = StoreStream.getPermissions().getPermissionsByChannel()
        val channels = StoreStream.getChannels().getAllChannels().values
            .filter { it.type != Channel.CATEGORY && (isDm(it.id) || (visible[it.id] ?: 0) and Permission.VIEW_CHANNEL != 0L) }
            .map { channel -> Entry("${if (isDm(channel.id)) "@" else "#"}${channelName(channel.id)}  ·  ${guildName(channel.guildId)}") { it.closePage(); open(channel.id) } }
        val servers = StoreStream.getGuilds().getGuilds().values.map { guild -> Entry("Server: ${guild.name}") { it.closePage(); StoreStream.selectGuild(guild.id) } }
        val people = friendIds().map { id -> Entry("Friend: ${userName(id)}") { openUser(id) } }
        listPage("Command palette", "Type to search", actions + servers + channels + people)
    }
}
