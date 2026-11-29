package io.github.kotlinmania.maplit

import io.github.kotlinmania.btree.BTreeMap

/**
 * Create a [BTreeMap] from a list of key-value pairs.
 *
 * ## Example
 *
 * ```kotlin
 * import io.github.kotlinmania.maplit.btreemap
 *
 * val map = btreemap(
 *     "a" to 1,
 *     "b" to 2,
 * )
 * check(map["a"] == 1)
 * check(map["b"] == 2)
 * check(map["c"] == null)
 * ```
 */
public inline fun <reified K : Comparable<K>, reified V> btreemap(
    vararg entries: Pair<K, V>,
): BTreeMap<K, V> {
    val map = BTreeMap<K, V>()
    for ((key, value) in entries) {
        map.insert(key, value)
    }
    return map
}

/**
 * Create an ordered string-to-string map backed by [BTreeMap] key ordering.
 */
public fun btreemapOfStrings(
    keys: List<String>,
    values: List<String>,
): Map<String, String> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val tree = BTreeMap<String, String>()
    for (index in keys.indices) {
        tree.insert(keys[index], values[index])
    }
    val ordered = LinkedHashMap<String, String>(tree.size)
    for ((key, value) in tree.entries) {
        ordered[key] = value
    }
    return ordered
}

/**
 * Create an ordered string-to-int map backed by [BTreeMap] key ordering.
 */
public fun btreemapOfStringInts(
    keys: List<String>,
    values: List<Int>,
): Map<String, Int> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val tree = BTreeMap<String, Int>()
    for (index in keys.indices) {
        tree.insert(keys[index], values[index])
    }
    val ordered = LinkedHashMap<String, Int>(tree.size)
    for ((key, value) in tree.entries) {
        ordered[key] = value
    }
    return ordered
}

/**
 * Create an ordered int-to-string map backed by [BTreeMap] key ordering.
 */
public fun btreemapOfIntStrings(
    keys: List<Int>,
    values: List<String>,
): Map<Int, String> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val tree = BTreeMap<Int, String>()
    for (index in keys.indices) {
        tree.insert(keys[index], values[index])
    }
    val ordered = LinkedHashMap<Int, String>(tree.size)
    for ((key, value) in tree.entries) {
        ordered[key] = value
    }
    return ordered
}

/**
 * Create an ordered int-to-int map backed by [BTreeMap] key ordering.
 */
public fun btreemapOfInts(
    keys: List<Int>,
    values: List<Int>,
): Map<Int, Int> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val tree = BTreeMap<Int, Int>()
    for (index in keys.indices) {
        tree.insert(keys[index], values[index])
    }
    val ordered = LinkedHashMap<Int, Int>(tree.size)
    for ((key, value) in tree.entries) {
        ordered[key] = value
    }
    return ordered
}

/**
 * Return the sorted keys produced by inserting parallel string keys and int values into a [BTreeMap].
 */
public fun btreemapSortedKeys(
    keys: List<String>,
    values: List<Int>,
): List<String> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val tree = BTreeMap<String, Int>()
    for (index in keys.indices) {
        tree.insert(keys[index], values[index])
    }
    return tree.keys.toList()
}
