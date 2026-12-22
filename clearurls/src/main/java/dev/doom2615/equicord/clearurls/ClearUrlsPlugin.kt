package dev.doom2615.equicord.clearurls

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.EDIT
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLDecoder
import kotlin.concurrent.thread
import org.json.JSONArray
import org.json.JSONObject
import rx.Completable

private const val RULES_URL = "https://raw.githubusercontent.com/ClearURLs/Rules/master/data.min.json"

/** Port of Equicord's ClearURLs (adryd, thororen), using the ClearURLs project's rules. */
class ClearUrlsPlugin : ManticordPlugin {
    @Volatile internal var cleaner = UrlCleaner(emptyList())

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND, EDIT) { cleaner.clean(it) }
        val cache = File(scope.storage.filesDir, "rules.json")
        // Off the lifecycle so a slow network cannot time the start out.
        thread(name = "clearurls-rules") {
            runCatching { cleaner = UrlCleaner.parse(cache.readText()) }
            runCatching {
                val connection = URL(RULES_URL).openConnection() as HttpURLConnection
                connection.connectTimeout = 10_000
                connection.readTimeout = 15_000
                val json = connection.inputStream.bufferedReader().use { it.readText() }
                cleaner = UrlCleaner.parse(json) // parse before caching, so a bad download is not kept
                cache.writeText(json)
            }
        }
    }
}

internal class Provider(
    val url: Regex,
    val params: List<Regex>,
    val rawRules: List<Regex>,
    val exceptions: List<Regex>,
)

internal class UrlCleaner(private val providers: List<Provider>) {
    fun clean(content: String) =
        if ("http" !in content) content else LINK.replace(content) { cleanUrl(it.value) }

    private fun cleanUrl(original: String): String {
        if ('?' !in original) return original
        var url = original
        for (provider in providers) {
            if (!provider.url.containsMatchIn(url) || provider.exceptions.any { it.containsMatchIn(url) }) continue
            url = stripParams(url, provider.params)
            for (rule in provider.rawRules) url = rule.replaceFirst(url, "")
        }
        return url
    }

    /** Filters the query as text, so the parameters that stay keep their exact encoding. */
    private fun stripParams(url: String, rules: List<Regex>): String {
        val hash = url.indexOf('#').let { if (it < 0) url.length else it }
        val start = url.indexOf('?')
        if (start < 0 || start > hash) return url
        val query = url.substring(start + 1, hash).split('&')
        val kept = query.filterNot { pair ->
            val name = pair.substringBefore('=')
            val decoded = runCatching { URLDecoder.decode(name, "UTF-8") }.getOrDefault(name)
            rules.any { it.matches(decoded) }
        }
        if (kept.size == query.size) return url
        val rebuilt = if (kept.isEmpty()) "" else kept.joinToString("&", prefix = "?")
        return url.substring(0, start) + rebuilt + url.substring(hash)
    }

    companion object {
        private val LINK = Regex("https?://[^\\s<]+[^<.,:;\"'>)|\\]\\s]")

        fun parse(json: String): UrlCleaner {
            val providers = JSONObject(json).getJSONObject("providers")
            return UrlCleaner(providers.keys().asSequence().mapNotNull { name ->
                val provider = providers.getJSONObject(name)
                val url = regex(provider.optString("urlPattern")) ?: return@mapNotNull null
                Provider(
                    url,
                    regexes(provider.optJSONArray("rules")),
                    regexes(provider.optJSONArray("rawRules")),
                    regexes(provider.optJSONArray("exceptions")),
                )
            }.toList())
        }

        /** Null for a pattern Android's regex engine rejects, which only drops that rule. */
        private fun regex(pattern: String) =
            if (pattern.isEmpty()) null else runCatching { Regex(pattern, RegexOption.IGNORE_CASE) }.getOrNull()

        private fun regexes(array: JSONArray?) =
            if (array == null) emptyList() else (0 until array.length()).mapNotNull { regex(array.getString(it)) }
    }
}
