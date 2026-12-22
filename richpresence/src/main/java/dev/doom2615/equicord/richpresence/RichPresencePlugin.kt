package dev.doom2615.equicord.richpresence

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.guard
import dev.doom2615.equicord.http
import dev.doom2615.equicord.length
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginActivityType
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginActivity
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.net.URLEncoder
import java.security.MessageDigest
import kotlin.concurrent.thread
import kotlin.random.Random
import org.json.JSONArray
import org.json.JSONObject

private const val SERVICE = "service"
private const val SERVER = "server"
private const val NAME = "name"
private const val SECRET = "secret"

/** Port of Equicord's RichPresence. */
class RichPresencePlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(SERVICE, "Service", "statsfm", listOf("statsfm" to "stats.fm", "jellyfin" to "Jellyfin", "navidrome" to "Navidrome", "osu" to "osu!", "gensokyo" to "Gensokyo Radio"))
        text(SERVER, "Server address", "Jellyfin and Navidrome, starting with https://")
        text(NAME, "User name", "Everything except Gensokyo Radio")
        text(SECRET, "API key or password", "Jellyfin, Navidrome and osu! (API v1 key)")
    }

    override fun PluginScope.load() {
        fun update() = thread {
            guard {
                val playing = playing()
                if (playing == null) activities.clearActivity() else activities.setActivity(pluginActivity(playing.service) {
                    type = if (playing.service == "osu!") PluginActivityType.PLAYING else PluginActivityType.LISTENING
                    details = playing.title
                    state = playing.artist
                    largeText = playing.album
                })
            }
        }
        update()
        every(20_000) { update() }
        onStop { activities.clearActivity() }
    }

    private fun PluginScope.playing(): Playing? {
        fun value(key: String) = URLEncoder.encode(settings.getString(key), "UTF-8")
        val server = settings.getString(SERVER).trimEnd('/')
        val service = settings.getString(SERVICE, "statsfm")
        if (service in setOf("jellyfin", "navidrome") && !server.startsWith("https://")) return null
        if (service != "gensokyo" && settings.getString(NAME).isEmpty()) return null
        return when (service) {
            "jellyfin" -> jellyfin(http("$server/Sessions?ActiveWithinSeconds=60", headers = mapOf("X-Emby-Token" to settings.getString(SECRET))), settings.getString(NAME))
            "navidrome" -> {
                val salt = Random.nextLong().toString(16).removePrefix("-")
                val token = MessageDigest.getInstance("MD5").digest((settings.getString(SECRET) + salt).toByteArray()).joinToString("") { "%02x".format(it) }
                navidrome(http("$server/rest/getNowPlaying?u=${value(NAME)}&t=$token&s=$salt&v=1.16.1&c=microcord&f=json"), settings.getString(NAME))
            }
            "osu" -> osu(http("https://osu.ppy.sh/api/get_user_recent?k=${value(SECRET)}&u=${value(NAME)}&limit=1"))
            "gensokyo" -> gensokyo(http("https://gensokyoradio.net/api/station/playing/"))
            else -> statsFm(http("https://api.stats.fm/api/v1/users/${value(NAME)}/streams/current"))
        }
    }
}

internal data class Playing(val service: String, val title: String, val artist: String?, val album: String? = null)

private fun JSONObject.words(key: String) = optString(key).takeIf { it.isNotEmpty() && it != "null" }

internal fun jellyfin(json: String, user: String): Playing? {
    val sessions = JSONArray(json)
    val item = (0 until sessions.length()).map(sessions::getJSONObject)
        .firstOrNull { it.optString("UserName").equals(user, ignoreCase = true) && it.has("NowPlayingItem") }?.getJSONObject("NowPlayingItem") ?: return null
    return Playing("Jellyfin", item.getString("Name"), item.words("AlbumArtist") ?: item.words("SeriesName"), item.words("Album"))
}

internal fun navidrome(json: String, user: String): Playing? {
    val entries = JSONObject(json).getJSONObject("subsonic-response").optJSONObject("nowPlaying")?.optJSONArray("entry") ?: return null
    val entry = (0 until entries.length()).map(entries::getJSONObject).firstOrNull { it.optString("username").equals(user, ignoreCase = true) } ?: return null
    return Playing("Navidrome", entry.getString("title"), entry.words("artist"), entry.words("album"))
}

internal fun osu(json: String): Playing? = JSONArray(json).optJSONObject(0)?.let { Playing("osu!", "Beatmap ${it.optString("beatmap_id")}", "${it.optString("score")} points, rank ${it.optString("rank")}") }

internal fun gensokyo(json: String): Playing? = JSONObject(json).optJSONObject("SONGINFO")?.let {
    Playing("Gensokyo Radio", it.words("TITLE") ?: return null, it.words("ARTIST"), it.words("ALBUM"))
}

internal fun statsFm(json: String): Playing? = JSONObject(json).optJSONObject("item")?.optJSONObject("track")?.let { track ->
    Playing("stats.fm", track.getString("name"), track.optJSONArray("artists")?.optJSONObject(0)?.words("name"), track.optJSONArray("albums")?.optJSONObject(0)?.words("name"))
}
