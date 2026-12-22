package dev.doom2615.equicord.cleanchannelname

import android.widget.TextView
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.child
import dev.doom2615.equicord.show
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.text.Normalizer

/** Port of Equicord's CleanChannelName (AutumnVN). */
class CleanChannelNamePlugin : Port() {
    override fun PluginScope.load() = rows("channels_list") { row, _ ->
        val name = NAMES.firstNotNullOfOrNull { row.child(it) } as? TextView ?: return@rows
        name.show(clean(name.text.toString()))
    }
}

private val NAMES = listOf("channels_item_channel_name", "channels_item_voice_channel_name", "channels_item_category_name")

/** Styled letters become plain ones; a name with nothing else in it stays as it is. */
internal fun clean(name: String): String = Normalizer.normalize(name, Normalizer.Form.NFKC)
    .replace(Regex("[^\\p{L}\\p{N}\\p{M} _'&:/.,!?+#-]"), "").replace(Regex("^[\\s_.:-]+|[\\s_.:-]+$"), "").ifEmpty { name }
