package dev.doom2615.equicord.betterbanreasons

import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.guildPermissions
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.request
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MEMBER
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.net.URLEncoder

private const val REASONS = "reasons"

/** Port of Equicord's BetterBanReasons (Inbestigator). */
class BetterBanReasonsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(REASONS, "Reasons", "Separated by ;", default = "Spam; Harassment; Scam account; Breaking the rules")
    }

    override fun PluginScope.load() = menu("ban", "Ban With Reason", MEMBER, USER, visible = {
        it.userId != null && it.userId != myId && it.guildId != null && guildPermissions(it.guildId) and Permission.BAN_MEMBERS != 0L
    }) { context ->
        val userId = context.userId ?: return@menu
        val guildId = context.guildId ?: return@menu
        fun ban(reason: String) = dialogs.confirm("Ban ${userName(userId)}?", reason, "Ban") {
            // The reason travels in a header, which only takes plain characters.
            api.banGuildMember(guildId, userId, RestAPIParams.BanGuildMember(0), URLEncoder.encode(reason, "UTF-8").replace("+", "%20"))
                .request(this) { toast("Banned ${userName(userId)}") }
        }
        val reasons = settings.getString(REASONS, "Spam; Harassment; Scam account; Breaking the rules").split(";").map(String::trim).filter(String::isNotEmpty)
        listPage("Ban ${userName(userId)}", "Pick a reason", reasons.map { reason -> Entry(reason) { it.closePage(); ban(reason) } } +
            Entry("Other…") { it.closePage(); askText("Ban reason", "Reason", onSave = ::ban) })
    }
}
