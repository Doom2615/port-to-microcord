package dev.doom2615.equicord.micloopbacktester

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioRecord
import android.media.AudioTrack
import android.media.MediaRecorder
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.myVoiceChannel
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

private const val RATE = 44100

/** Port of Equicord's MicLoopbackTester (benjii). */
class MicLoopbackTesterPlugin : Port() {
    @Volatile private var running = false

    override fun PluginScope.load() {
        onStop { running = false }
        headerButton("mic", "Test your microphone", { if (running) "🔴" else "🎤" }) {
            if (running) { running = false; return@headerButton }
            if (myVoiceChannel() != null) { toast("Leave the call first"); return@headerButton }
            running = true
            toast("Speak now. Tap again to stop.")
            background("Microphone test") {
                try { loop() } finally { running = false }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun loop() {
        val size = AudioRecord.getMinBufferSize(RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT)
        check(size > 0) { "This device cannot record" }
        val input = AudioRecord(MediaRecorder.AudioSource.MIC, RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT, size * 2)
        check(input.state == AudioRecord.STATE_INITIALIZED) { "Microcord may not use the microphone. Allow it in Android's settings." }
        @Suppress("DEPRECATION")
        val output = AudioTrack(AudioManager.STREAM_MUSIC, RATE, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT, size * 2, AudioTrack.MODE_STREAM)
        try {
            input.startRecording()
            output.play()
            val buffer = ByteArray(size)
            while (running) {
                val read = input.read(buffer, 0, buffer.size)
                check(read >= 0) { "Recording stopped" }
                output.write(buffer, 0, read)
            }
        } finally {
            input.release()
            output.release()
        }
    }
}
