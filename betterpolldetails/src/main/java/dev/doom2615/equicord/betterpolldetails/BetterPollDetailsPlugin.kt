package dev.doom2615.equicord.betterpolldetails

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.messageText
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's BetterPollDetails. */
class BetterPollDetailsPlugin : Port() {
    override fun PluginScope.load() = messageText("poll", "Poll votes") { message ->
        val poll = loadedMessage(message.channelId, message.messageId)?.poll ?: return@messageText null
        val votes = poll.results?.answerCounts.orEmpty().associate { it.id to it.count }
        result(poll.answers.map { it.pollMedia.text.orEmpty() to (votes[it.answerId] ?: 0) })
    }
}

internal fun result(answers: List<Pair<String, Int>>): String {
    val all = answers.sumOf { it.second }
    return answers.joinToString("\n") { (text, votes) -> "$text: $votes (${if (all == 0) 0 else votes * 100 / all}%)" }
}
