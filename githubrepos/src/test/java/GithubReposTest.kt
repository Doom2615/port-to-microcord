import dev.doom2615.equicord.githubrepos.repositories
import org.junit.Assert.assertEquals
import org.junit.Test

class GithubReposTest {
    @Test fun `puts popular ones first and drops forks`() {
        val json = """[{"name":"a","html_url":"u1","stargazers_count":1},{"name":"b","html_url":"u2","stargazers_count":9,"language":"Kotlin"},
            {"name":"c","html_url":"u3","fork":true}]"""
        assertEquals(listOf("b  ★9\nKotlin" to "u2", "a  ★1" to "u1"), repositories(json))
    }
}
