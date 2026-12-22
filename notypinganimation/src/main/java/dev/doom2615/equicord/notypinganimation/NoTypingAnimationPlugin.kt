package dev.doom2615.equicord.notypinganimation

import android.view.View
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.call
import dev.doom2615.equicord.child
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's NoTypingAnimation (AutumnVN). */
class NoTypingAnimationPlugin : Port() {
    override fun PluginScope.load() = beforeFrame { root ->
        IDS.forEach { id -> root.child(id)?.takeIf { it.visibility == View.VISIBLE }?.let { call<Any?>(it, "stop") } }
    }
}

private val IDS = listOf(
    "chat_overlay_typing_dots", "channels_item_channel_typing", "channels_list_item_private_typing",
)
