#!/usr/bin/env bash
# ============================================================================
#  CatLean Open — one-time dependency setup
# ----------------------------------------------------------------------------
#  Downloads (from the official sources) everything the offline build needs:
#    * Minecraft 1.21.11 client jar (Mojang piston-data)
#    * Intermediary + Yarn mappings for 1.21.11 (FabricMC maven)
#    * library jars: Kotlin stdlib, kotlinx-serialization, sponge-mixin,
#      MixinExtras, guava, netty, lwjgl, gson, fastutil, slf4j, annotations,
#      fabric-loader
#  Then it remaps the Minecraft jar to the yarn "named" namespace using the
#  bundled tiny-remapper and the merged mappings produced by merge_mappings.py
#  (requires python3).
#
#  After this script succeeds, run:  ./gradlew build   (or scripts/build.sh)
# ============================================================================
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

MINECRAFT_VERSION="1.21.11"
YARN_BUILD="6"          # yarn 1.21.11+build.6
DFU_VERSION="9.0.19"    # datafixerupper, only needed if you want MC static init

M2="https://repo.maven.apache.org/maven2"
FABRIC="https://maven.fabricmc.net"
MOJANG_META="https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"

mkdir -p libs minecraft tools dl

dl() { # dl <url> <dest>
  if [ ! -f "$2" ]; then
    echo "downloading $(basename "$2") ..."
    curl -sL --retry 3 -m 600 -o "$2" "$1"
  fi
}

echo "== maven libraries =="
dl "$M2/org/jetbrains/kotlin/kotlin-stdlib/2.2.20/kotlin-stdlib-2.2.20.jar" libs/kotlin-stdlib-2.2.20.jar
dl "$M2/org/jetbrains/kotlinx/kotlinx-serialization-core/1.9.0/kotlinx-serialization-core-1.9.0.jar" libs/kotlinx-serialization-core-1.9.0.jar
dl "$M2/org/jetbrains/kotlinx/kotlinx-serialization-json/1.9.0/kotlinx-serialization-json-1.9.0.jar" libs/kotlinx-serialization-json-1.9.0.jar
dl "$FABRIC/net/fabricmc/sponge-mixin/0.17.5%2Bmixin.0.8.7/sponge-mixin-0.17.5%2Bmixin.0.8.7.jar" "libs/sponge-mixin-0.17.5+mixin.0.8.7.jar"
dl "$M2/io/github/llamalad7/mixinextras-common/0.5.5/mixinextras-common-0.5.5.jar" libs/mixinextras-common-0.5.5.jar
dl "$M2/com/google/guava/guava/33.5.0-jre/guava-33.5.0-jre.jar" libs/guava-33.5.0-jre.jar
dl "$M2/com/google/guava/failureaccess/1.0.3/failureaccess-1.0.3.jar" libs/failureaccess-1.0.3.jar
dl "$M2/io/netty/netty-common/4.2.7.Final/netty-common-4.2.7.Final.jar" libs/netty-common-4.2.7.Final.jar
dl "$M2/io/netty/netty-transport/4.2.7.Final/netty-transport-4.2.7.Final.jar" libs/netty-transport-4.2.7.Final.jar
dl "$M2/io/netty/netty-buffer/4.2.7.Final/netty-buffer-4.2.7.Final.jar" libs/netty-buffer-4.2.7.Final.jar
dl "$M2/org/lwjgl/lwjgl/3.3.3/lwjgl-3.3.3.jar" libs/lwjgl-3.3.3.jar
dl "$M2/org/lwjgl/lwjgl-glfw/3.3.3/lwjgl-glfw-3.3.3.jar" libs/lwjgl-glfw-3.3.3.jar
dl "$M2/com/google/code/gson/gson/2.13.2/gson-2.13.2.jar" libs/gson-2.13.2.jar
dl "$M2/it/unimi/dsi/fastutil/8.5.18/fastutil-8.5.18.jar" libs/fastutil-8.5.18.jar
dl "$M2/org/jetbrains/annotations/26.0.2/annotations-26.0.2.jar" libs/annotations-26.0.2.jar
dl "$M2/org/slf4j/slf4j-api/2.0.17/slf4j-api-2.0.17.jar" libs/slf4j-api-2.0.17.jar
dl "$FABRIC/net/fabricmc/fabric-loader/0.18.2/fabric-loader-0.18.2.jar" libs/fabric-loader.jar

echo "== Minecraft $MINECRAFT_VERSION client jar =="
CLIENT_URL=$(curl -sL "$MOJANG_META" | python3 -c "
import json,sys
d = json.load(sys.stdin)
for v in d['versions']:
    if v['id'] == '$MINECRAFT_VERSION':
        print(v['url']); break
" | head -1)
CLIENT_JAR_URL=$(curl -sL "$CLIENT_URL" | python3 -c "
import json,sys
d = json.load(sys.stdin)
print(d['downloads']['client']['url'])
")
dl "$CLIENT_JAR_URL" dl/client.jar

echo "== mappings =="
dl "$FABRIC/net/fabricmc/intermediary/$MINECRAFT_VERSION/intermediary-$MINECRAFT_VERSION-v2.jar" dl/intermediary.jar
dl "$FABRIC/net/fabricmc/yarn/${MINECRAFT_VERSION}%2Bbuild.${YARN_BUILD}/yarn-${MINECRAFT_VERSION}%2Bbuild.${YARN_BUILD}-v2.jar" dl/yarn.jar

echo "== extract tiny mappings =="
unzip -p dl/intermediary.jar mappings/mappings.tiny > tools/intermediary-mappings.tiny
unzip -p dl/yarn.jar mappings/mappings.tiny > tools/yarn-mappings.tiny

echo "== remapping client jar (official -> intermediary) =="
java -cp tools/tiny-remapper-fat.jar net.fabricmc.tinyremapper.Main \
  dl/client.jar dl/client-intermediary.jar tools/intermediary-mappings.tiny official intermediary dl/client.jar

echo "== merging mappings (needs python3) =="
python3 scripts/merge_mappings.py \
  tools/intermediary-mappings.tiny tools/yarn-mappings.tiny \
  tools/merged-official-named.tiny tools/extended-yarn.tiny

echo "== remapping client jar (intermediary -> named) =="
java -cp tools/tiny-remapper-fat.jar net.fabricmc.tinyremapper.Main \
  dl/client-intermediary.jar minecraft/minecraft-1.21.11-named.jar \
  tools/extended-yarn.tiny intermediary named dl/client-intermediary.jar

echo "== setup complete =="
echo "now run:  ./gradlew build"
