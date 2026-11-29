package io.github.kotlinmania.maplit

import io.github.kotlinmania.rustlang.core.convert.Into
import io.github.kotlinmania.rustlang.core.str.len
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

private data class StringToken(
    val raw: String,
) : Into<String> {
    override fun into(): String = raw
}

private data class IntToken(
    val raw: Int,
) : Into<Int> {
    override fun into(): Int = raw
}

public class HashMapTest {
    @Test
    public fun testHashmap() {
        val names =
            hashmap(
                1 to "one",
                2 to "two",
            )
        assertEquals(2, names.size)
        assertEquals("one", names[1])
        assertEquals("two", names[2])
        assertNull(names[3])

        val empty: MutableMap<Int, Int> = hashmap()
        assertEquals(0, empty.size)

        val nestedCompiles =
            hashmap(
                1 to hashmap(0 to 1 + 2),
                2 to hashmap(1 to 1),
            )
        assertEquals(2, nestedCompiles.size)
        assertEquals(3, nestedCompiles[1]?.get(0))

        val keysConverted: MutableMap<String, Int> =
            convertArgsHashmap(
                keys = String::toString,
                "one" to 1,
                "two" to 2,
            )
        assertEquals(2, keysConverted.size)
        assertEquals(1, keysConverted["one"])

        val keysAndExplicitId: MutableMap<String, Int> =
            convertArgsHashmap(
                keys = String::toString,
                values = ::id,
                "one" to 1,
                "two" to 2,
            )
        assertEquals(2, keysAndExplicitId.size)
        assertEquals(2, keysAndExplicitId["two"])

        val valuesOnlyConverted: MutableMap<String, Int> =
            convertArgsHashmapValues(
                values = { v: String -> v.len() },
                "alpha" to "one",
                "beta" to "three",
            )
        assertEquals(3, valuesOnlyConverted["alpha"])
        assertEquals(5, valuesOnlyConverted["beta"])

        val intoMap: MutableMap<String, Int> =
            convertArgsHashmap(
                StringToken("one") to IntToken(1),
                StringToken("two") to IntToken(2),
            )
        assertEquals(1, intoMap["one"])
        assertEquals(2, intoMap["two"])

        val intoNames: MutableSet<String> =
            convertArgsHashset(
                StringToken("one"),
                StringToken("two"),
            )
        assertTrue(intoNames.contains("one"))
        assertTrue(intoNames.contains("two"))

        val lengths: MutableSet<Int> =
            convertArgsHashset(
                keys = String::len,
                "one",
                "two",
            )
        assertEquals(1, lengths.size)
        assertTrue(lengths.contains(3))

        val noTrailing: MutableSet<Int> =
            convertArgsHashset(
                keys = String::len,
                values = { value: Int -> id(value) },
                "one",
                "two",
            )
        assertEquals(1, noTrailing.size)
    }

    @Test
    public fun testSwiftExportConcreteHashHelpers() {
        val strMap = hashmapOfStrings(listOf("a", "b", "a"), listOf("1", "2", "3"))
        assertEquals(2, strMap.size)
        assertEquals("3", strMap["a"])
        assertEquals("2", strMap["b"])

        val strIntMap = hashmapOfStringInts(listOf("x", "y"), listOf(10, 20))
        assertEquals(10, strIntMap["x"])
        assertEquals(20, strIntMap["y"])

        val intStrMap = hashmapOfIntStrings(listOf(1, 2), listOf("one", "two"))
        assertEquals("one", intStrMap[1])
        assertEquals("two", intStrMap[2])

        val intMap = hashmapOfInts(listOf(3, 4), listOf(30, 40))
        assertEquals(30, intMap[3])
        assertEquals(40, intMap[4])

        assertEquals(setOf("a", "b"), hashsetOfStrings(listOf("a", "b", "a")))
        assertEquals(setOf(1, 2, 3), hashsetOfInts(listOf(1, 2, 2, 3)))

        val convertedMap =
            convertArgsHashmapStrings(
                keys = { it.uppercase() },
                values = { "v:$it" },
                entryKeys = listOf("a", "b"),
                entryValues = listOf("1", "2"),
            )
        assertEquals(mapOf("A" to "v:1", "B" to "v:2"), convertedMap)

        val convertedSet = convertArgsHashsetStrings(keys = { it.uppercase() }, elements = listOf("a", "b", "a"))
        assertEquals(setOf("A", "B"), convertedSet)

        val lengthSet = convertArgsHashsetStringInts(keys = String::len, elements = listOf("one", "two", "four"))
        assertEquals(setOf(3, 4), lengthSet)

        val entry = StringIntEntry("alpha", 7)
        assertSame(entry, id(entry))
        assertEquals(StringIntEntry("alpha", 7), entry)
    }
}
