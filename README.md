# maplit-kotlin in Kotlin

[![GitHub link](https://img.shields.io/badge/GitHub-KotlinMania%2Fmaplit--kotlin-blue.svg)](https://github.com/KotlinMania/maplit-kotlin)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.kotlinmania/maplit-kotlin)](https://central.sonatype.com/artifact/io.github.kotlinmania/maplit-kotlin)
[![Build status](https://img.shields.io/github/actions/workflow/status/KotlinMania/maplit-kotlin/ci.yml?branch=main)](https://github.com/KotlinMania/maplit-kotlin/actions)

This is a Kotlin Multiplatform transliteration port of [`bluss/maplit`](https://github.com/bluss/maplit).

**Original Project:** This port is based on [`bluss/maplit`](https://github.com/bluss/maplit). All design credit and project intent belong to the upstream authors; this repository is a faithful port to Kotlin Multiplatform with no behavioural changes intended.

---

## About this Kotlin port

### Installation

```kotlin
dependencies {
    implementation("io.github.kotlinmania:maplit-kotlin:0.1.1")
}
```

### Building

```bash
./gradlew build
./gradlew test
```

### Targets

- JVM (21)
- Android (API 24+)
- macOS arm64 (Swift Export + XCFramework)
- iOS arm64 / simulator-arm64
- tvOS arm64 / simulator-arm64
- watchOS device-arm64 / simulator-arm64
- Linux x64 / arm64
- Windows mingw-x64
- Android Native arm64 / x64
- JS (browser + Node.js)
- Wasm-JS (browser + Node.js) & Wasm-WASI (Node.js)

### Porting guidelines

See [AGENTS.md](AGENTS.md) and [SWIFT.md](SWIFT.md) for translator discipline, port-lint header convention, and Swift Export contracts.

### License

This Kotlin port is distributed under the same MIT / Apache-2.0 dual license as the upstream [`bluss/maplit`](https://github.com/bluss/maplit). See [LICENSE](LICENSE) for the full text.

Original work copyrighted by the maplit authors.
Kotlin port: Copyright (c) 2026 Sydney Renee and The Solace Project.

### Acknowledgments

Thanks to the [`bluss/maplit`](https://github.com/bluss/maplit) maintainers and contributors for the original Rust implementation. This port reproduces their work in Kotlin Multiplatform; bug reports about upstream design or behavior should go to the upstream repository.
