package dev.doom2615.equicord.showbadgesinchat

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope

private val BADGES = listOf(
    1 shl 0 to "🛠", 1 shl 1 to "🤝", 1 shl 2 to "🎪", 1 shl 3 to "🐛", 1 shl 6 to "🦁", 1 shl 7 to "🧠", 1 shl 8 to "⚖",
    1 shl 9 to "🕰", 1 shl 14 to "🐞", 1 shl 17 to "🤖", 1 shl 18 to "🛡", 1 shl 22 to "⚡",
)

/** Port of Equicord's ShowBadgesInChat (Inbestigator, KrystalSkull). */
class ShowBadgesInChatPlugin : Port() {
    override fun PluginScope.load() = messageText("badges", "Badges") { badges(user(it.authorId)?.publicFlags ?: 0) }
}

internal fun badges(flags: Int): String? = BADGES.filter { flags and it.first != 0 }.joinToString("") { it.second }.ifEmpty { null }
