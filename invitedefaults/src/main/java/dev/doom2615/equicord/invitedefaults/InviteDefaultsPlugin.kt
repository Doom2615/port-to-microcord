package dev.doom2615.equicord.invitedefaults

import com.discord.models.domain.ModelInvite
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val AGE = "age"
private const val USES = "uses"
private const val TEMPORARY = "temporary"

/** Port of Equicord's InviteDefaults (caverock). */
class InviteDefaultsPlugin : Port() {
    override val settingsSchema = pluginSettings {
        choice(AGE, "Ends after", "604800", listOf("0" to "Never", "1800" to "30 minutes", "3600" to "1 hour", "21600" to "6 hours", "43200" to "12 hours", "86400" to "1 day", "604800" to "7 days"))
        choice(USES, "Uses", "0", listOf("0" to "No limit", "1" to "1", "10" to "10", "100" to "100"))
        toggle(TEMPORARY, "Temporary membership")
    }

    override fun PluginScope.load() {
        fun apply() = StoreStream.getInviteSettings().setInviteSettings(ModelInvite.Settings(
            settings.getString(AGE, "604800").toInt(), settings.getString(USES, "0").toInt(), settings.getBoolean(TEMPORARY),
        ))
        apply()
        settings.observeChanges().each { apply() }
    }
}
