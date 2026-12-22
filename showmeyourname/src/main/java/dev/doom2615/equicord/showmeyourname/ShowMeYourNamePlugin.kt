package dev.doom2615.equicord.showmeyourname

import com.discord.stores.StoreStream
import dev.doom2615.equicord.decorate
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's ShowMeYourName. */
private const val FORMAT = "format"
private const val DEFAULT = "{name} ({username})"

class ShowMeYourNamePlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(FORMAT, "Name format", "{name} is what Microcord shows, plus {username} and {id}", DEFAULT)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.decorate { views, message ->
            val author = views.author ?: return@decorate
            val id = message.authorId ?: return@decorate
            val username = StoreStream.getUsers().getUsers()[id]?.username ?: return@decorate
            author.text = formatName(scope.settings.getString(FORMAT, DEFAULT), author.text.toString(), username, id)
        }
    }
}

internal fun formatName(format: String, name: String, username: String, id: Long) =
    if (name == username && format == DEFAULT) name
    else format.replace("{name}", name).replace("{username}", username).replace("{id}", id.toString())
