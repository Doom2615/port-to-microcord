package dev.doom2615.equicord.iconviewer

import android.widget.ImageView
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.listPage
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's IconViewer (iamme). */
class IconViewerPlugin : Port() {
    override fun PluginScope.load() = action("icons", "Browse Microcord's icons") {
        val names = Class.forName("${applicationContext.packageName}.R\$drawable".takeIf(::exists) ?: "com.discord.R\$drawable").fields.map { it.name }.filter { it.startsWith("ic_") }.sorted()
        listPage("Icons", "${names.size} icons. Search by name.", names.map { name ->
            Entry(name) { page ->
                val id = page.resources.getIdentifier(name, "drawable", page.packageName)
                dialogs.page(name) { context -> ImageView(context).apply { setPadding(64, 64, 64, 64); adjustViewBounds = true; setImageResource(id) } }
            }
        })
    }
}

private fun exists(name: String) = runCatching { Class.forName(name) }.isSuccess
