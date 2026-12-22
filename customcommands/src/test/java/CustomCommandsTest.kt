import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.customcommands.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CustomCommandsTest {
    @Test fun fillsTemplates() {
        assertEquals("hi bo, bye all", fill("hi {{who}}, bye {{rest=all}}", mapOf("who" to "bo")))
        val scope = FakeScope().apply {
            settings["name1"] = "greet"
            settings["message1"] = "hi {{who}}"
            settings["name2"] = "Bad Name"
            settings["message2"] = "x"
        }.start(CustomCommandsPlugin())
        assertEquals("greet", scope.commands.single().name)
    }
}
