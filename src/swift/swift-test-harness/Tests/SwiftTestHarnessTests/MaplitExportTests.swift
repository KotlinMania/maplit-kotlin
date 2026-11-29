import Testing
import Maplit

@Suite("Maplit Swift Export Behavioral Suite")
struct MaplitExportTests {
    @Test("HashMap literal builders construct dictionaries and overwrite duplicate keys")
    func hashmapBuilders() {
        let map = hashmapOfStringInts(keys: ["a", "b"], values: [1, 2])
        #expect(map.count == 2)
        #expect(map["a"] == 1)
        #expect(map["b"] == 2)
        #expect(map["c"] == nil)

        let overwritten = hashmapOfStrings(keys: ["x", "y", "x"], values: ["first", "second", "third"])
        #expect(overwritten.count == 2)
        #expect(overwritten["x"] == "third")
        #expect(overwritten["y"] == "second")

        let empty = hashmapOfInts(keys: [], values: [])
        #expect(empty.isEmpty)

        let intKeyed = hashmapOfIntStrings(keys: [1, 2], values: ["one", "two"])
        #expect(intKeyed[1] == "one")
        #expect(intKeyed[2] == "two")
    }

    @Test("HashSet literal builders deduplicate elements")
    func hashsetBuilders() {
        let strings = hashsetOfStrings(elements: ["a", "b", "a"])
        #expect(strings.count == 2)
        #expect(strings.contains("a"))
        #expect(strings.contains("b"))
        #expect(!strings.contains("c"))

        let ints = hashsetOfInts(elements: [1, 2, 3, 2, 1])
        #expect(ints == Set([1, 2, 3]))
    }

    @Test("BTreeMap and BTreeSet literal builders preserve sorted ascending order")
    func btreeBuilders() {
        let treeMap = btreemapOfStringInts(
            keys: ["gamma", "alpha", "delta", "beta"],
            values: [3, 1, 4, 2]
        )
        #expect(treeMap.count == 4)
        #expect(treeMap["alpha"] == 1)
        #expect(treeMap["gamma"] == 3)

        let sortedKeys = btreemapSortedKeys(
            keys: ["gamma", "alpha", "delta", "beta", "alpha"],
            values: [3, 1, 4, 2, 9]
        )
        #expect(sortedKeys == ["alpha", "beta", "delta", "gamma"])

        let sortedSet = btreesetSortedStrings(elements: ["f", "b", "a", "d", "a", "e", "c"])
        #expect(sortedSet == ["a", "b", "c", "d", "e", "f"])
        #expect(btreesetOfInts(elements: [5, 1, 3, 1]).count == 3)
    }

    @Test("ConvertArgs helpers transform keys and values and id preserves identity")
    func convertArgsAndIdentity() {
        let convertedMap = convertArgsHashmapStrings(
            keys: { $0.uppercased() },
            values: { "val:\($0)" },
            entryKeys: ["one", "two"],
            entryValues: ["1", "2"]
        )
        #expect(convertedMap == ["ONE": "val:1", "TWO": "val:2"])

        let lengths = convertArgsHashsetStringInts(
            keys: { Int32($0.count) },
            elements: ["one", "two", "four"]
        )
        #expect(lengths == Set([3, 4]))

        let convertedTree = convertArgsBtreemapStringInts(
            keys: { $0.uppercased() },
            values: { Int32($0.count) },
            entryKeys: ["beta", "alpha"],
            entryValues: ["four", "one"]
        )
        #expect(convertedTree["ALPHA"] == 3)
        #expect(convertedTree["BETA"] == 4)

        let convertedTreeSet = convertArgsBtreesetStrings(
            keys: { $0.uppercased() },
            elements: ["c", "a", "b", "a"]
        )
        #expect(convertedTreeSet == Set(["A", "B", "C"]))

        #expect(id(t: nil) == nil)
        let entry = StringIntEntry(key: "answer", value: 42)
        let echoed = id(t: entry) as? StringIntEntry
        #expect(echoed === entry)
        #expect(echoed?.key == "answer")
        #expect(echoed?.value == 42)
    }
}
