package io.github.kotlinmania.maplit

/**
 * Create a mutable hash set from a list of elements with pre-sized capacity.
 *
 * ## Example
 *
 * ```kotlin
 * import io.github.kotlinmania.maplit.hashset
 *
 * val set = hashset("a", "b")
 * check("a" in set)
 * check("b" in set)
 * check("c" !in set)
 * ```
 */
public inline fun <reified T> hashset(
    vararg elements: T,
): MutableSet<T> {
    val set = LinkedHashSet<T>(elements.size)
    for (element in elements) {
        set.add(element)
    }
    return set
}

/**
 * Create an immutable string set from a list of elements.
 */
public fun hashsetOfStrings(elements: List<String>): Set<String> {
    val set = LinkedHashSet<String>(elements.size)
    for (element in elements) {
        set.add(element)
    }
    return set
}

/**
 * Create an immutable int set from a list of elements.
 */
public fun hashsetOfInts(elements: List<Int>): Set<Int> {
    val set = LinkedHashSet<Int>(elements.size)
    for (element in elements) {
        set.add(element)
    }
    return set
}
