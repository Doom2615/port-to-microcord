package dev.doom2615.equicord.scheduledmessages

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.duration
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.sendText
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Equicord's ScheduledMessages. */
class ScheduledMessagesPlugin : Port() {
    override fun PluginScope.load() {
        val queue = saved("queue")
        action("schedule", "Send a message here later", {
            string("in", "How long, like 10m, 2h or 1d", required = true)
            string("text", "Message", required = true)
        }) { context ->
            val delay = duration(context.text("in"))
            if (delay == null) { dialogs.alert("Schedule", "Write the time like 10m, 2h or 1d."); return@action }
            val at = System.currentTimeMillis() + delay
            queue.edit { put("$at-${context.channel.channelId}", context.text("text")) }
            toast("Will send ${DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date(at))}")
        }
        action("scheduled", "Show or cancel scheduled messages") {
            listPage("Scheduled messages", "Tap one to cancel it", queue.keys().sorted().map { key ->
                val (at, channelId) = key.split("-").map(String::toLong)
                Entry("${DateFormat.getDateTimeInstance().format(Date(at))} · ${channelName(channelId)}\n${queue.text(key)}") {
                    queue.edit { remove(key) }
                    toast("Cancelled")
                    it.closePage()
                }
            })
        }
        every(10_000) {
            queue.keys().filter { it.substringBefore('-').toLong() <= System.currentTimeMillis() }.forEach { key ->
                val channelId = key.substringAfter('-').toLong()
                // After a restart, wait until the account's channels are there.
                if (channel(channelId) == null) return@forEach
                val text = queue.text(key).orEmpty()
                queue.edit { remove(key) }
                sendText(channelId, text)
            }
        }
    }
}
