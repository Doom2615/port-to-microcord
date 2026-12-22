package dev.doom2615.equicord.pauseinvitesforever

import com.discord.api.guild.GuildFeature
import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.filled
import dev.doom2615.equicord.guildPermissions
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.GUILD
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's PauseInvitesForever (Dolfies, amia). */
class PauseInvitesForeverPlugin : Port() {
    override fun PluginScope.load() = menu("pause", "Pause / Resume Invites", GUILD, visible = {
        guildPermissions(it.guildId) and Permission.MANAGE_GUILD != 0L
    }) { context ->
        val guild = StoreStream.getGuilds().getGuild(context.guildId ?: return@menu) ?: return@menu
        val features = guild.features.orEmpty().toSet()
        val pause = GuildFeature.INVITES_DISABLED !in features
        val change = if (pause) features + GuildFeature.INVITES_DISABLED else features - GuildFeature.INVITES_DISABLED
        dialogs.confirm(guild.name, if (pause) "Nobody can join until you resume invites." else "Invites work again.", if (pause) "Pause" else "Resume") {
            api.updateGuild(guild.id, RestAPIParams.UpdateGuild::class.java.filled("features", change.toList())).request(this) { toast("Done") }
        }
    }
}
