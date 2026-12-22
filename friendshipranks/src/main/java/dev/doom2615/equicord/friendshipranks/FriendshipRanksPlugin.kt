package dev.doom2615.equicord.friendshipranks

import com.discord.stores.StoreStream
import dev.doom2615.equicord.messageText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's FriendshipRanks. */
class FriendshipRanksPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.messageText("rank", "Friendship Rank") { message ->
            val id = message.authorId ?: return@messageText null
            val relationships = StoreStream.getUserRelationships()
            if (relationships.getRelationships()[id] != 1) return@messageText null
            val since = relationships.getSince(id)?.dateTimeMillis ?: return@messageText null
            rank((System.currentTimeMillis() - since) / 86_400_000)
        }
    }
}

internal fun rank(days: Long) = when {
    days >= 730 -> "👑 Royalty"
    days >= 365 -> "⭐ Star"
    days >= 182 -> "⚔️ Fighter"
    days >= 90 -> "🔥 Burning"
    days >= 30 -> "🌸 Blooming"
    else -> "🌱 Sprout"
}
