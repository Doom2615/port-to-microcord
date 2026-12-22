package dev.doom2615.equicord.vcnarrator

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Messenger
import android.speech.tts.TextToSpeech

internal const val TEXT = "text"

/** Speaks from the plugin's own app: Microcord's manifest hides speech engines from it on Android 11+. */
class SpeechService : Service() {
    private var speech: TextToSpeech? = null

    override fun onBind(intent: Intent?): IBinder {
        val voice = TextToSpeech(this) {}
        speech = voice
        return Messenger(Handler(Looper.getMainLooper()) { message ->
            voice.speak(message.data.getString(TEXT), TextToSpeech.QUEUE_ADD, null, TEXT)
            true
        }).binder
    }

    override fun onDestroy() {
        speech?.shutdown()
    }
}
