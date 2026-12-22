package dev.doom2615.equicord.foldernotificationsettings

import com.discord.models.guild.Guild
import com.discord.stores.StoreStream
import com.discord.stores.UserSettings
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.FOLDER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FolderNotificationSettings (rz30). */
class FolderNotificationSettingsPlugin : Port() {
    override fun PluginScope.load() {
        fun each(id: String, title: String, change: (Guild) -> Unit) = menu(id, title, FOLDER, visible = { it.targetId != null }) { context ->
            val folder = UserSettings.guildFolders.get().firstOrNull { it.id == context.targetId } ?: return@menu
            folder.guildIds.mapNotNull { StoreStream.getGuilds().getGuild(it) }.forEachIndexed { index, guild -> later(index * 500L) { change(guild) } }
            toast("Changing ${folder.guildIds.size} servers")
        }
        val store = StoreStream.getUserGuildSettings()
        each("mute", "Mute All Servers") { store.setGuildMuted(applicationContext, it.id, true, null) }
        each("unmute", "Unmute All Servers") { store.setGuildMuted(applicationContext, it.id, false, null) }
        each("mentions", "Only @mentions For All") { store.setGuildFrequency(applicationContext, it, 1) }
        each("everything", "All Messages For All") { store.setGuildFrequency(applicationContext, it, 0) }
        each("nothing", "No Notifications For All") { store.setGuildFrequency(applicationContext, it, 2) }
    }
}
