package dev.doom2615.equicord.betterrolecontext

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's BetterRoleContext (Ven, goodbee). */
class BetterRoleContextPlugin : Port() {
    override fun PluginScope.load() = action("role", "Show details of a role", {
        string("name", "Role name", required = true)
    }) { context ->
        val guildId = context.channel.guildId ?: 0
        val role = StoreStream.getGuilds().getRoles()[guildId].orEmpty().values.firstOrNull { it.name.equals(context.text("name"), ignoreCase = true) }
        if (role == null) dialogs.alert("Role", "There is no role called ${context.text("name")} here.")
        else showText(role.name, listOfNotNull(
            "Color: #%06X".format((role.color ?: 0) and 0xFFFFFF),
            "ID: ${role.id}",
            "Mention: <@&${role.id}>",
            role.icon?.let { "Icon: https://cdn.discordapp.com/role-icons/${role.id}/$it.png?size=512" },
        ).joinToString("\n"))
    }
}
