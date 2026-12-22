package dev.doom2615.equicord.fakeprofilethemes

import android.graphics.Color
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's FakeProfileThemes (Alyxia, Remty). */
class FakeProfileThemesPlugin : Port() {
    override fun PluginScope.load() {
        StoreStream.getUserProfiles().observeUserProfiles().each { profiles ->
            profiles.values.forEach { profile ->
                val metadata = profile.userProfile ?: return@forEach
                val colors = decode(metadata.bio.orEmpty()) ?: return@forEach
                if (metadata.themeColors != colors) {
                    StoreStream.getUserProfiles().updateProfileMetadata(profile.user.id, metadata.copy(themeColors = colors))
                }
            }
        }
        action("3y3", "Copy hidden colors for your bio", {
            string("primary", "Like #ff8800", required = true)
            string("accent", "Like #0088ff", required = true)
        }) { context ->
            val colors = listOf("primary", "accent").map { runCatching { Color.parseColor(context.text(it)) and 0xFFFFFF }.getOrNull() }
            if (null in colors) toast("Write the colors like #ff8800") else {
                applicationContext.copyToClipboard(encode(colors[0]!!, colors[1]!!))
                toast("Copied. Paste it at the end of your bio.")
            }
        }
    }
}

/** Equicord's format: the text "[#rrggbb,#rrggbb]" moved into Unicode's invisible tag characters. */
internal fun encode(primary: Int, accent: Int): String =
    " " + "[#%06x,#%06x]".format(primary, accent).map { String(Character.toChars(it.code + 0xE0000)) }.joinToString("")

internal fun decode(bio: String): List<Int>? {
    val text = StringBuilder()
    var index = 0
    while (index < bio.length) {
        val point = bio.codePointAt(index)
        if (point in 0xE0000..0xE007F) text.append((point - 0xE0000).toChar())
        index += Character.charCount(point)
    }
    val colors = Regex("\\[#([0-9a-f]{1,6}),#([0-9a-f]{1,6})]", RegexOption.IGNORE_CASE).find(text) ?: return null
    return colors.groupValues.drop(1).map { it.toInt(16) }
}
