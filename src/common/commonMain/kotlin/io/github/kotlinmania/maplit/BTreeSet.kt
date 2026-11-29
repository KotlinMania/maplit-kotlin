package io.github.kotlinmania.maplit

import io.github.kotlinmania.btree.BTreeSet

/**
 * Create a [BTreeSet] from a list of elements.
 *
 * ## Example
 *
 * ```kotlin
 * import io.github.kotlinmania.maplit.btreeset
 *
 * val set = btreeset("a", "b")
 * check("a" in set)
 * check("b" in set)
 * check("c" !in set)
 * ```
 */
public inline fun <reified T : Comparable<T>> btreeset(
    vararg elements: T,
): BTreeSet<T> {
    val set = BTreeSet<T>()
    for (element in elements) {
        set.insert(element)
    }
    return set
}

/**
 * Create an ordered string set backed by [BTreeSet] element ordering.
 */
public fun btreesetOfStrings(elements: List<String>): Set<String> {
    val tree = BTreeSet<String>()
    for (element in elements) {
        tree.insert(element)
    }
    val ordered = LinkedHashSet<String>(tree.size)
    for (element in tree) {
        ordered.add(element)
    }
    return ordered
}

/**
 * Create an ordered int set backed by [BTreeSet] element ordering.
 */
public fun btreesetOfInts(elements: List<Int>): Set<Int> {
    val tree = BTreeSet<Int>()
    for (element in elements) {
        tree.insert(element)
    }
    val ordered = LinkedHashSet<Int>(tree.size)
    for (element in tree) {
        ordered.add(element)
    }
    return ordered
}

/**
 * Return the deduplicated, sorted string elements produced by [BTreeSet].
 */
public fun btreesetSortedStrings(elements: List<String>): List<String> {
    val tree = BTreeSet<String>()
    for (element in elements) {
        tree.insert(element)
    }
    return tree.toList()
}
