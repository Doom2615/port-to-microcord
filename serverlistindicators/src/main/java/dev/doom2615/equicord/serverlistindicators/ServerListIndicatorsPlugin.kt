package dev.doom2615.equicord.serverlistindicators

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import com.discord.api.presence.ClientStatus
import com.discord.models.domain.ModelUserRelationship
import com.discord.stores.StoreStream
import com.discord.widgets.guilds.list.GuildListItem
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.over
import dev.doom2615.equicord.px
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's ServerListIndicators (dzshn). */
class ServerListIndicatorsPlugin : Port() {
    override fun PluginScope.load() {
        fun summary(): String {
            val presences = StoreStream.getPresences().getPresences()
            val friends = StoreStream.getUserRelationships().getRelationships().filterValues { it == ModelUserRelationship.TYPE_FRIEND }.keys
            val online = friends.count { id -> presences[id]?.status.let { it != null && it != ClientStatus.OFFLINE && it != ClientStatus.INVISIBLE } }
            return "$online online\n${StoreStream.getGuilds().getGuilds().size} servers"
        }
        var text = ""
        every(5_000) { text = summary() }
        rows("guild_list") { row, item ->
            if (item !is GuildListItem.FriendsItem) return@rows
            val current = row.foreground as? Label
            if (current?.text != text && text.isNotEmpty()) row.over(Label(text, applicationContext.px(9).toFloat()))
        }
    }
}

/** Small text along the bottom of a view. */
private class Label(val text: String, size: Float) : ColorDrawable(Color.TRANSPARENT) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = size
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
        setShadowLayer(size / 3, 0f, 0f, Color.BLACK)
    }

    override fun draw(canvas: Canvas) {
        val lines = text.split("\n")
        lines.forEachIndexed { index, line ->
            canvas.drawText(line, bounds.exactCenterX(), bounds.bottom - (lines.size - 1 - index) * paint.textSize - 2, paint)
        }
    }
}
