package events.boudicca.eventcollector.collectors

import org.jsoup.parser.Parser
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class LinzTermineCollectorTest {
    private val collector = LinzTermineCollector()

    @Test
    fun `uses the first tag and falls back to the root id only when tags are absent or empty`() {
        assertEquals(201 to "Museen", tag("""<event roottag="2"><tags><tag id="201">Museen</tag><tag id="202">Kunst</tag></tags></event>"""))
        assertEquals(2 to "2", tag("""<event roottag="2"/>"""))
        assertEquals(3 to "3", tag("""<event roottag="3"><tags/></event>"""))
        assertNull(tag("<event/>"))
        assertNull(tag("""<event roottag="invalid"/>"""))
    }

    private fun tag(xml: String) = collector.findTag(Parser.xmlParser().parseInput(xml, "").child(0))
}
