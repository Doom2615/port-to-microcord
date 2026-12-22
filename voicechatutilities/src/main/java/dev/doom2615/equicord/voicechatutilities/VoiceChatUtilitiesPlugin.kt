package dev.doom2615.equicord.voicechatutilities

import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.request
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Observable

/** Port of Equicord's VoiceChatUtilities (D3SOX). */
class VoiceChatUtilitiesPlugin : Port() {
    override fun PluginScope.load() {
        fun all(id: String, title: String, needs: Long, change: (Long, Long) -> Observable<Void>) =
            menu(id, title, CHANNEL, visible = { can(it.channelId, needs) && members(it.channelId).isNotEmpty() && (id != "move" || myVoiceChannel() != null) }) { context ->
                val guildId = context.guildId ?: return@menu
                val people = members(context.channelId)
                dialogs.confirm(title, "This affects ${people.size} people.", "Continue") {
                    // Discord allows about 10 member changes in 10 seconds.
                    people.forEachIndexed { index, person -> later(index * 1_000L) { change(guildId, person).request(this) } }
                }
            }
        fun edit(body: () -> RestAPIParams.GuildMember) = { guild: Long, person: Long -> api.changeGuildMember(guild, person, body()) }
        all("disconnect", "Disconnect Everyone", Permission.MOVE_MEMBERS) { guild, person ->
            api.disconnectGuildMember(guild, person, RestAPIParams.GuildMemberDisconnect(null))
        }
        all("mute", "Mute Everyone", Permission.MUTE_MEMBERS, edit { RestAPIParams.GuildMember(mute = true) })
        all("unmute", "Unmute Everyone", Permission.MUTE_MEMBERS, edit { RestAPIParams.GuildMember(mute = false) })
        all("deafen", "Deafen Everyone", Permission.DEAFEN_MEMBERS, edit { RestAPIParams.GuildMember(deaf = true) })
        all("undeafen", "Undeafen Everyone", Permission.DEAFEN_MEMBERS, edit { RestAPIParams.GuildMember(deaf = false) })
        all("move", "Move Everyone To My Channel", Permission.MOVE_MEMBERS, edit {
            RestAPIParams.GuildMember(channelId = checkNotNull(myVoiceChannel()) { "Join a voice channel first" })
        })
    }
}

private fun members(channelId: Long?) = voiceStates().filter { it.channelId == channelId && it.userId != myId }.map { it.userId }

private fun can(channelId: Long?, permission: Long) =
    (StoreStream.getPermissions().getPermissionsByChannel()[channelId] ?: 0) and permission == permission
