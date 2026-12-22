package dev.doom2615.equicord.replypingcontrol

import com.discord.stores.StoreStream
import com.discord.utilities.user.UserUtils.synthesizeApiUser
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val MODE = "mode"
private const val PEOPLE = "people"

/** Port of Equicord's ReplyPingControl (ant0n, MrDiamond). */
class ReplyPingControlPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(MODE, "Replies to you", "never", listOf("never" to "Never ping", "always" to "Always ping"))
        text(PEOPLE, "Except from these user IDs", "Comma separated")
    }

    override fun PluginScope.load() {
        ui.registerMessageInterceptor(pluginMessageInterceptor("ping", RECEIVE, transform = { message ->
            if (message.referencedMessage?.author?.id != myId || message.author?.id == myId) return@pluginMessageInterceptor message
            val except = message.author?.id.toString() in parseList(settings.getString(PEOPLE))
            val ping = (settings.getString(MODE, "never") == "always") != except
            val mentions = message.mentions.orEmpty()
            val others = mentions.filter { it.id != myId }
            when {
                ping && others.size == mentions.size -> message.copy(mentions = mentions + StoreStream.getUsers().getMe().synthesizeApiUser())
                !ping && others.size != mentions.size && "<@$myId>" !in message.content.orEmpty() -> message.copy(mentions = others)
                else -> message
            }
        }))
    }
}
