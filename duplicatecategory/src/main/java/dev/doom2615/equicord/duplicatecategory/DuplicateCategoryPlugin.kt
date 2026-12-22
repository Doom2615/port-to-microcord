package dev.doom2615.equicord.duplicatecategory

import com.discord.api.channel.Channel
import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.guildPermissions
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuContext
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's DuplicateCategory (bep). */
class DuplicateCategoryPlugin : Port() {
    override fun PluginScope.load() {
        fun copy(source: Channel, parent: Long?) = api.createGuildChannel(source.guildId, RestAPIParams.CreateGuildChannel(
            source.type, null, source.name, parent,
            source.permissionOverwrites.orEmpty().map(RestAPIParams.ChannelPermissionOverwrites::fromPermissionOverwrite), source.topic,
        ))
        fun visible(context: PluginContextMenuContext) = channel(context.channelId)?.type == Channel.CATEGORY &&
            guildPermissions(context.guildId) and Permission.MANAGE_CHANNELS != 0L
        menu("copy", "Duplicate Category", CHANNEL, visible = ::visible) { context ->
            copy(channel(context.channelId) ?: return@menu, null).request(this) { toast("Category copied") }
        }
        menu("copy_all", "Duplicate With Channels", CHANNEL, visible = ::visible) { context ->
            val category = channel(context.channelId) ?: return@menu
            val inside = StoreStream.getChannels().getChannelsForGuild(category.guildId).values.filter { it.parentId == category.id }.sortedBy { it.position }
            dialogs.confirm("Duplicate category", "This creates ${inside.size + 1} channels.", "Duplicate") {
                copy(category, null).request(this) { answer ->
                    val parent = checkNotNull(answer.body()) { "Discord refused the category" }.id
                    inside.forEachIndexed { index, channel -> later(index * 1_000L) { copy(channel, parent).request(this) } }
                }
            }
        }
    }
}
