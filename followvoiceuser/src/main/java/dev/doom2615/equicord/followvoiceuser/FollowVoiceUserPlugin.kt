package dev.doom2615.equicord.followvoiceuser

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.joinVoice
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.observeVoice
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.doom2615.equicord.voiceStates
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val LEAVE = "leave"

/** Port of Equicord's FollowVoiceUser (TheArmagan). */
class FollowVoiceUserPlugin : Port() {
    override val settingsSchema = pluginSettings {
        toggle(LEAVE, "Leave when they leave", default = true)
    }

    override fun PluginScope.load() {
        var followed: Long? = null
        var last: Long? = null
        fun follow(channelId: Long?) {
            if (channelId == last) return
            last = channelId
            if (channelId != null) joinVoice(channelId)
            else if (settings.getBoolean(LEAVE, true)) joinVoice(0)
        }
        menu("follow", "Follow / Unfollow In Voice", USER, visible = { it.userId != null && it.userId != myId }) { context ->
            followed = context.userId.takeIf { it != followed }
            last = null
            toast(followed?.let { "Following ${userName(it)}" } ?: "Stopped following")
            followed?.let { id -> voiceStates().firstOrNull { it.userId == id }?.channelId?.let(::follow) }
        }
        observeVoice().each { states -> followed?.let { follow(states[it]?.channelId) } }
    }
}
