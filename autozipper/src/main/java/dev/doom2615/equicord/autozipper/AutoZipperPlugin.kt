package dev.doom2615.equicord.autozipper

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.doom2615.equicord.uploads
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

private const val TYPES = "types"

/** Port of Equicord's AutoZipper (SSnowly). */
class AutoZipperPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(TYPES, "File types", "Comma separated", default = "exe, bat, ps1, sh, apk")
    }

    override fun PluginScope.load() = uploads(change = { input, name, output ->
        ZipOutputStream(output).use { zip ->
            zip.putNextEntry(ZipEntry(name))
            input.copyTo(zip)
        }
    }) { _, name ->
        val types = parseList(settings.getString(TYPES, "exe, bat, ps1, sh, apk")).map { it.removePrefix(".").lowercase() }
        if (name.substringAfterLast('.', "").lowercase() in types) "$name.zip" else name
    }
}
