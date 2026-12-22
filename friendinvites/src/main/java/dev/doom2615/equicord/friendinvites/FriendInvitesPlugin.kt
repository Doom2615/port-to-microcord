package dev.doom2615.equicord.friendinvites

import com.discord.models.domain.ModelInvite
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.api
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.request
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Vencord's FriendInvites (afn, Dziurwa), which FriendCodes builds on. */
class FriendInvitesPlugin : Port() {
    override fun PluginScope.load() {
        action("createfriendinvite", "Make a link that adds you as a friend") {
            api.createFriendInvite(context = "").request(this) { showText("Friend invite", describe(it)) }
        }
        action("friendinvites", "Show or revoke your friend invites") {
            api.getFriendInvites().request(this) { invites ->
                listPage("Friend invites", "Tap one to copy it", invites.map { invite ->
                    Entry(describe(invite)) { it.copyToClipboard("https://discord.gg/${invite.code}"); toast("Copied") }
                } + if (invites.isEmpty()) emptyList() else listOf(Entry("Revoke all") {
                    invites.forEach { invite -> api.revokeInvite(invite.code.orEmpty()).request(this) }
                    toast("Revoking ${invites.size} invites")
                    it.closePage()
                }))
            }
        }
    }
}

private fun describe(invite: ModelInvite) = "https://discord.gg/${invite.code}\n${invite.getUses()}/${invite.getMaxUses()} uses, ends " +
    (invite.getExpirationTime().takeIf { it > 0 }?.let { DateFormat.getDateTimeInstance().format(Date(it)) } ?: "never")
