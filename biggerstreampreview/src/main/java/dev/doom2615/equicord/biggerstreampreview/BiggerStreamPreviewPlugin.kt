package dev.doom2615.equicord.biggerstreampreview

import com.discord.models.domain.ModelApplicationStream
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.imagePage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.request
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's BiggerStreamPreview (phil). */
class BiggerStreamPreviewPlugin : Port() {
    override fun PluginScope.load() {
        var streams = emptyMap<Long, ModelApplicationStream>()
        StoreStream.getApplicationStreaming().observeStreamsByUser().each { streams = it }
        menu("preview", "View Stream Preview", USER, visible = { it.userId in streams }) { context ->
            val stream = streams[context.userId] ?: return@menu
            api.getStreamPreview(stream.encodedStreamKey, System.currentTimeMillis()).request(this) { preview ->
                imagePage(userName(context.userId), preview.url)
            }
        }
    }
}
