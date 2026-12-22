package dev.doom2615.equicord.husk

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.composerButton
import dev.doom2615.equicord.react
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val EMOJI = "emoji"

/** Port of Equicord's Husk (nin0). */
class HuskPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(EMOJI, "Emoji", "An emoji, or name:id for a custom one", default = "husk:1026532993923293184")
    }

    override fun PluginScope.load() = composerButton("husk", "Husk", "🌽") { composer ->
        val last = StoreStream.getMessages().getMessages(composer.channel.channelId).lastOrNull() ?: return@composerButton
        react(this, last, settings.getString(EMOJI, "husk:1026532993923293184").trim('<', '>', ':'))
    }
}
