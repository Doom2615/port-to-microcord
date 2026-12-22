package dev.doom2615.equicord.animalese

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.guard
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import kotlin.random.Random

private const val VOLUME = "volume"
private const val SOUNDS = "https://raw.githubusercontent.com/Equicord/Equibored/main/sounds/animalese/high"

/** Port of Equicord's Animalese (ryanamay, Mocha). */
class AnimalesePlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(VOLUME, "Volume", "1 to 100", default = "50")
    }

    override fun PluginScope.load() {
        val sounds = ConcurrentHashMap<Int, ShortArray>()
        background("Animalese") {
            (1..30).forEach { number -> sounds[number] = wav(download("$SOUNDS/sound%02d.wav".format(number), 256 * 1024)) }
        }
        val queue = Executors.newSingleThreadExecutor()
        onStop { queue.shutdownNow() }
        onNewMessage { message ->
            if (message.channelId != openChannelId || sounds.size < 30) return@onNewMessage
            val letters = letters(message.content.orEmpty().take(100))
            if (letters.isEmpty()) return@onNewMessage
            val volume = (settings.getString(VOLUME, "50").toIntOrNull() ?: 50).coerceIn(1, 100) / 100f
            queue.execute { guard { speak(letters.mapNotNull(sounds::get), volume) } }
        }
    }
}

/** Sound numbers: a to z, 27 for "sh", 28 for "th" and 30 for a pause. */
internal fun letters(text: String): List<Int> {
    val lower = text.lowercase()
    val sounds = mutableListOf<Int>()
    var index = 0
    while (index < lower.length) {
        val char = lower[index]
        val next = lower.getOrNull(index + 1)
        when {
            char == 's' && next == 'h' -> { sounds += 27; index++ }
            char == 't' && next == 'h' -> { sounds += 28; index++ }
            char == ',' || char == '?' -> sounds += 30
            char == lower.getOrNull(index - 1) -> Unit
            char in 'a'..'z' -> sounds += char - 'a' + 1
        }
        index++
    }
    return sounds
}

/** The samples of a 16-bit WAV file. */
internal fun wav(bytes: ByteArray): ShortArray {
    val data = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
    var at = 12
    while (at + 8 <= bytes.size) {
        val size = data.getInt(at + 4)
        if (String(bytes, at, 4) == "data") {
            val count = minOf(size, bytes.size - at - 8) / 2
            return ShortArray(count) { data.getShort(at + 8 + it * 2) }
        }
        at += 8 + size
    }
    error("Not a WAV file")
}

private const val RATE = 44100

private fun speak(letters: List<ShortArray>, volume: Float) {
    val each = RATE * 9 / 100
    val pitch = 2.0
    val sound = ShortArray(letters.size * each)
    letters.forEachIndexed { index, letter ->
        val shift = pitch + Random.nextDouble() * 0.4
        for (at in 0 until each) letter.getOrNull((at * shift).toInt())?.let { sound[index * each + at] = it }
    }
    @Suppress("DEPRECATION")
    val track = AudioTrack(AudioManager.STREAM_MUSIC, RATE, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT, sound.size * 2, AudioTrack.MODE_STATIC)
    try {
        track.write(sound, 0, sound.size)
        track.setVolume(volume)
        track.play()
        Thread.sleep(sound.size * 1000L / RATE)
    } finally {
        track.release()
    }
}
