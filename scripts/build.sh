#!/usr/bin/env bash
# ============================================================================
#  CatLean Client (1.21.11) — Open Reconstruction — Build Pipeline
# ----------------------------------------------------------------------------
#  Produces a working Fabric mod jar for Minecraft 1.21.11:
#    1. Compiles the clean subset of the decompiled sources (src/main/java,
#       files listed in tools/compileset.txt) with the Minecraft 1.21.11
#       + yarn-named classpath.
#    2. Merges the remaining deobfuscated classes from prebuilt/catlean-classes.jar.
#    3. Adds mod resources (assets, mixins, access widener, fabric.mod.json).
#    4. Remaps the result from yarn "named" to intermediary with the bundled
#       tiny-remapper, producing the final installable jar.
#
#  Requirements: JDK 21, bash, unzip/zip.
#  All dependencies are bundled under libs/ and mojanglibs/ — the build is
#  fully offline.
# ============================================================================
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

JAVAC="${JAVAC:-javac}"
JAVA="${JAVA:-java}"
OUT="$ROOT/build"
LIBS_OUT="$OUT/libs"
FINAL_JAR="$OUT/libs/catlean_1.21.11-v0.1.2-open.jar"

rm -rf "$OUT"
mkdir -p "$OUT/classes" "$LIBS_OUT"

echo "[1/5] Compiling clean source subset (see tools/compileset.txt) ..."
CP="libs/kotlin-stdlib-2.2.20.jar"
CP="$CP:libs/kotlinx-serialization-core-1.9.0.jar"
CP="$CP:libs/kotlinx-serialization-json-1.9.0.jar"
CP="$CP:libs/sponge-mixin-0.17.5+mixin.0.8.7.jar"
CP="$CP:libs/mixinextras-common-0.5.5.jar"
CP="$CP:libs/guava-33.5.0-jre.jar"
CP="$CP:libs/failureaccess-1.0.3.jar"
CP="$CP:libs/netty-common-4.2.7.Final.jar"
CP="$CP:libs/netty-transport-4.2.7.Final.jar"
CP="$CP:libs/netty-buffer-4.2.7.Final.jar"
CP="$CP:libs/lwjgl-3.3.3.jar"
CP="$CP:libs/lwjgl-glfw-3.3.3.jar"
CP="$CP:libs/gson-2.13.2.jar"
CP="$CP:libs/fastutil-8.5.18.jar"
CP="$CP:libs/annotations-26.0.2.jar"
CP="$CP:libs/slf4j-api-2.0.17.jar"
CP="$CP:libs/fabric-loader.jar"
CP="$CP:minecraft/minecraft-1.21.11-named.jar"

sed 's|^|src/main/java/|' tools/compileset.txt > "$OUT/compile-list.txt"
"$JAVAC" -proc:none -nowarn -Xmaxerrs 100000 -sourcepath src/main/java -d "$OUT/classes" -cp "$CP" "@$OUT/compile-list.txt" || echo "      (javac reported errors on some units; those classes fall back to prebuilt)"
echo "      compiled $(find "$OUT/classes" -name '*.class' | wc -l) classes from $(wc -l < "$OUT/compile-list.txt") files"

echo "[2/5] Merging remaining deobfuscated classes from prebuilt jar ..."
COMPILED_NAMES=$(cd "$OUT/classes" 2>/dev/null && find . -name '*.class' | sed 's|^\./||; s|\.class$||' | sort)
mkdir -p "$OUT/merged"
cp -r "$OUT/classes/"* "$OUT/merged/" 2>/dev/null || true
# unzip prebuilt, keep only classes NOT produced by the compile step
TMP_UNZIP="$OUT/prebuilt-unzip"
mkdir -p "$TMP_UNZIP"
(unzip -q -o prebuilt/catlean-classes.jar -d "$TMP_UNZIP" 'su/*') || true
if [ -n "$COMPILED_NAMES" ]; then
  while IFS= read -r cls; do
    f="$TMP_UNZIP/${cls}.class"
    [ -f "$f" ] && rm -f "$f"
  done <<< "$COMPILED_NAMES"
fi
cp -r "$TMP_UNZIP/su" "$OUT/merged/" 2>/dev/null || true
echo "      merged $(find "$OUT/merged/su" -name '*.class' | wc -l) total su/catlean classes"

echo "[3/5] Packaging resources + merged classes (named namespace) ..."
mkdir -p "$OUT/jar-named"
cp -r "$OUT/merged/su" "$OUT/jar-named/"
cp -r src/main/resources/* "$OUT/jar-named/"
# keep kotlin/kotlinx/... bundled libs from the original jar (they are shaded deps)
(unzip -q -o prebuilt/catlean-classes.jar -d "$OUT/jar-named" 'kotlin/*' 'kotlinx/*' 'META-INF/*' 'io/*' 'org/*' 'com/*' 'dev/*' 'mediaplayerinfo/*') || true
(cd "$OUT/jar-named" && zip -q -r "$OUT/catlean-named-full.jar" .)
echo "      named jar: $(du -h "$OUT/catlean-named-full.jar" | cut -f1)"

echo "[4/5] Remapping named -> intermediary ..."
"$JAVA" -cp tools/tiny-remapper-fat.jar net.fabricmc.tinyremapper.Main \
  "$OUT/catlean-named-full.jar" "$FINAL_JAR" tools/extended-yarn.tiny named intermediary \
  "$OUT/catlean-named-full.jar" 2>&1 | grep -E "ERROR|Finished" | tail -1 || true

echo "[5/5] Done: $FINAL_JAR"
ls -la "$FINAL_JAR"
