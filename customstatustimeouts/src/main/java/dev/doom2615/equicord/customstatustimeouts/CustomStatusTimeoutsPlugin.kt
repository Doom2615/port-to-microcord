package dev.doom2615.equicord.customstatustimeouts

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.duration
import dev.doom2615.equicord.length
import dev.doom2615.equicord.setCustomStatus
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's CustomStatusTimeouts (Vendicated). */
class CustomStatusTimeoutsPlugin : Port() {
    override fun PluginScope.load() = action("status", "Set a custom status for a while", {
        string("text", "Status text", required = true)
        string("for", "How long, like 45m, 3h or 2d", required = true)
    }) { context ->
        val length = duration(context.text("for"))
        if (length == null) {
            dialogs.alert("Status", "Write the time like 45m, 3h or 2d.")
        } else {
            setCustomStatus(context.text("text"), System.currentTimeMillis() + length)
            toast("Status set")
        }
    }
}
