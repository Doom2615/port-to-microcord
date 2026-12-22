package dev.doom2615.equicord.fileupload

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.download
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.request
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

private const val URL_KEY = "url"
private const val FIELD = "field"
private const val HEADER = "header"
private const val TOKEN = "token"

/** Port of Equicord's FileUpload. */
class FileUploadPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(URL_KEY, "Upload address", "For Zipline: https://your-host/api/upload")
        text(FIELD, "Form field", default = "file")
        text(HEADER, "Login header", default = "Authorization")
        text(TOKEN, "Login token", "Kept in this plugin's settings")
    }

    override fun PluginScope.load() = menu("upload", "Upload To My Host", MESSAGE, visible = {
        !loadedMessage(it.channelId, it.messageId)?.attachments.isNullOrEmpty()
    }) { context ->
        val files = loadedMessage(context.channelId, context.messageId)?.attachments.orEmpty()
        val address = settings.getString(URL_KEY)
        // The token goes with the request, so it must not travel unprotected.
        if (!address.startsWith("https://")) { dialogs.alert("Upload", "Set an https:// upload address in the plugin's settings."); return@menu }
        background("Upload") {
            val links = files.map { file ->
                val body = MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart(settings.getString(FIELD, "file"), file.filename, download(file.url, 50 * 1024 * 1024).toRequestBody()).build()
                val request = Request.Builder().url(address).post(body)
                settings.getString(TOKEN).takeIf(String::isNotEmpty)?.let { request.header(settings.getString(HEADER, "Authorization"), it) }
                OkHttpClient().newCall(request.build()).execute().use { answer ->
                    check(answer.isSuccessful) { "The host answered HTTP ${answer.code}" }
                    checkNotNull(link(answer.body.string())) { "The host sent no link back" }
                }
            }
            onMain { applicationContext.copyToClipboard(links.joinToString("\n")) }
            toast("Uploaded. The links are copied.")
        }
    }
}

/** The first link in the answer, whatever the host calls it. */
internal fun link(answer: String): String? = Regex("https?://[^\\s\"'<>\\\\]+").find(answer.replace("\\/", "/"))?.value
