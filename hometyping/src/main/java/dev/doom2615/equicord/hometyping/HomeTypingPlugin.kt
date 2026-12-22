package dev.doom2615.equicord.hometyping

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import com.discord.stores.StoreStream
import com.discord.widgets.guilds.list.GuildListItem
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.over
import dev.doom2615.equicord.px
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's HomeTyping (Samwich). */
class HomeTypingPlugin : Port() {
    override fun PluginScope.load() {
        var typing = false
        StoreStream.getUsersTyping().observeTypingChannelIds().each { ids -> typing = ids.any(::isDm) }
        rows("guild_list") { row, item ->
            if (item !is GuildListItem.FriendsItem) return@rows
            if (typing != (row.foreground is TypingMark)) row.over(if (typing) TypingMark(row.context.px(4).toFloat()) else null)
        }
    }
}

private class TypingMark(private val radius: Float) : ColorDrawable(0x99000000.toInt()) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }

    override fun draw(canvas: Canvas) {
        super.draw(canvas)
        for (dot in -1..1) canvas.drawCircle(bounds.exactCenterX() + dot * radius * 3, bounds.exactCenterY(), radius, paint)
    }
}
