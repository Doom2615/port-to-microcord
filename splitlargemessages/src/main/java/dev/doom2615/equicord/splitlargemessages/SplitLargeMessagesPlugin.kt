package dev.doom2615.equicord.splitlargemessages

import com.discord.stores.StoreStream
import com.discord.utilities.messagesend.MessageSendCoordinator
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.composerButton
import dev.doom2615.equicord.sendText
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

private const val LIMIT = 2000

/** Port of Equicord's SplitLargeMessages (Reycko). */
class SplitLargeMessagesPlugin : Port() {
    override fun PluginScope.load() = composerButton("split", "Send split into parts", "✂") { composer ->
        val limit = MessageSendCoordinator.characterLimit(StoreStream.getUsers().getMe().premiumTier).coerceAtLeast(LIMIT)
        val parts = split(composer.text.toString().trim(), limit)
        if (parts.size < 2) { toast("This message fits, just send it"); return@composerButton }
        if (parts.size > 10) { toast("That would be ${parts.size} messages. The most is 10."); return@composerButton }
        val channelId = composer.channel.channelId
        parts.forEachIndexed { index, part -> later(index * 1_200L) { sendText(channelId, part) } }
        StoreStream.getChat().replaceChatText("")
    }
}

/** Cuts at the last line or word that fits, and only inside a word when there is no other place. */
internal fun split(text: String, limit: Int): List<String> {
    val parts = mutableListOf<String>()
    var rest = text
    while (rest.length > limit) {
        val window = rest.substring(0, limit + 1)
        val cut = listOf('\n', ' ').map(window::lastIndexOf).firstOrNull { it > limit / 2 } ?: limit
        parts += rest.substring(0, cut).trimEnd()
        rest = rest.substring(cut).trimStart()
    }
    return if (rest.isEmpty()) parts else parts + rest
}
