package dev.doom2615.equicord.noprofilethemes

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.profile
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's NoProfileThemes (TheKodeToad). */
class NoProfileThemesPlugin : Port() {
    override fun PluginScope.load() = StoreStream.getUserProfiles().observeUserProfiles().each { profiles ->
        profiles.values.filter { it.user.id != myId }.forEach { profile ->
            val metadata = profile.userProfile ?: return@forEach
            if (metadata.themeColors != null) {
                StoreStream.getUserProfiles().updateProfileMetadata(profile.user.id, metadata.copy(themeColors = null))
            }
        }
    }
}
