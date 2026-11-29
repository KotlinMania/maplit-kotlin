package io.github.kotlinmania.maplit

import io.github.kotlinmania.btree.BTreeMap
import io.github.kotlinmania.btree.BTreeSet
import io.github.kotlinmania.rustlang.core.convert.Into
import io.github.kotlinmania.rustlang.core.str.len
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

private data class ByteSliceToken(
    val text: String,
) : Into<String> {
    override fun into(): String = text.uppercase()
}

private data class ComparableBytes(
    val bytes: List<UByte>,
) : Comparable<ComparableBytes> {
    override fun compareTo(other: ComparableBytes): Int {
        val minLen = minOf(bytes.size, other.bytes.size)
        for (index in 0 until minLen) {
            val cmp = bytes[index].compareTo(other.bytes[index])
            if (cmp != 0) return cmp
        }
        return bytes.size.compareTo(other.bytes.size)
    }
}

public class BTreeMapTest {
    @Test
    public fun testBtreemap() {
        val names =
            btreemap(
                1 to "one",
                2 to "two",
            )
        assertEquals(2, names.size)
        assertEquals("one", names[1])
        assertEquals("two", names[2])
        assertNull(names[3])

        val empty: BTreeMap<Int, Int> = btreemap()
        assertEquals(0, empty.size)

        val nestedCompiles =
            btreemap(
                1 to btreemap(0 to 1 + 2),
                2 to btreemap(1 to 1),
            )
        assertEquals(2, nestedCompiles.size)
        assertEquals(3, nestedCompiles[1]?.get(0))
    }

    @Test
    public fun testBtreesetAndConvertArgs() {
        val set = btreeset("b", "a", "c", "a")
        assertEquals(3, set.size)
        assertTrue("a" in set)
        assertTrue("b" in set)
        assertTrue("d" !in set)
        assertEquals(listOf("a", "b", "c"), set.toList())

        val convertedSet: BTreeSet<ComparableBytes> =
            convertArgsBtreeset(
                keys = { s: String -> ComparableBytes(s.encodeToByteArray().map { it.toUByte() }) },
                "a",
                "b",
                "c",
                "d",
                "a",
                "e",
                "f",
            )
        assertEquals(6, convertedSet.size)

        val intoSet: BTreeSet<String> =
            convertArgsBtreeset(
                ByteSliceToken("c"),
                ByteSliceToken("a"),
                ByteSliceToken("b"),
                ByteSliceToken("a"),
            )
        assertEquals(listOf("A", "B", "C"), intoSet.toList())

        val convertedTree: BTreeMap<String, Int> =
            convertArgsBtreemap(
                keys = { s: String -> s.uppercase() },
                "b" to 2,
                "a" to 1,
            )
        assertEquals(listOf("A", "B"), convertedTree.keys.toList())

        val valuesConvertedTree: BTreeMap<String, Int> =
            convertArgsBtreemapValues(
                values = String::len,
                "z" to "three",
                "a" to "one",
            )
        assertEquals(listOf("a", "z"), valuesConvertedTree.keys.toList())
        assertEquals(3, valuesConvertedTree["a"])
        assertEquals(5, valuesConvertedTree["z"])
    }

    @Test
    public fun testSwiftExportConcreteBTreeHelpers() {
        assertEquals(
            mapOf("a" to "1", "b" to "2"),
            btreemapOfStrings(listOf("b", "a"), listOf("2", "1")),
        )
        assertEquals(
            mapOf("alpha" to 1, "beta" to 2),
            btreemapOfStringInts(listOf("beta", "alpha"), listOf(2, 1)),
        )
        assertEquals(
            mapOf(1 to "one", 2 to "two"),
            btreemapOfIntStrings(listOf(2, 1), listOf("two", "one")),
        )
        assertEquals(
            mapOf(10 to 100, 20 to 200),
            btreemapOfInts(listOf(20, 10), listOf(200, 100)),
        )
        assertEquals(
            listOf("alpha", "beta", "delta", "gamma"),
            btreemapSortedKeys(listOf("gamma", "alpha", "delta", "beta"), listOf(3, 1, 4, 2)),
        )
        assertEquals(
            setOf("a", "b", "c"),
            btreesetOfStrings(listOf("c", "a", "b", "a")),
        )
        assertEquals(
            setOf(1, 2, 3),
            btreesetOfInts(listOf(3, 1, 2, 1)),
        )
        assertEquals(
            listOf("a", "b", "c", "d", "e", "f"),
            btreesetSortedStrings(listOf("f", "b", "a", "d", "a", "e", "c")),
        )
        assertEquals(
            mapOf("A" to 3, "B" to 4),
            convertArgsBtreemapStringInts(
                keys = { it.uppercase() },
                values = String::len,
                entryKeys = listOf("b", "a"),
                entryValues = listOf("four", "one"),
            ),
        )
        assertEquals(
            setOf("A", "B", "C"),
            convertArgsBtreesetStrings(
                keys = { it.uppercase() },
                elements = listOf("c", "a", "b", "a"),
            ),
        )
    }
}
