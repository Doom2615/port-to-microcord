package dev.doom2615.equicord.blurnsfw

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.cover
import dev.doom2615.equicord.mediaMessage
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's BlurNSFW (Ven). */
class BlurNsfwPlugin : Port() {
    override fun PluginScope.load() {
        val shown = HashSet<Long>()
        fun covered(item: Any) = mediaMessage(item)?.let { it.id !in shown && channel(it.channelId)?.nsfw == true } == true
        rows("chat_list_recycler", onTap = { _, item ->
            covered(item).also { if (it) shown.add(mediaMessage(item)!!.id) }
        }) { row, item -> row.cover(covered(item)) }
    }
}
