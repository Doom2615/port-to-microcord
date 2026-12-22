package dev.doom2615.equicord.fixfileextensions

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.uploads
import dev.mantikafasi.manticord.plugins.api.PluginScope

private val BETTER = mapOf("jfif" to "jpg", "jpe" to "jpg", "m4v" to "mp4", "ogv" to "webm", "tgz" to "tar.gz", "txtx" to "txt", "log" to "txt", "conf" to "txt")

/** Port of Equicord's FixFileExtensions (thororen). */
class FixFileExtensionsPlugin : Port() {
    override fun PluginScope.load() = uploads { _, name -> better(name) }
}

internal fun better(name: String): String = BETTER[name.substringAfterLast('.', "").lowercase()]?.let { "${name.substringBeforeLast('.')}.$it" } ?: name
