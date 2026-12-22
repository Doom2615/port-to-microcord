package dev.doom2615.equicord.mutualgroupdms

import com.discord.stores.StoreStream
import dev.doom2615.equicord.profileText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's MutualGroupDMs. */
class MutualGroupDmsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.profileText("groups", "Mutual groups") { profile ->
            if (profile.isCurrentUser) return@profileText null
            val users = StoreStream.getUsers().getUsers()
            StoreStream.getChannels().getAllChannels().values
                .filter { it.type == 3 && it.recipientIds?.contains(profile.userId) == true }
                .map { group ->
                    group.name?.takeIf(String::isNotBlank)
                        ?: group.recipientIds.orEmpty().mapNotNull { users[it]?.username }.joinToString(", ")
                }
                .joinToString("\n")
                .ifEmpty { null }
        }
    }
}
