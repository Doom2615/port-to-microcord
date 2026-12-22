package dev.doom2615.equicord.greetstickerpicker

import com.discord.restapi.RestAPIParams
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.request
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope

private val STICKERS = listOf(
    749054660769218631L to "Wave (Wumpus)", 751606379340365864L to "Wave (Nelly)", 754108890559283200L to "Howdy", 819128604311027752L to "Hello",
)

/** Port of Vencord's GreetStickerPicker (Ven). */
class GreetStickerPickerPlugin : Port() {
    override fun PluginScope.load() = menu("greet", "Greet With A Sticker", CHANNEL, visible = { isDm(it.channelId) }) { context ->
        val channelId = context.channelId ?: return@menu
        listPage("Greet", channelName(channelId), STICKERS.map { (id, name) ->
            Entry(name) {
                api.sendGreetMessage(channelId, RestAPIParams.GreetMessage(listOf(id)), "").request(this)
                it.closePage()
            }
        })
    }
}
