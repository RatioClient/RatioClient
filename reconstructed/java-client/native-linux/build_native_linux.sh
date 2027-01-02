#!/usr/bin/env bash
# Build the Linux compatibility natives for the reconstructed Java client:
#
#   libbadlion_electron.so  — net.badlion.client.Wrapper JNI surface
#                             (scripts/badlion_electron_compat.c, generated
#                             by scripts/gen_badlion_electron_compat.py from
#                             scripts/native_spec.json — regenerate, do not
#                             hand-edit)
#   libfreetype-jni.so      — com.mlomb.freetypejni JNI surface against the
#                             system FreeType (scripts/freetype_jni_compat.c)
#
# Both are category-3 compatibility code (AGENTS.md section 6): the recorded
# reference artifacts are Windows DLLs with no Linux build in the set.
#
# Output: work/phase4/natives-compat/ (build output) and a copy into
# work/phase4/natives/ (the runtime NATIVES_DIR the Phase 4 runner uses
# alongside the extracted LWJGL/jinput natives).
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
SCRIPTS=$HERE
NATC=$P/work/phase4/natives-compat
NATR=$P/work/phase4/natives
JDK=$P/work/jdk21/java-21-openjdk-amd64
mkdir -p "$NATC" "$NATR"

echo "== generating badlion_electron_compat.c"
python3 "$SCRIPTS/gen_badlion_electron_compat.py"

echo "== compiling libbadlion_electron.so"
gcc -O2 -fPIC -shared \
    -I"$JDK/include" -I"$JDK/include/linux" \
    -o "$NATC/libbadlion_electron.so" \
    "$SCRIPTS/badlion_electron_compat.c"

echo "== compiling libfreetype-jni.so"
gcc -O2 -fPIC -shared \
    -I"$JDK/include" -I"$JDK/include/linux" -I/usr/include/freetype2 \
    -o "$NATC/libfreetype-jni.so" \
    "$SCRIPTS/freetype_jni_compat.c" -lfreetype -lm

cp "$NATC/libbadlion_electron.so" "$NATC/libfreetype-jni.so" "$NATR/"

for so in "$NATC/libbadlion_electron.so" "$NATC/libfreetype-jni.so"; do
  n=$(nm -D "$so" | grep -c ' T Java_')
  echo "$(basename "$so"): $n JNI exports, $(stat -c%s "$so") bytes"
done
echo "done"
