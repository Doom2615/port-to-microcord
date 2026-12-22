import dev.doom2615.equicord.copyemojimarkdown.emojis
import org.junit.Assert.assertEquals
import org.junit.Test

class CopyEmojiMarkdownTest {
    @Test fun `finds each emoji once`() =
        assertEquals(listOf("<:a:1>", "<a:b:2>"), emojis("x <:a:1> <a:b:2><:a:1> :c: <@3>"))
}
