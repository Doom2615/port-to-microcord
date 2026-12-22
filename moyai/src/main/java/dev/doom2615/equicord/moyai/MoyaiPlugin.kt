package dev.doom2615.equicord.moyai

import android.media.MediaPlayer
import com.discord.models.message.Message
import com.discord.stores.StoreStream
import dev.doom2615.equicord.RecentIds
import dev.doom2615.equicord.snowflakeTime
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's Moyai (Megu, Nuckyz). */
private const val SOUND = "https://github.com/Equicord/Equibored/raw/main/sounds/moyai/moyai.mp3"
private const val IGNORE_BOTS = "ignore_bots"

class MoyaiPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        toggle(IGNORE_BOTS, "Ignore bots", default = true)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val seen = RecentIds()
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("moyai", RECEIVE, transform = { message ->
            val count = moyaiCount(message.content.orEmpty())
            if (count > 0 && isNew(message.id, System.currentTimeMillis()) &&
                !(scope.settings.getBoolean(IGNORE_BOTS, true) && message.author?.bot == true) &&
                message.channelId == StoreStream.getChannelsSelected().getId() && seen.add(message.id)
            ) {
                play()
            }
            message
        }))
    }

    private fun play() {
        runCatching {
            MediaPlayer().apply {
                setDataSource(SOUND)
                setOnPreparedListener { it.start() }
                setOnCompletionListener { it.release() }
                setOnErrorListener { player, _, _ -> player.release(); true }
                prepareAsync()
            }
        }
    }
}

private val MOYAI = Regex("🗿|<a?:\\w*moy?ai\\w*:\\d+>", RegexOption.IGNORE_CASE)

internal fun moyaiCount(content: String) = MOYAI.findAll(content).count()

/** The receive hook also runs for edits and embeds, so only new messages from others count. */
internal fun isNew(messageId: Long, now: Long) = now - snowflakeTime(messageId) < 60_000
