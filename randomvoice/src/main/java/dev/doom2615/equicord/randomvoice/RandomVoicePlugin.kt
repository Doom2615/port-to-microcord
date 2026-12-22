package dev.doom2615.equicord.randomvoice

import com.discord.api.permission.Permission
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.joinVoice
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's RandomVoice (xijexo). */
class RandomVoicePlugin : Port() {
    override fun PluginScope.load() = headerButton("random", "Join a random voice channel", { "🎲" }, { !it.isPrivate }) {
        val people = voiceStates().groupBy { it.channelId }
        val target = people.keys.filterNotNull().filter { id ->
            val channel = channel(id)
            val limit = channel?.userLimit ?: 0
            val permissions = StoreStream.getPermissions().getPermissionsByChannel()[id] ?: 0
            channel != null && !isDm(id) && id != myVoiceChannel() && (limit == 0 || people.getValue(id).size < limit) &&
                permissions and Permission.CONNECT != 0L && permissions and Permission.VIEW_CHANNEL != 0L
        }.randomOrNull()
        if (target == null) toast("No voice channel to join") else {
            joinVoice(target)
            toast("Joined ${channelName(target)} in ${guildName(channel(target)?.guildId)}")
        }
    }
}
