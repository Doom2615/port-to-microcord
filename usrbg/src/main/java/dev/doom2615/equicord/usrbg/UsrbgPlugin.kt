package dev.doom2615.equicord.usrbg

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.http
import dev.doom2615.equicord.profileImage
import dev.mantikafasi.manticord.plugins.api.PluginScope
import org.json.JSONObject

private const val DATABASE = "https://usrbg.is-hardly.online/users"

/** Port of Vencord's USRBG (AutumnVN, Kernel, katlyn, TheKodeToad). */
class UsrbgPlugin : Port() {
    override fun PluginScope.load() {
        var banners = emptyMap<Long, String>()
        background("USRBG") { banners = banners(http(DATABASE)) }
        profileImage("banner", "USRBG banner") { banners[it.userId] }
    }
}

internal fun banners(json: String): Map<Long, String> {
    val data = JSONObject(json)
    val base = "${data.getString("endpoint")}/${data.getString("bucket")}/${data.getString("prefix")}"
    val users = data.getJSONObject("users")
    return users.keys().asSequence().associate { it.toLong() to "$base$it?${users.getString(it)}" }
}
