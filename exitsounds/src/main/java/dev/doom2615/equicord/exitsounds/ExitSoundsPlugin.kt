package dev.doom2615.equicord.exitsounds

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.playSound
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val SOUND = "sound"

/** Port of Equicord's ExitSounds (prism). */
class ExitSoundsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(SOUND, "Sound ID or link", "A soundboard sound ID, or a link to an audio file")
    }

    override fun PluginScope.load() {
        var inVoice = false
        StoreStream.getVoiceChannelSelected().observeSelectedVoiceChannelId().distinctUntilChanged().each { channel ->
            if (channel <= 0 && inVoice) soundUrl(settings.getString(SOUND))?.let(::playSound)
            inVoice = channel > 0
        }
    }
}

internal fun soundUrl(sound: String): String? = when {
    sound.startsWith("https://") -> sound
    sound.isNotEmpty() && sound.all(Char::isDigit) -> "https://cdn.discordapp.com/soundboard-sounds/$sound"
    else -> null
}
