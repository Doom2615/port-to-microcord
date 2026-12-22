package dev.doom2615.equicord.vcnarrator

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import com.discord.stores.StoreStream
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's VcNarrator (Ven). */
private const val INTERVAL = 2_000L

class VcNarratorPlugin : ManticordPlugin {
    private var thread: HandlerThread? = null
    private var context: Context? = null
    @Volatile private var speech: Messenger? = null
    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            speech = Messenger(service)
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            speech = null
        }
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        context = scope.applicationContext
        // The plugin ID is also the package this APK is installed as.
        val service = Intent().setClassName(scope.pluginId, SpeechService::class.java.name)
        check(scope.applicationContext.bindService(service, connection, Context.BIND_AUTO_CREATE)) {
            "Could not start the speech service"
        }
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
                            .forEach(::speak)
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
        thread = null
        context?.unbindService(connection)
        context = null
        speech = null
    }

    private fun speak(text: String) {
        speech?.send(Message.obtain().apply { data = Bundle().apply { putString(TEXT, text) } })
    }
}

internal fun announcements(before: Set<Long>, after: Set<Long>, name: (Long) -> String): List<String> =
    (after - before).map { "${name(it)} joined" } + (before - after).map { "${name(it)} left" }
