package dev.doom2615.equicord.universalmention

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.length
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's UniversalMention. */
class UniversalMentionPlugin : Port() {
    override fun PluginScope.load() = action("mention", "Mention anyone by ID", {
        string("user", "User ID", required = true)
    }) { context ->
        val id = context.text("user").filter(Char::isDigit)
        if (id.length < 17) toast("That is not a user ID") else StoreStream.getChat().replaceChatText("<@$id>")
    }
}
