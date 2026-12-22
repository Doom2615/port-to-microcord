package dev.doom2615.equicord.dearrow

import com.discord.api.message.embed.EmbedThumbnail
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.call
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.http
import dev.doom2615.equicord.onMain
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.concurrent.ConcurrentHashMap
import org.json.JSONObject

/** Port of Vencord's Dearrow (Ven). */
class DearrowPlugin : Port() {
    override fun PluginScope.load() {
        val better = ConcurrentHashMap<String, Better>()
        val asked = ConcurrentHashMap<String, Boolean>()
        embeds { _, embed, _ ->
            val id = videoId(embed.url.orEmpty()) ?: return@embeds embed
            if (asked.put(id, true) == null) background("Dearrow") {
                better[id] = branding(http("https://sponsor.ajay.app/api/branding?videoID=$id"), id)
                onMain { ui.refreshMessages() }
            }
            val found = better[id] ?: return@embeds embed
            val picture = found.thumbnail?.let { embed.thumbnail?.let { old -> call<EmbedThumbnail>(old, "copy", it, it, old.height, old.width) } }
            embed.copy(title = found.title ?: embed.title, thumbnail = picture ?: embed.thumbnail)
        }
    }
}

internal data class Better(val title: String?, val thumbnail: String?)

internal fun videoId(url: String) = Regex("(?:youtube\\.com/(?:watch\\?v=|shorts/)|youtu\\.be/)([\\w-]{11})").find(url)?.groupValues?.get(1)

/** Only what people voted for or a moderator locked counts, as in the original. */
internal fun branding(json: String, id: String): Better {
    val data = JSONObject(json)
    fun first(list: String) = data.optJSONArray(list)?.optJSONObject(0)?.takeIf { it.optBoolean("locked") || it.optInt("votes") >= 0 }?.takeUnless { it.optBoolean("original") }
    return Better(
        first("titles")?.optString("title")?.replace(Regex("(^|\\s)>(\\S)"), "$1$2"),
        first("thumbnails")?.let { "https://dearrow-thumb.ajay.app/api/v1/getThumbnail?videoID=$id&time=${it.getDouble("timestamp")}" },
    )
}
