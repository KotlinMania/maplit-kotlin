// port-lint: tests tests/tests.rs
package io.github.kotlinmania.maplit

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

public class Tests {
    @Test
    public fun testParse() {
        val m = hashmap<Int, Int>()
        m[1] = 1
        hashmap(1 to 1)
        hashmap(1 to 1)
        hashmap(1 + 1 to 1, 2 + 1 to 2)
        hashmap(1 + 1 to 1, 2 + 1 to 2)
        hashmap((1 + 2) to 1, (1 + 3) to (0 + 2))
        val firstMap = hashmap("a" to 1 + 2, "b" to 1 + 3)
        assertEquals(3, firstMap["a"])
        assertEquals(4, firstMap["b"])
        val secondMap = hashmap("a" to 1 + 2, "b" to 1 + 3)
        assertEquals(3, secondMap["a"])
        assertEquals(4, secondMap["b"])

        val s = hashset<Int>()
        s.add(1)
        hashset(1)
        hashset(1)
        hashset(1, 2)
        hashset(1, 2)
        hashset(1 + 1, 2 + 1)
        hashset(1 + 1, 2 + 1)
        hashset(1 + 1, 2 + 1)
    }

    @Test
    public fun hashset() {
        val mutableSet = hashset<Int>()
        assertTrue(mutableSet.isEmpty())
        mutableSet.add(2)
        val singleSet = hashset(1)
        assertEquals(1, singleSet.size)
        val pairSet = hashset(2, 3)
        assertEquals(2, pairSet.size)
        // Test that we can use many elements without hitting any recursion limit
        val largeSet = hashset(1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6)
        assertEquals(10, largeSet.size)
    }
}
