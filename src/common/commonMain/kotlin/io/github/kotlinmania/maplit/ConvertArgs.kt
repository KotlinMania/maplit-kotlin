package io.github.kotlinmania.maplit

import io.github.kotlinmania.btree.BTreeMap
import io.github.kotlinmania.btree.BTreeSet
import io.github.kotlinmania.rustlang.core.convert.Into
import io.github.kotlinmania.rustlang.core.convert.identity

/**
 * Identity function used as the fallback conversion for [convertArgsHashmap] and its siblings.
 */
public fun <T> id(t: T): T = identity(t)

/**
 * Convert keys and values before inserting into a mutable hash map.
 *
 * ## Examples
 *
 * ```kotlin
 * val map1: MutableMap<String, String> = convertArgsHashmap(
 *     keys = String::toString,
 *     values = String::toString,
 *     "a" to "b",
 *     "c" to "d",
 * )
 *
 * val map2 = convertArgsHashmap(
 *     keys = { s: String -> s },
 *     "a" to 1,
 *     "c" to 2,
 * )
 *
 * val set = convertArgsBtreeset(
 *     keys = { s: String -> s.uppercase() },
 *     "a", "b", "c", "d", "a", "e", "f",
 * )
 * check(set.size == 6)
 * ```
 */
public inline fun <reified K, reified V, reified NK, reified NV> convertArgsHashmap(
    keys: (K) -> NK,
    values: (V) -> NV,
    vararg entries: Pair<K, V>,
): MutableMap<NK, NV> {
    val map = LinkedHashMap<NK, NV>(entries.size)
    for ((key, value) in entries) {
        map[keys(key)] = values(value)
    }
    return map
}

/**
 * Convert keys with [keys] and preserve values via [id] before inserting into a mutable hash map.
 */
public inline fun <reified K, reified V, reified NK> convertArgsHashmap(
    keys: (K) -> NK,
    vararg entries: Pair<K, V>,
): MutableMap<NK, V> {
    val map = LinkedHashMap<NK, V>(entries.size)
    for ((key, value) in entries) {
        map[keys(key)] = id(value)
    }
    return map
}

/**
 * Preserve keys via [id] and convert values with [values] before inserting into a mutable hash map.
 */
public inline fun <reified K, reified V, reified NV> convertArgsHashmapValues(
    values: (V) -> NV,
    vararg entries: Pair<K, V>,
): MutableMap<K, NV> {
    val map = LinkedHashMap<K, NV>(entries.size)
    for ((key, value) in entries) {
        map[id(key)] = values(value)
    }
    return map
}

/**
 * Convert both keys and values via [Into.into] before inserting into a mutable hash map.
 */
public inline fun <reified K : Into<NK>, reified V : Into<NV>, reified NK, reified NV> convertArgsHashmap(
    vararg entries: Pair<K, V>,
): MutableMap<NK, NV> {
    val map = LinkedHashMap<NK, NV>(entries.size)
    for ((key, value) in entries) {
        map[key.into()] = value.into()
    }
    return map
}

/**
 * Convert elements with [keys] before inserting into a mutable hash set.
 */
public inline fun <reified T, reified NT> convertArgsHashset(
    keys: (T) -> NT,
    vararg elements: T,
): MutableSet<NT> {
    val set = LinkedHashSet<NT>(elements.size)
    for (element in elements) {
        set.add(keys(element))
    }
    return set
}

/**
 * Convert elements with [keys] (accepting an ignored [values] converter) before inserting into a mutable hash set.
 */
public inline fun <reified T, reified V, reified NT, reified NV> convertArgsHashset(
    keys: (T) -> NT,
    values: (V) -> NV,
    vararg elements: T,
): MutableSet<NT> {
    val set = LinkedHashSet<NT>(elements.size)
    for (element in elements) {
        set.add(keys(element))
    }
    return set
}

/**
 * Convert elements via [Into.into] before inserting into a mutable hash set.
 */
public inline fun <reified T : Into<NT>, reified NT> convertArgsHashset(
    vararg elements: T,
): MutableSet<NT> {
    val set = LinkedHashSet<NT>(elements.size)
    for (element in elements) {
        set.add(element.into())
    }
    return set
}

/**
 * Convert keys and values before inserting into a [BTreeMap].
 */
public inline fun <reified K, reified V, reified NK : Comparable<NK>, reified NV> convertArgsBtreemap(
    keys: (K) -> NK,
    values: (V) -> NV,
    vararg entries: Pair<K, V>,
): BTreeMap<NK, NV> {
    val map = BTreeMap<NK, NV>()
    for ((key, value) in entries) {
        map.insert(keys(key), values(value))
    }
    return map
}

/**
 * Convert keys with [keys] and preserve values via [id] before inserting into a [BTreeMap].
 */
