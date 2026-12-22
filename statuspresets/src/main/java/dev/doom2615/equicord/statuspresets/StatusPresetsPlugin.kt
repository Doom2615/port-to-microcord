package dev.doom2615.equicord.statuspresets

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.setCustomStatus
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's StatusPresets (iamme). */
class StatusPresetsPlugin : Port() {
    override fun PluginScope.load() {
        val presets = saved("presets")
        action("statuspreset", "Pick a saved status, or save a new one", {
            string("save", "Text to save as a preset")
            string("remove", "Preset to delete")
        }) { context ->
            val save = context.text("save")
            val remove = context.text("remove")
            when {
                save.isNotEmpty() -> { presets.edit { put(save, "") }; toast("Saved") }
                remove.isNotEmpty() -> { presets.edit { remove(remove) }; toast("Removed") }
                else -> listPage("Status presets", "Tap one to set it", presets.keys().map { text ->
                    Entry(text) {
                        setCustomStatus(text, null)
                        it.closePage()
                    }
                })
            }
        }
    }
}
