package dev.doom2615.equicord.keyboardsounds

import android.media.SoundPool
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.io.File
import java.util.WeakHashMap

private const val PACK = "pack"
private const val VOLUME = "volume"
private const val HOST = "https://raw.githubusercontent.com/Equicord/Equibored/main/sounds/keyboardSounds"
private val PACKS = mapOf(
    "operagx" to listOf("operagx/click1.wav", "operagx/click2.wav", "operagx/click3.wav"),
    "osu" to listOf("osu/key-press-1.mp3", "osu/key-press-2.mp3", "osu/key-press-3.mp3", "osu/key-press-4.mp3"),
)

/** Port of Equicord's KeyboardSounds (HypedDomi). */
class KeyboardSoundsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(PACK, "Sounds", "operagx", listOf("operagx" to "Opera GX", "osu" to "osu!"))
        text(VOLUME, "Volume", "1 to 100", default = "50")
    }

    override fun PluginScope.load() {
        val pool = SoundPool.Builder().setMaxStreams(4).build()
        onStop { pool.release() }
        var clicks = emptyList<Int>()
        background("Keyboard sounds") {
            clicks = PACKS.getValue(settings.getString(PACK, "operagx")).map { path ->
                val file = File(storage.cacheDir, path.replace('/', '-'))
                if (!file.exists()) file.writeBytes(download("$HOST/$path", 1024 * 1024))
                pool.load(file.path, 1)
            }
        }
        val watched = WeakHashMap<View, Boolean>()
        beforeFrame { root ->
            val input = root.findFocus() as? EditText ?: return@beforeFrame
            if (watched.put(input, true) != null) return@beforeFrame
            val watcher = object : TextWatcher {
                override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                    val volume = (settings.getString(VOLUME, "50").toIntOrNull() ?: 50).coerceIn(1, 100) / 100f
                    if (before != count) clicks.randomOrNull()?.let { pool.play(it, volume, volume, 1, 0, 1f) }
                }
                override fun beforeTextChanged(text: CharSequence?, start: Int, count: Int, after: Int) = Unit
                override fun afterTextChanged(text: Editable?) = Unit
            }
            input.addTextChangedListener(watcher)
            onStop { input.removeTextChangedListener(watcher) }
        }
    }
}
