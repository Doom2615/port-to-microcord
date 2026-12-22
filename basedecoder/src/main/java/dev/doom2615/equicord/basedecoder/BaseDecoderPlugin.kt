package dev.doom2615.equicord.basedecoder

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's BaseDecoder. */
class BaseDecoderPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu("decode", "Decode Base64", PluginContextMenuSurface.MESSAGE) { context ->
            val found = decodeBase64(loadedMessage(context.channelId, context.messageId)?.content.orEmpty())
            if (found.isEmpty()) scope.dialogs.alert("Decode Base64", "No Base64 text in this message.")
            else scope.showText("Decoded", found.joinToString("\n\n"))
        }
    }
}

private val CANDIDATE = Regex("[A-Za-z0-9+/]{8,}={0,2}")
private const val ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

/** The readable text hiding behind each Base64 run; binary and ordinary words are skipped. */
internal fun decodeBase64(content: String): List<String> = CANDIDATE.findAll(content).mapNotNull { match ->
    val data = match.value.trimEnd('=')
    if (data.length % 4 == 1) return@mapNotNull null
    var buffer = 0
    var bits = 0
    val bytes = java.io.ByteArrayOutputStream()
    for (char in data) {
        buffer = (buffer shl 6) or ALPHABET.indexOf(char)
        bits += 6
        if (bits >= 8) {
            bits -= 8
            bytes.write((buffer shr bits) and 0xFF)
        }
    }
    val text = bytes.toByteArray().toString(Charsets.UTF_8)
    text.takeIf { decoded -> decoded.all { it != '\uFFFD' && (!it.isISOControl() || it.isWhitespace()) } }
}.toList()
