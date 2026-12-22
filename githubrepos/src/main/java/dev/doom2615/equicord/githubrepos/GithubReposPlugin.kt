package dev.doom2615.equicord.githubrepos

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.http
import dev.doom2615.equicord.length
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.openUrl
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.net.URLEncoder
import org.json.JSONArray

/** Port of Equicord's GithubRepos (talhakf). */
class GithubReposPlugin : Port() {
    override fun PluginScope.load() = menu("repos", "View GitHub Repositories", USER, visible = { github(it.userId) != null }) { context ->
        val name = github(context.userId) ?: return@menu
        background("GitHub") {
            val repos = repositories(http("https://api.github.com/users/${URLEncoder.encode(name, "UTF-8")}/repos?per_page=100&sort=pushed"))
            onMain { listPage(name, "${repos.size} repositories, most stars first", repos.map { (text, url) -> Entry(text) { it.openUrl(url) } }) }
        }
    }
}

private fun github(userId: Long?) = profile(userId)?.connectedAccounts?.firstOrNull { it.type == "github" }?.name

internal fun repositories(json: String): List<Pair<String, String>> {
    val list = JSONArray(json)
    return (0 until list.length()).map(list::getJSONObject).filterNot { it.optBoolean("fork") }
        .sortedByDescending { it.optInt("stargazers_count") }
        .map { repo ->
            val about = listOf("description", "language").map { repo.optString(it) }.filter { it.isNotEmpty() && it != "null" }
            "${repo.getString("name")}  ★${repo.optInt("stargazers_count")}\n${about.joinToString(" · ")}".trim() to repo.getString("html_url")
        }
}
