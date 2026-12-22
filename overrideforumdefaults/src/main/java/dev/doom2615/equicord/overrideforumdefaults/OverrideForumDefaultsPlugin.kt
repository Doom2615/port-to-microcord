package dev.doom2615.equicord.overrideforumdefaults

import com.discord.stores.StoreStream
import com.discord.utilities.cache.SharedPreferencesProvider
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val LAYOUT = "layout"
private const val ORDER = "order"

/** Port of Vencord's OverrideForumDefaults (Inbestigator). */
class OverrideForumDefaultsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(LAYOUT, "Layout", "1", listOf("1" to "List", "2" to "Gallery"))
        choice(ORDER, "Order", "0", listOf("0" to "Latest activity", "1" to "Newest posts"))
    }

    override fun PluginScope.load() {
        val host = SharedPreferencesProvider.get()
        val ours = saved("ours")
        // What the host stores when someone picks a layout or order for one forum.
        fun set(key: String, value: Int) {
            if (host.contains(key)) return
            host.edit().putInt(key, value).apply()
            ours.edit { put(key, value) }
        }
        fun clear() {
            ours.keys().forEach { key -> if (host.getInt(key, -1).toString() == ours.text(key)) host.edit().remove(key).apply() }
            ours.edit { keys().asSequence().toList().forEach(::remove) }
        }
        clear()
        StoreStream.getChannelsSelected().observeId().distinctUntilChanged().each { id ->
            val guildId = channel(id)?.guildId?.takeIf { it > 0 } ?: return@each
            StoreStream.getChannels().getChannelsForGuild(guildId).values.filter { it.type in setOf(15, 16) }.forEach { forum ->
                set("forum_layout_${forum.id}", settings.getString(LAYOUT, "1").toInt())
                set("forum_sort_order_${forum.id}", settings.getString(ORDER, "0").toInt())
            }
        }
        onStop { clear() }
    }
}
