package dev.doom2615.equicord.replytimestamp

import android.widget.TextView
import com.discord.widgets.chat.list.entries.MessageEntry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.addMark
import dev.doom2615.equicord.child
import dev.doom2615.equicord.snowflakeTime
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.DateFormat
import java.util.Date

/** Port of Vencord's ReplyTimestamp (Kyuuhachi). */
class ReplyTimestampPlugin : Port() {
    override fun PluginScope.load() = rows("chat_list_recycler") { row, item ->
        if (item !is MessageEntry) return@rows
        val name = row.child("chat_list_adapter_item_text_decorator_reply_name") as? TextView ?: return@rows
        val replied = item.message.messageReference?.messageId ?: return@rows
        name.addMark("  " + DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date(snowflakeTime(replied))))
    }
}
