package dev.doom2615.equicord.savefavoritegifs

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.background
import dev.doom2615.equicord.saveFile
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's SaveFavoriteGIFs (thororen). */
class SaveFavoriteGifsPlugin : Port() {
    override fun PluginScope.load() = action("savegifs", "Save your favorite GIF links to Downloads") {
        val links = StoreStream.getMediaFavorites().getFavoriteGifs().map { it.tenorGifUrl.ifEmpty { it.gifImageUrl } }
        background("Save GIFs") {
            applicationContext.saveFile("favorite-gifs.txt", "text/plain", links.joinToString("\n").toByteArray())
            toast("Saved ${links.size} links to favorite-gifs.txt")
        }
    }
}
