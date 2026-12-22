package dev.doom2615.equicord.accountpanelserverprofile

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.openUser
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.GUILD
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's AccountPanelServerProfile (Nuckyz, relitrix). */
class AccountPanelServerProfilePlugin : Port() {
    override fun PluginScope.load() = menu("me", "View My Server Profile", GUILD, visible = { it.guildId != null }) { openUser(myId, it.guildId) }
}
