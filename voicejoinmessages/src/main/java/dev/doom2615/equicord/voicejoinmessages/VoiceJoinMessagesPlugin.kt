package dev.doom2615.equicord.voicejoinmessages

import com.discord.api.voice.state.VoiceState
import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.observeVoice
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's VoiceJoinMessages (Sqaaakoi, maintained by thororen). */
class VoiceJoinMessagesPlugin : Port() {
    override fun PluginScope.load() {
        var before: Map<Long, VoiceState>? = null
        observeVoice().each { now ->
            before?.let { old ->
                val friends = StoreStream.getUserRelationships().getRelationships().filterValues { it == ModelUserRelationship.TYPE_FRIEND }.keys
                friends.filter { now[it]?.channelId != null && old[it]?.channelId != now[it]?.channelId }.forEach {
                    val channelId = now[it]?.channelId
                    toast("${userName(it)} joined ${channelName(channelId)} in ${guildName(channel(channelId)?.guildId)}")
                }
            }
            before = now
        }
    }
}
