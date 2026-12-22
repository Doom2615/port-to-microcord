package dev.doom2615.equicord.talkinreverse

import dev.doom2615.equicord.composerToggle
import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's TalkInReverse (Tolgchu). */
class TalkInReversePlugin : ManticordPlugin {
    @Volatile internal var enabled = false

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        enabled = false
        scope.composerToggle("🔁", "Reverse", { enabled }) { enabled = !enabled }
        // StringBuilder keeps surrogate pairs together, so emoji survive.
        scope.interceptContent(SEND) { if (enabled) StringBuilder(it).reverse().toString() else it }
    }
}
