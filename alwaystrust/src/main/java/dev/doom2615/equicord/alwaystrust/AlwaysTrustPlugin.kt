package dev.doom2615.equicord.alwaystrust

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.decorate
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's AlwaysTrust (zt). */
class AlwaysTrustPlugin : Port() {
    override fun PluginScope.load() {
        val seen = HashSet<String>()
        decorate { _, message ->
            LINK.findAll(message.content).map { it.value }.filter { seen.add(it.substringAfter("//").substringBefore('/')) }
                .forEach(StoreStream.getMaskedLinks()::trustDomain)
        }
    }
}

private val LINK = Regex("https?://[^\\s<>)\\]]+")
