package base.boudicca.enricherutils

import org.json.JSONArray
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MusicBrainzImporterTest {
    @Test
    fun mapGenreSelectsHighestCountAndBreaksTiesAlphabetically() {
        val genres =
            JSONArray(
                """
                [
                    {"name": "ambient", "count": 1},
                    {"name": "rock", "count": 3},
                    {"name": "jazz", "count": 3}
                ]
                """.trimIndent(),
            )

        assertEquals("jazz", mapGenre(genres))
    }
}
