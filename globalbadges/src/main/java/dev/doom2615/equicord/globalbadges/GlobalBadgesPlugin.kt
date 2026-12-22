package dev.doom2615.equicord.globalbadges

import android.widget.TextView
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.http
import dev.doom2615.equicord.length
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginProfileContribution
import java.util.concurrent.ConcurrentHashMap
import kotlin.concurrent.thread
import org.json.JSONObject

private const val API = "https://badges.equicord.org"

/** Port of Equicord's GlobalBadges (HypedDomi, Hosted by Wolfie). */
class GlobalBadgesPlugin : Port() {
    override fun PluginScope.load() {
        val badges = ConcurrentHashMap<Long, String>()
        ui.registerProfile(pluginProfileContribution("badges", "Mod badges", { TextView(it).apply { textSize = 14f } }) {
            isVisible = { !it.isBot }
            bind = { view, profile ->
                (view as TextView).setTextColor(profile.primaryTextColor)
                view.tag = profile.userId
                view.text = badges[profile.userId].orEmpty()
                if (!badges.containsKey(profile.userId)) thread {
                    val text = runCatching { names(http("$API/${profile.userId}")) }.getOrDefault("")
                    badges[profile.userId] = text
                    onMain { if (view.tag == profile.userId) view.text = text }
                }
            }
        })
    }
}

internal fun names(json: String): String {
    val list = JSONObject(json).optJSONArray("badges") ?: return ""
    val names = (0 until list.length()).map { list.getJSONObject(it).getString("tooltip") }.distinct()
    return if (names.isEmpty()) "" else "Mod badges\n" + names.joinToString("\n") { "• $it" }
}
