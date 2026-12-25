#!/usr/bin/env bash
# Mod UI Fixes (Forge 1.20.1) - Gradle 없이 javac로 빌드. Git Bash: bash build.sh
# Minecraft 코드는 SRG jar에 직접 컴파일하므로 리맵이 필요 없다.
# 필요한 환경 변수 (README의 Building 참고):
#   MC_LIBS    Forge 1.20.1이 설치된 런처의 libraries 폴더
#   JAVA_HOME  JDK 17
#   MNS_JAR    mns_extras 0.2 jar (컴파일 전용)
#   MCJTY_JAR  McJtyLib 1.20-8.0.12 jar (컴파일 전용)
set -euo pipefail
: "${MC_LIBS:?}" "${JAVA_HOME:?}" "${MNS_JAR:?}" "${MCJTY_JAR:?}"
HERE="$(cd "$(dirname "$0")" && (pwd -W 2>/dev/null || pwd))"
L="$MC_LIBS"
JDK="$JAVA_HOME/bin"
VER=1.7.1
OUT="$HERE/moduifixes-$VER-forge-1.20.1.jar"
W="$HERE/build"
CP="$L/org/ow2/asm/asm-tree/9.9.1/asm-tree-9.9.1.jar;$L/org/ow2/asm/asm/9.9.1/asm-9.9.1.jar;$L/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar;$L/com/mojang/brigadier/1.3.11/brigadier-1.3.11.jar;$MNS_JAR;$MCJTY_JAR;$L/net/minecraft/client/1.20.1-20230612.114412/client-1.20.1-20230612.114412-srg.jar;$L/net/minecraftforge/forge/1.20.1-47.4.0/forge-1.20.1-47.4.0-universal.jar;$L/net/minecraftforge/fmlcore/1.20.1-47.4.0/fmlcore-1.20.1-47.4.0.jar;$L/net/minecraftforge/javafmllanguage/1.20.1-47.4.0/javafmllanguage-1.20.1-47.4.0.jar;$L/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar"
# Linux/macOS는 classpath 구분자가 ':' 이다
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) ;; *) CP="${CP//;/:}" ;; esac
rm -rf "$W"; mkdir -p "$W/stage"
"$JDK/javac" --release 17 -encoding UTF-8 -proc:none -cp "$CP" -d "$W/stage" $(find "$HERE/src/main/java" -name '*.java')
cp -r "$HERE/src/main/resources/." "$W/stage/"
cp "$HERE/LICENSE" "$HERE/LICENSE.GPL" "$W/stage/"
rm -f "$OUT"
(cd "$W/stage" && "$JDK/jar" --create --file "$OUT" --manifest META-INF/MANIFEST.MF $(find . -type f ! -name MANIFEST.MF | sed 's|^\./||'))
echo "built: $OUT"
