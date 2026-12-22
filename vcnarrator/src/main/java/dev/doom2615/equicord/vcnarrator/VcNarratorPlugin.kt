package dev.doom2615.equicord.vcnarrator

import android.os.Handler
import android.os.HandlerThread
import android.speech.tts.TextToSpeech
import com.discord.stores.StoreStream
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's VcNarrator (Ven). */
private const val INTERVAL = 2_000L

class VcNarratorPlugin : ManticordPlugin {
    private var thread: HandlerThread? = null
    private var speech: TextToSpeech? = null

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val voice = TextToSpeech(scope.applicationContext) {}
        speech = voice
        val worker = HandlerThread("vcnarrator").apply { start() }
        thread = worker
        val handler = Handler(worker.looper)
        var channel: Long? = null
        var members = emptySet<Long>()
        // shortcut: polls the voice states; observe them instead if the delay or battery cost matters.
        handler.post(object : Runnable {
            override fun run() {
                runCatching {
                    val me = StoreStream.getUsers().getMe().id
                    val guild = StoreStream.getVoiceStates().get().values.firstOrNull { it[me]?.channelId != null }
                    val current = guild?.get(me)?.channelId
                    val now = guild.orEmpty().filterValues { it.channelId == current }.keys - me
                    if (current != null && current == channel) {
                        val users = StoreStream.getUsers().getUsers()
                        announcements(members, now) { users[it]?.username ?: "Someone" }
                            .forEach { voice.speak(it, TextToSpeech.QUEUE_ADD, null, it) }
                    }
                    channel = current
                    members = now.toSet()
                }
                handler.postDelayed(this, INTERVAL)
            }
        })
    }

    override fun stop(): Completable = Completable.fromAction {
        thread?.quit()
        speech?.shutdown()
        thread = null
        speech = null
    }
}

internal fun announcements(before: Set<Long>, after: Set<Long>, name: (Long) -> String): List<String> =
    (after - before).map { "${name(it)} joined" } + (before - after).map { "${name(it)} left" }
