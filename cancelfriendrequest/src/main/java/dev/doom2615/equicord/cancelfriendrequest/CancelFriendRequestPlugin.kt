package dev.doom2615.equicord.cancelfriendrequest

import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CancelFriendRequest. */
class CancelFriendRequestPlugin : Port() {
    override fun PluginScope.load() = menu("cancel", "Cancel Friend Request", USER, visible = {
        StoreStream.getUserRelationships().getRelationships()[it.userId] == ModelUserRelationship.TYPE_INVITE_OUTGOING
    }) { context ->
        api.removeRelationship(context.userId ?: return@menu, "").request(this) { toast("Request cancelled") }
    }
}
