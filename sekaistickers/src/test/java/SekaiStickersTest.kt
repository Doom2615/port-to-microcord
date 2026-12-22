import dev.doom2615.equicord.sekaistickers.Character
import dev.doom2615.equicord.sekaistickers.characters
import org.junit.Assert.assertEquals
import org.junit.Test

class SekaiStickersTest {
    @Test fun `reads characters`() {
        val json = """[{"id":"3","name":"Airi 01","character":"airi","img":"airi/Airi_01.png","color":"#FB8AAC","defaultText":{"text":"keep up","x":148,"y":58,"r":-2,"s":47}}]"""
        assertEquals(Character("Airi 01", "airi/Airi_01.png", "#FB8AAC", 148f, 58f, -2f, 47f), characters(json).single())
    }
}
