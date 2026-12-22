package dev.doom2615.equicord.channeltabs

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ChannelTabs (TheSun, TheKodeToad, keifufu, Nickyux). */
class ChannelTabsPlugin : Port() {
    override fun PluginScope.load() {
        val tabs = saved("tabs")
        headerButton("tabs", "Channel tabs", { "🗂" }) { here ->
            val key = here.channelId.toString()
            val pinned = tabs.text(key) != null
            listPage("Tabs", "", listOf(Entry(if (pinned) "− Close this channel's tab" else "+ Keep this channel as a tab") {
                tabs.edit { if (pinned) remove(key) else put(key, true) }
                it.closePage()
            }) + tabs.keys().mapNotNull(String::toLongOrNull).map { id ->
                Entry("${if (isDm(id)) "@" else "#"}${channelName(id)}\n${guildName(channel(id)?.guildId)}") { it.closePage(); open(id) }
            })
        }
    }
}