public inline fun <reified K, reified V, reified NK : Comparable<NK>> convertArgsBtreemap(
    keys: (K) -> NK,
    vararg entries: Pair<K, V>,
): BTreeMap<NK, V> {
    val map = BTreeMap<NK, V>()
    for ((key, value) in entries) {
        map.insert(keys(key), id(value))
    }
    return map
}

/**
 * Preserve keys via [id] and convert values with [values] before inserting into a [BTreeMap].
 */
public inline fun <reified K : Comparable<K>, reified V, reified NV> convertArgsBtreemapValues(
    values: (V) -> NV,
    vararg entries: Pair<K, V>,
): BTreeMap<K, NV> {
    val map = BTreeMap<K, NV>()
    for ((key, value) in entries) {
        map.insert(id(key), values(value))
    }
    return map
}

/**
 * Convert both keys and values via [Into.into] before inserting into a [BTreeMap].
 */
public inline fun <reified K : Into<NK>, reified V : Into<NV>, reified NK : Comparable<NK>, reified NV> convertArgsBtreemap(
    vararg entries: Pair<K, V>,
): BTreeMap<NK, NV> {
    val map = BTreeMap<NK, NV>()
    for ((key, value) in entries) {
        map.insert(key.into(), value.into())
    }
    return map
}

/**
 * Convert elements with [keys] before inserting into a [BTreeSet].
 */
public inline fun <reified T, reified NT : Comparable<NT>> convertArgsBtreeset(
    keys: (T) -> NT,
    vararg elements: T,
): BTreeSet<NT> {
    val set = BTreeSet<NT>()
    for (element in elements) {
        set.insert(keys(element))
    }
    return set
}

/**
 * Convert elements with [keys] (accepting an ignored [values] converter) before inserting into a [BTreeSet].
 */
public inline fun <reified T, reified V, reified NT : Comparable<NT>, reified NV> convertArgsBtreeset(
    keys: (T) -> NT,
    values: (V) -> NV,
    vararg elements: T,
): BTreeSet<NT> {
    val set = BTreeSet<NT>()
    for (element in elements) {
        set.insert(keys(element))
    }
    return set
}

/**
 * Convert elements via [Into.into] before inserting into a [BTreeSet].
 */
public inline fun <reified T : Into<NT>, reified NT : Comparable<NT>> convertArgsBtreeset(
    vararg elements: T,
): BTreeSet<NT> {
    val set = BTreeSet<NT>()
    for (element in elements) {
        set.insert(element.into())
    }
    return set
}

/**
 * Convert parallel string keys and string values into an immutable string-to-string map.
 */
public fun convertArgsHashmapStrings(
    keys: (String) -> String,
    values: (String) -> String,
    entryKeys: List<String>,
    entryValues: List<String>,
): Map<String, String> {
    require(entryKeys.size == entryValues.size) {
        "Key count (${entryKeys.size}) must match value count (${entryValues.size})"
    }
    val map = LinkedHashMap<String, String>(entryKeys.size)
    for (index in entryKeys.indices) {
        map[keys(entryKeys[index])] = values(entryValues[index])
    }
    return map
}

/**
 * Convert string elements with [keys] into an immutable string set.
 */
public fun convertArgsHashsetStrings(
    keys: (String) -> String,
    elements: List<String>,
): Set<String> {
    val set = LinkedHashSet<String>(elements.size)
    for (element in elements) {
        set.add(keys(element))
    }
    return set
}

/**
 * Convert string elements to int keys (such as string lengths) into an immutable int set.
 */
public fun convertArgsHashsetStringInts(
    keys: (String) -> Int,
    elements: List<String>,
): Set<Int> {
    val set = LinkedHashSet<Int>(elements.size)
    for (element in elements) {
        set.add(keys(element))
    }
    return set
}

/**
 * Convert parallel string keys and values into an ordered string-to-int map backed by [BTreeMap].
 */
public fun convertArgsBtreemapStringInts(
    keys: (String) -> String,
    values: (String) -> Int,
    entryKeys: List<String>,
    entryValues: List<String>,
): Map<String, Int> {
    require(entryKeys.size == entryValues.size) {
        "Key count (${entryKeys.size}) must match value count (${entryValues.size})"
    }
    val tree = BTreeMap<String, Int>()
    for (index in entryKeys.indices) {
        tree.insert(keys(entryKeys[index]), values(entryValues[index]))
    }
    val ordered = LinkedHashMap<String, Int>(tree.size)
    for ((key, value) in tree.entries) {
        ordered[key] = value
    }
    return ordered
}

/**
 * Convert string elements with [keys] into an ordered string set backed by [BTreeSet].
 */
public fun convertArgsBtreesetStrings(
    keys: (String) -> String,
    elements: List<String>,
): Set<String> {
    val tree = BTreeSet<String>()
    for (element in elements) {
        tree.insert(keys(element))
    }
    val ordered = LinkedHashSet<String>(tree.size)
    for (element in tree) {
        ordered.add(element)
    }
    return ordered
}
