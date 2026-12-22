package dev.doom2615.equicord.spotifysharecommands

import com.discord.models.domain.spotify.ModelSpotifyTrack
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.api
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.request
import dev.doom2615.equicord.sendText
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's SpotifyShareCommands (katlyn). */
class SpotifyShareCommandsPlugin : Port() {
    override fun PluginScope.load() {
        fun share(name: String, what: String, link: (ModelSpotifyTrack) -> String?) = action(name, "Send your current Spotify $what") { context ->
            val id = StoreStream.getPresences().getLocalPresence()?.activities.orEmpty().firstOrNull { it.name == "Spotify" }?.syncId
            if (id == null) toast("You are not playing anything on Spotify")
            else if (name == "track") sendText(context.channel.channelId, "https://open.spotify.com/track/$id")
            else api.getSpotifyTrack(id).request(this) { track ->
                link(track)?.let { sendText(context.channel.channelId, it) } ?: toast("Spotify did not say which $what this is")
            }
        }
        share("track", "track") { null }
        share("album", "album") { track -> track.album?.id?.let { "https://open.spotify.com/album/$it" } }
        share("artist", "artist") { track -> track.artists?.firstOrNull()?.id?.let { "https://open.spotify.com/artist/$it" } }
    }
}
