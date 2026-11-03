#!/bin/bash
sed -i '' '1s/^/@file:OptIn(kotlin.experimental.ExperimentalObjCRefinement::class)\n\n/' src/common/commonMain/kotlin/io/github/kotlinmania/maplit/Lib.kt
sed -i '' 's/^fun /@kotlin.native.HiddenFromObjC\nfun /g' src/common/commonMain/kotlin/io/github/kotlinmania/maplit/Lib.kt
