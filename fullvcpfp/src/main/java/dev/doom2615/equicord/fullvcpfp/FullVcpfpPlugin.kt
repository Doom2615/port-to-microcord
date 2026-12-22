package dev.doom2615.equicord.fullvcpfp

import com.discord.views.calls.VideoCallParticipantView
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.avatarUrl
import dev.doom2615.equicord.background
import dev.doom2615.equicord.child
import dev.doom2615.equicord.eachView
import dev.doom2615.equicord.showOver
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FullVCPFP (mochienya). */
class FullVcpfpPlugin : Port() {
    override fun PluginScope.load() = beforeFrame { root ->
        root.eachView { view ->
            if (view !is VideoCallParticipantView) return@eachView
            val background = view.child("participant_bg_avatar") ?: return@eachView
            background.showOver(view.data?.voiceParticipant?.user?.let { avatarUrl(it, 512) }, false)
            // The small avatar only gives way once the big one is there.
            view.child("voice_user_avatar")?.blank(background.foreground != null)
        }
    }
}
