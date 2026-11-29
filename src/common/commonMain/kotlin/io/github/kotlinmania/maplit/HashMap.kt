package io.github.kotlinmania.maplit

/**
 * Concrete string-to-integer key-value pair bridged across Kotlin and Swift consumers.
 */
public class StringIntEntry(
    public val key: String,
    public val value: Int,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is StringIntEntry) return false
        return key == other.key && value == other.value
    }

    override fun hashCode(): Int = 31 * key.hashCode() + value.hashCode()

    override fun toString(): String = "StringIntEntry(key=$key, value=$value)"
}

/**
 * Create a mutable hash map from a list of key-value pairs with pre-sized capacity.
 *
 * ## Example
 *
 * ```kotlin
 * import io.github.kotlinmania.maplit.hashmap
 *
 * val map = hashmap(
 *     "a" to 1,
 *     "b" to 2,
 * )
 * check(map["a"] == 1)
 * check(map["b"] == 2)
 * check(map["c"] == null)
 * ```
 */
public inline fun <reified K, reified V> hashmap(
    vararg entries: Pair<K, V>,
): MutableMap<K, V> {
    val map = LinkedHashMap<K, V>(entries.size)
    for ((key, value) in entries) {
        map[key] = value
    }
    return map
}

/**
 * Create an immutable string-to-string map from parallel key and value lists.
 */
public fun hashmapOfStrings(
    keys: List<String>,
    values: List<String>,
): Map<String, String> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val map = LinkedHashMap<String, String>(keys.size)
    for (index in keys.indices) {
        map[keys[index]] = values[index]
    }
    return map
}

/**
 * Create an immutable string-to-int map from parallel key and value lists.
 */
public fun hashmapOfStringInts(
    keys: List<String>,
    values: List<Int>,
): Map<String, Int> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val map = LinkedHashMap<String, Int>(keys.size)
    for (index in keys.indices) {
        map[keys[index]] = values[index]
    }
    return map
}

/**
 * Create an immutable int-to-string map from parallel key and value lists.
 */
public fun hashmapOfIntStrings(
    keys: List<Int>,
    values: List<String>,
): Map<Int, String> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val map = LinkedHashMap<Int, String>(keys.size)
    for (index in keys.indices) {
        map[keys[index]] = values[index]
    }
    return map
}

/**
 * Create an immutable int-to-int map from parallel key and value lists.
 */
public fun hashmapOfInts(
    keys: List<Int>,
    values: List<Int>,
): Map<Int, Int> {
    require(keys.size == values.size) {
        "Key count (${keys.size}) must match value count (${values.size})"
    }
    val map = LinkedHashMap<Int, Int>(keys.size)
    for (index in keys.indices) {
        map[keys[index]] = values[index]
    }
    return map
}
