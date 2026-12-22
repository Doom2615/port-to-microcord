package dev.doom2615.equicord.bettersessions

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.api
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.request
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's BetterSessions (amia). */
class BetterSessionsPlugin : Port() {
    override fun PluginScope.load() {
        val names = saved("names")
        action("sessions", "Show the devices you are logged in on") {
            api.getAuthSessions().request(this) { answer ->
                listPage("Sessions", "Tap one to name it", answer.userSessions.orEmpty().map { session ->
                    val info = session.clientInfo
                    val name = names.text(session.idHash) ?: "${info?.os} · ${info?.platform}"
                    Entry("$name\n${info?.location ?: info?.ip}\nLast used ${session.approxLastUsedTime?.take(19)?.replace('T', ' ')} UTC") {
                        it.closePage()
                        askText("Session name", "Empty for the usual name", names.text(session.idHash).orEmpty()) { text ->
                            names.edit { if (text.isBlank()) remove(session.idHash) else put(session.idHash, text.trim()) }
                        }
                    }
                })
            }
        }
    }
}
