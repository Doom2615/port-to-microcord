package dev.doom2615.equicord.relationshipnotifier

import com.discord.stores.StoreStream
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable
import rx.Subscription

/** Port of Equicord's RelationshipNotifier (nick). */
class RelationshipNotifierPlugin : ManticordPlugin {
    private val subscriptions = mutableListOf<Subscription>()

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        var friends = emptySet<Long>()
        var friendsOf = 0L
        subscriptions += StoreStream.getUserRelationships().observeForType(1).subscribe { current ->
            val me = StoreStream.getUsers().getMe().id
            val gone = if (me == friendsOf) removed(friends, current.keys) else emptySet()
            friendsOf = me
            friends = current.keys.toSet()
            if (gone.isEmpty()) return@subscribe
            val users = StoreStream.getUsers().getUsers()
            val names = gone.joinToString(", ") { users[it]?.username ?: it.toString() }
            scope.dialogs.alert("Friend removed", "No longer on your friend list: $names")
        }
        var guilds = emptyMap<Long, String>()
        var guildsOf = 0L
        subscriptions += StoreStream.getGuilds().observeGuilds().subscribe { current ->
            val me = StoreStream.getUsers().getMe().id
            val gone = if (me == guildsOf) {
                // An outage also takes a server off the list, but not for good.
                removed(guilds.keys, current.keys) - StoreStream.getGuilds().getUnavailableGuilds()
            } else {
                emptySet() // switched account
            }
            guildsOf = me
            val names = gone.mapNotNull { guilds[it] }.joinToString(", ")
            guilds = current.mapValues { it.value.name }
            if (gone.isNotEmpty()) scope.dialogs.alert("Server removed", "No longer in: $names")
        }
    }

    override fun stop(): Completable = Completable.fromAction {
        subscriptions.forEach(Subscription::unsubscribe)
        subscriptions.clear()
    }
}

/** What left the set. Everything vanishing at once is a logout or reconnect, not a removal. */
internal fun removed(before: Set<Long>, after: Set<Long>): Set<Long> =
    if (after.isEmpty() && before.size > 1) emptySet() else before - after
