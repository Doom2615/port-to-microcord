package dev.doom2615.equicord.newguildsettings

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val MUTE = "mute"
private const val LEVEL = "level"
private const val EVERYONE = "everyone"
private const val ROLES = "roles"
private const val EVENTS = "events"

/** Port of Vencord's NewGuildSettings (Glitch, Nuckyz, carince, Mopi, GabiRP). */
class NewGuildSettingsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        toggle(MUTE, "Mute the server", default = true)
        choice(LEVEL, "Notify me about", "3", listOf("0" to "All messages", "1" to "Only @mentions", "2" to "Nothing", "3" to "Server default"))
        toggle(EVERYONE, "Suppress @everyone and @here", default = true)
        toggle(ROLES, "Suppress role mentions", default = true)
        toggle(EVENTS, "Mute new events", default = true)
    }

    override fun PluginScope.load() {
        var known: Set<Long>? = null
        StoreStream.getGuilds().observeGuildIds().each { ids ->
            val before = known
            // An empty list means the account is still loading or was logged out.
            if (ids.isEmpty()) { known = null; return@each }
            known = ids
            if (before == null) return@each
            (ids - before).filter { joinedNow(StoreStream.getGuilds().getGuildsJoinedAt()[it]) }.forEach { id ->
                val guild = StoreStream.getGuilds().getGuild(id) ?: return@forEach
                val store = StoreStream.getUserGuildSettings()
                store.setGuildToggles(
                    applicationContext, guild,
                    suppressEveryone = settings.getBoolean(EVERYONE, true), suppressRoles = settings.getBoolean(ROLES, true),
                    muted = settings.getBoolean(MUTE, true), muteScheduledEvents = settings.getBoolean(EVENTS, true),
                )
                val level = settings.getString(LEVEL, "3").toInt()
                if (level < 3) store.setGuildFrequency(applicationContext, guild, level)
            }
        }
    }
}

/** A server that was only unavailable for a while was joined long ago. */
internal fun joinedNow(joinedAt: Long?, now: Long = System.currentTimeMillis()) = joinedAt != null && now - joinedAt < 5 * 60_000
