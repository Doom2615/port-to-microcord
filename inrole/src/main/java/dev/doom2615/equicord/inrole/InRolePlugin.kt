package dev.doom2615.equicord.inrole

import com.discord.stores.StoreStream
import dev.doom2615.equicord.showText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginAsyncSlashCommand
import rx.Completable

/** Port of Equicord's InRole. */
class InRolePlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerSlashCommand(pluginAsyncSlashCommand(
            "inrole", "inrole", "Shows who has a role",
            execute = { context, respond ->
                respond(null)
                val guildId = context.channel.guildId ?: 0L
                val wanted = context.arguments["role"] as String
                val role = StoreStream.getGuilds().getRoles()[guildId]?.values
                    ?.firstOrNull { it.name.equals(wanted, ignoreCase = true) }
                if (role == null) {
                    scope.dialogs.alert("In Role", "No role called $wanted here.")
                } else {
                    val users = StoreStream.getUsers().getUsers()
                    val names = StoreStream.getGuilds().getMembers()[guildId]?.values.orEmpty()
                        .filter { role.id in it.getRoles() }
                        .map { it.nick ?: users[it.userId]?.username ?: it.userId.toString() }
                        .sortedBy(String::lowercase)
                    scope.showText("${role.name} (${names.size} loaded)", names.joinToString("\n"))
                }
            },
        ) {
            string("role", "Role name", required = true)
        })
    }
}
