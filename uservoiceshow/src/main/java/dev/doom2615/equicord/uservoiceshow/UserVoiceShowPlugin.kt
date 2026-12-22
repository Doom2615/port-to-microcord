package dev.doom2615.equicord.uservoiceshow

import com.discord.stores.StoreStream
import dev.doom2615.equicord.profileText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's UserVoiceShow. */
class UserVoiceShowPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.profileText("voice", "In voice") { profile ->
            val channelId = StoreStream.getVoiceStates().get().values
                .firstNotNullOfOrNull { it[profile.userId]?.channelId } ?: return@profileText null
            val channel = StoreStream.getChannels().getChannel(channelId) ?: return@profileText null
            val guild = StoreStream.getGuilds().getGuild(channel.guildId)?.name
            listOfNotNull(channel.name ?: "Private call", guild).joinToString(" · ")
        }
    }
}
