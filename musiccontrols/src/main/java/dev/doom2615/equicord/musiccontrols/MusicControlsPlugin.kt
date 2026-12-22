package dev.doom2615.equicord.musiccontrols

import android.content.Context
import android.media.AudioManager
import android.view.KeyEvent
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.listPage
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's MusicControls. */
class MusicControlsPlugin : Port() {
    override fun PluginScope.load() = headerButton("music", "Music controls", { "🎵" }) {
        val audio = applicationContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        fun press(key: Int) {
            audio.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, key))
            audio.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, key))
        }
        listPage("Music", "", listOf(
            Entry("⏯  Play or pause") { press(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE) },
            Entry("⏭  Next") { press(KeyEvent.KEYCODE_MEDIA_NEXT) },
            Entry("⏮  Previous") { press(KeyEvent.KEYCODE_MEDIA_PREVIOUS) },
            Entry("🔊  Louder") { audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI) },
            Entry("🔉  Quieter") { audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI) },
        ))
    }
}
