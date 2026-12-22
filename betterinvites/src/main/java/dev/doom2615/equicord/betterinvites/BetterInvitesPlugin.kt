package dev.doom2615.equicord.betterinvites

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.http
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.snowflakeTime
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date
import org.json.JSONObject

/** Port of Equicord's BetterInvites (iamme). */
class BetterInvitesPlugin : Port() {
    override fun PluginScope.load() = menu("invite", "Invite Details", MESSAGE, visible = {
        inviteCode(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()) != null
    }) { context ->
        val code = inviteCode(loadedMessage(context.channelId, context.messageId)?.content.orEmpty()) ?: return@menu
        background("Invite") {
            val invite = JSONObject(http("https://discord.com/api/v9/invites/$code?with_counts=true&with_expiration=true"))
            val guild = invite.optJSONObject("guild")
            val inviter = invite.optJSONObject("inviter")
            showText(guild?.optString("name") ?: "Invite", listOfNotNull(
                guild?.optString("description")?.takeIf { it.isNotEmpty() && it != "null" },
                "Members: ${invite.optInt("approximate_member_count")}, ${invite.optInt("approximate_presence_count")} online",
                invite.optJSONObject("channel")?.let { "Channel: #${it.optString("name")}" },
                "Ends: " + (invite.optString("expires_at").takeIf { it.isNotEmpty() && it != "null" }?.take(16)?.replace('T', ' ') ?: "never"),
                inviter?.let { "Made by: ${it.optString("username")} (${it.optString("id")})" },
                guild?.let { "Server made: ${DateFormat.getDateInstance().format(Date(snowflakeTime(it.optString("id").toLong())))}" },
            ).joinToString("\n"))
        }
    }
}

internal fun inviteCode(text: String) = Regex("(?:discord\\.gg|discord(?:app)?\\.com/invite)/([\\w-]+)").find(text)?.groupValues?.get(1)
