package dev.doom2615.equicord.serversearch

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ServerSearch (camila314). */
class ServerSearchPlugin : Port() {
    override fun PluginScope.load() = headerButton("search", "Search servers", { "🔎" }) {
        listPage("Servers", "", StoreStream.getGuilds().getGuilds().values.sortedBy { it.name.lowercase() }.map { guild ->
            Entry(guild.name) { it.closePage(); StoreStream.selectGuild(guild.id) }
        })
    }
}
