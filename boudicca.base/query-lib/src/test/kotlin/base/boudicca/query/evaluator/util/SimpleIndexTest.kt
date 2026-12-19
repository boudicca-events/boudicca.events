package base.boudicca.query.evaluator.util

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SimpleIndexTest {
    @Test
    fun createEmptyIndex() {
        createIndex(listOf())
    }

    @Test
    fun searchOneElement() {
        val index = createIndex(listOf("a"))

        assertEquals(bitsetOf(0), index.search { it.compareTo("a") })
    }

    @Test
    fun searchOneElementInTwo() {
        val index = createIndex(listOf("b", "a"))

        assertEquals(bitsetOf(1), index.search { it.compareTo("a") })
    }

    @Test
    fun searchTwoElements() {
        val index = createIndex(listOf("b", "a", "aa", "a", "asd", "c"))

        assertEquals(bitsetOf(1, 3), index.search { it.compareTo("a") })
    }

    @Test
    fun searchNullableIndex() {
        val index =
            SimpleIndex.create(listOf("c", null, "b", "a", null, null, null), nullsFirst<String>())

        assertEquals(bitsetOf(3), index.search { it?.compareTo("a") ?: -1 })
    }

    @Test
    fun searchExcludesNullEntries() {
        val index = SimpleIndex.create(listOf(null, "b", null, "a"), nullsFirst<String>())

        assertEquals(bitsetOf(1, 3), index.search { 0 })
    }

    @Test
    fun searchAllNullIndexReturnsNoMatches() {
        val index = SimpleIndex.create(listOf(null, null), nullsFirst<String>())

        assertEquals(bitsetOf(), index.search { 0 })
    }

    @Test
    fun searchPreservesDuplicatePositionsAcrossNulls() {
        val index = SimpleIndex.create(listOf("c", "b", null, "a", null, "b"), nullsFirst<String>())

        assertEquals(bitsetOf(1, 5), index.search { it?.compareTo("b") ?: -1 })
    }

    private fun createIndex(list: List<String>): SimpleIndex<String> = SimpleIndex.create(list, Comparator.naturalOrder())
}
