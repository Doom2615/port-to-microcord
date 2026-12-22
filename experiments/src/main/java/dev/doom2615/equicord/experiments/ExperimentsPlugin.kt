package dev.doom2615.equicord.experiments

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's Experiments (Megu, Ven, Nickyux, BanTheNons, Nuckyz). */
class ExperimentsPlugin : Port() {
    override fun PluginScope.load() {
        action("experiment", "Set or clear an experiment", {
            string("name", "Experiment name, like 2024-01_example", required = true)
            integer("bucket", "Bucket number; leave empty to clear")
        }) { context ->
            val name = context.text("name")
            val bucket = context.text("bucket").toIntOrNull()
            if (bucket == null) StoreStream.getExperiments().clearOverride(name) else StoreStream.getExperiments().setOverride(name, bucket)
            toast(if (bucket == null) "Cleared $name" else "$name is now $bucket. Restart to be sure it applies.")
        }
        action("experiments", "Show the experiments you changed") {
            StoreStream.getExperiments().observeOverrides().take(1).each { overrides ->
                listPage("Changed experiments", "", overrides.map { (name, bucket) -> Entry("$name = $bucket") })
            }
        }
    }
}
