package dev.doom2615.equicord.irememberyou

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.guildName
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.saveFile
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's IRememberYou (zoodogood). */
class IRememberYouPlugin : Port() {
    override fun PluginScope.load() {
        val people = saved("people")
        onNewMessage { message ->
            val author = message.author ?: return@onNewMessage
            val dm = isDm(message.channelId)
            if (author.bot == true || !dm && message.mentions.orEmpty().none { it.id == myId }) return@onNewMessage
            val line = "${author.username} (${if (dm) "direct messages" else guildName(channel(message.channelId)?.guildId)})"
            if (people.text(author.id.toString()) != line) people.edit { put(author.id.toString(), line) }
        }
        action("remembered", "Show and save the people and servers you know") {
            val lines = people.keys().map { "$it  ${people.text(it)}" }
            val friends = StoreStream.getUserRelationships().getRelationships().keys.map { "$it  ${userName(it)} (friend)" }
            val servers = StoreStream.getGuilds().getGuilds().values.map { "${it.id}  ${it.name} (server)" }
            val all = (friends + lines + servers).distinct()
            dialogs.confirm("People and servers", "${all.size} saved.", "Save to Downloads") {
                background("Save") {
                    applicationContext.saveFile("people-and-servers.txt", "text/plain", all.joinToString("\n").toByteArray())
                    toast("Saved people-and-servers.txt")
                }
            }
        }
    }
}
