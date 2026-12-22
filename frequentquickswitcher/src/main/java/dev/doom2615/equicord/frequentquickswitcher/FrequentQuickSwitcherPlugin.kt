package dev.doom2615.equicord.frequentquickswitcher

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FrequentQuickSwitcher (Samwich). */
class FrequentQuickSwitcherPlugin : Port() {
    override fun PluginScope.load() {
        val visits = saved("visits")
        StoreStream.getChannelsSelected().observeId().distinctUntilChanged().each { id ->
            if (id > 0) visits.edit { put(id.toString(), optInt(id.toString()) + 1) }
        }
        headerButton("frequent", "Frequent channels", { "⭐" }) {
            val top = visits.keys().filter { channel(it.toLongOrNull()) != null }.sortedByDescending { visits.text(it)?.toIntOrNull() ?: 0 }.take(25)
            listPage("Frequent channels", "", top.map { key ->
                Entry("${channelName(key.toLong())}  ·  ${guildName(channel(key.toLong())?.guildId)}") { it.closePage(); open(key.toLong()) }
            })
        }
    }
}
