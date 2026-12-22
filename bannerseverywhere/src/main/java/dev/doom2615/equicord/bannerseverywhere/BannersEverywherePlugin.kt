package dev.doom2615.equicord.bannerseverywhere

import android.view.View
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import dev.doom2615.equicord.MEMBERS
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.child
import dev.doom2615.equicord.http
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.showOver
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope
import org.json.JSONObject

/** Port of Equicord's BannersEverywhere (ImLvna, AutumnVN). */
class BannersEverywherePlugin : Port() {
    override fun PluginScope.load() {
        var custom = emptyMap<Long, String>()
        background("Banners") { custom = banners(http("https://usrbg.is-hardly.online/users")) }
        rows(MEMBERS) { row, item ->
            val view = row.child("channel_members_list_item_nameplate") ?: return@rows
            // A real nameplate stays; an empty one is free to hold the banner.
            if (item !is ChannelMembersListAdapter.Item.Member || item.nameplate != null) return@rows view.showOver(null, false)
            val url = custom[item.userId] ?: (user(item.userId)?.banner ?: profile(item.userId)?.userProfile?.banner)
                ?.let { "https://cdn.discordapp.com/banners/${item.userId}/$it.png?size=480" }
            if (url == null && view.foreground == null) return@rows
            view.showOver(url, false)
            view.visibility = if (url == null) View.GONE else View.VISIBLE
            view.foreground?.alpha = 90
        }
    }
}

internal fun banners(json: String): Map<Long, String> {
    val data = JSONObject(json)
    val base = "${data.getString("endpoint")}/${data.getString("bucket")}/${data.getString("prefix")}"
    val users = data.getJSONObject("users")
    return users.keys().asSequence().associate { it.toLong() to "$base$it?${users.getString(it)}" }
}
