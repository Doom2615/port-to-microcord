package dev.doom2615.equicord.triviaai

import android.net.Uri
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.http
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import org.json.JSONArray
import org.json.JSONObject

private const val URL_KEY = "url"
private const val MODEL = "model"
private const val KEY = "key"

/** Port of Equicord's TriviaAI. */
class TriviaAiPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(URL_KEY, "Service address", "Ends in /chat/completions", default = "https://openrouter.ai/api/v1/chat/completions")
        text(MODEL, "Model name")
        text(KEY, "API key")
    }

    override fun PluginScope.load() = menu("ask", "Ask AI For The Answer", MESSAGE, visible = {
        !loadedMessage(it.channelId, it.messageId)?.content.isNullOrBlank()
    }) { context ->
        val question = loadedMessage(context.channelId, context.messageId)?.content ?: return@menu
        val address = settings.getString(URL_KEY, "https://openrouter.ai/api/v1/chat/completions")
        if (!address.startsWith("https://") || settings.getString(KEY).isEmpty() || settings.getString(MODEL).isEmpty()) {
            dialogs.alert("AI", "Set the address, model and key in the plugin's settings first.")
            return@menu
        }
        // The message leaves the phone, so ask every time.
        dialogs.confirm("Ask AI?", "This sends the message to ${Uri.parse(address).host}.", "Ask") {
            background("AI") {
                val body = JSONObject().put("model", settings.getString(MODEL)).put("messages", JSONArray()
                    .put(JSONObject().put("role", "system").put("content", "Answer the question in one short sentence."))
                    .put(JSONObject().put("role", "user").put("content", question)))
                val answer = JSONObject(http(address, body.toString(), mapOf("Authorization" to "Bearer ${settings.getString(KEY)}")))
                showText("Answer", answer.getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content"))
            }
        }
    }
}
