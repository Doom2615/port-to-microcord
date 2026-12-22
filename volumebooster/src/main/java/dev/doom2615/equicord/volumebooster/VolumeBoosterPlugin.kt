package dev.doom2615.equicord.volumebooster

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's VolumeBooster (Nuckyz, sadan). */
class VolumeBoosterPlugin : Port() {
    override fun PluginScope.load() = menu("boost", "Boost Volume", USER, visible = { it.userId != null && it.userId != myId }) { context ->
        val userId = context.userId ?: return@menu
        listPage("Volume", userName(userId), listOf(100, 200, 300, 400, 500, 750, 1000).map { percent ->
            Entry("$percent%") {
                StoreStream.getMediaSettings().setUserOutputVolume(userId, percent.toFloat())
                it.closePage()
            }
        })
    }
}
