#!/bin/bash
# Phase 4 runtime launch: boot the reconstructed client jar on Linux over the
# faithful runtime classpath under Xvfb, mirroring the recorded original
# invocation order (analysis/work/launch/classpath.txt).
#
# Usage: runtime_launch_linux.sh <seconds> [logfile]
# Environment:
#   JAVA_BIN     java launcher to use (default: java on PATH). The original
#                client runs on a pre-JDK-12 JRE (see verification/COMPARISON.md).
#   NATIVES_DIR  directory holding liblwjgl64.so/libopenal64.so (from the
#                lwjgl-platform-2.9.4-nightly-20150209-natives-linux.jar),
#                libjinput-linux64.so, and libXtst.so.6 (debian libxtst6).
#   LIBS_DIR     the runtime library set including the vanilla client jar
#                (default: /home/z/my-project/work/libs).
set -u
SECS=${1:-90}
LOG=${2:-/tmp/wing-runtime-launch.log}
REPO=$(cd "$(dirname "$0")/../../.." && pwd)       # reconstructed/java-client/test/../../.. = repo root
GAME=${GAME_DIR:-/tmp/wing-phase4-game}
BLC=${BLC_DIR:-/tmp/wing-phase4-blc}
JAVA_BIN=${JAVA_BIN:-java}
LIBS_DIR=${LIBS_DIR:-/home/z/my-project/work/libs}
JAR=$REPO/reconstructed/java-client/target-linux/wing-client-java-4.5.12.jar
REL=$REPO/analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar
OFREL=$REPO/analysis/work/mc-relocated-dat/optifine-mc-relocated.jar
# The vanilla client jar restores the root-name Minecraft world the original
# launcher assembles (recorded BLClient.json downloads.client, sha1
# 3870888a6c3d349d3771a3e9d16c9bf5e076b908). Launch.recordOptifineVersion
# reflects over the OptiFine jar's root Config (getField("OF_RELEASE")), whose
# field descriptors and verifier constraints resolve against those root
# classes; without the vanilla entry the walk throws NoClassDefFoundError: bnk
# (caught, non-fatal) and the banner shows an empty OF VER. The runtime copy
# carries no META-INF (signature/manifest stripped, sha1
# 1aa8ba435acdf3ca45b388077dc27a851d67b455) to match the unsigned runtime-jar
# shape of the original (BLClient-merged.jar / client.jar carry no META-INF)
# and to avoid the default-package signer conflict with the unsigned OptiFine
# jar. The reconstructed jar and the relocated jar precede it, so their
# launch-infrastructure entries (net/minecraft/client/main/Main et al.) keep
# precedence exactly as in the original order.
#
# The OptiFine-mc-relocated jar (RelocateMcJar over the OptiFine jar's
# net/optifine/** tree, vanilla-name refs rewritten to mc.*, root Config
# entry dropped — dat's mc.Config wins) sits between the relocated jar and
# the vanilla jar: the compile world models the OptiFine gui/config classes
# as mc-world members (javac-trial stub net.optifine.gui.GuiMessage extends
# mc.axu), so the compiled mc.Config.showGuiMessage bakes an
# invokespecial net/optifine/gui/GuiMessage.<init>(mc/axu...) and
# mc/ave.a:(mc/axu). Without the relocated provider the OptiFine jar's root
# GuiMessage (extends root axu) resolves first and the JVM VerifyErrors on
# the assignability mismatch (reproduced in the first natives run: crash at
# mc.avh$a.<clinit> → mc.Config.showGuiMessage). The relocated tree keeps
# the net/optifine package names the compiled world references and pairs
# every OptiFine gui/config class with the mc/ vanilla world. The OptiFine
# jar itself stays on the classpath behind it for the root Config reflection
# (Launch.recordOptifineVersion) and the patch/*.xdelta provenance.
mkdir -p "$GAME/assets" "$GAME/logs" "$GAME/chat" "$BLC"

CP=$(cat <<EOF
$JAR
$REL
$OFREL
$LIBS_DIR/minecraft-client-1.8.9.jar
$LIBS_DIR/OptiFine-1.8.9_HD_U_M5.jar
$LIBS_DIR/odinwrapper-0.1.2.jar
$LIBS_DIR/jcefmaven-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100.jar
$LIBS_DIR/jcef-api-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100-signed.jar
$LIBS_DIR/jcef-natives-linux-amd64-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100.jar
$LIBS_DIR/caffeine-2.8.8.jar
$LIBS_DIR/joml-jdk8-1.9.25.jar
$LIBS_DIR/lz4-java-1.7.1.jar
$LIBS_DIR/asm-all-5.0.3.jar
$LIBS_DIR/launchwrapper-1.7.jar
$LIBS_DIR/netty-1.6.jar
$LIBS_DIR/oshi-core-1.1.jar
$LIBS_DIR/jna-3.4.0.jar
$LIBS_DIR/platform-3.4.0.jar
$LIBS_DIR/icu4j-core-mojang-51.2.jar
$LIBS_DIR/jopt-simple-4.6.jar
$LIBS_DIR/codecjorbis-20101023.jar
$LIBS_DIR/codecwav-20101023.jar
$LIBS_DIR/libraryjavasound-20101123.jar
$LIBS_DIR/librarylwjglopenal-20100824.jar
$LIBS_DIR/soundsystem-20120107.jar
$LIBS_DIR/netty-all-4.0.23.Final.jar
$LIBS_DIR/guava-17.0.jar
$LIBS_DIR/commons-lang3-3.3.2.jar
$LIBS_DIR/commons-io-2.4.jar
$LIBS_DIR/commons-codec-1.9.jar
$LIBS_DIR/jinput-2.0.5.jar
$LIBS_DIR/jutils-1.0.0.jar
$LIBS_DIR/gson-2.2.4.jar
$LIBS_DIR/authlib-1.5.25.jar
$LIBS_DIR/realms-1.7.59.jar
$LIBS_DIR/commons-compress-1.8.1.jar
$LIBS_DIR/httpclient-4.3.3.jar
$LIBS_DIR/commons-logging-1.1.3.jar
$LIBS_DIR/httpcore-4.3.2.jar
$LIBS_DIR/log4j-api-2.17.1.jar
$LIBS_DIR/log4j-core-2.17.1.jar
$LIBS_DIR/lwjgl-2.9.4-nightly-20230316.jar
$LIBS_DIR/lwjgl_util-2.9.4-nightly-20150209.jar
$LIBS_DIR/lwjgl-platform-2.9.4-nightly-20150209.jar
$LIBS_DIR/twitch-6.5.jar
EOF
)
CP=$(echo "$CP" | tr '\n' ':')
CP=${CP%:}

cd "$GAME"
# libawt_xawt.so (JDK AWT) depends on libXtst.so.6; dlopen resolves that
# dependency through the system loader (LD_LIBRARY_PATH), not
# -Djava.library.path. NATIVES_DIR carries the libXtst.so.6 copy (the debian
# runtime may not install libxtst6), so put it on LD_LIBRARY_PATH.
export LD_LIBRARY_PATH=${NATIVES_DIR:+$NATIVES_DIR}${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}
# The runner kills the Xvfb with SIGKILL, which leaves /tmp/.X99-lock and the
# X99 socket behind; a later Xvfb then refuses to start ("lock file already
# exists") and LWJGL's LinuxDisplay sees a display with zero modes
# (ArrayIndexOutOfBoundsException in getAvailableDisplayModes). Remove the
# stale lock/socket only when no Xvfb is actually running on that display.
if ! pgrep -f "Xvfb :99" >/dev/null 2>&1; then
  rm -f /tmp/.X99-lock /tmp/.X99-auth
  rm -f /tmp/.X11-unix/X99
fi
# LWJGL 2's LinuxDisplay resolves display modes by parsing the xrandr CLI's
# output (org.lwjgl.opengl.XRandR execs the binary); a missing xrandr yields
# an empty screen list and ArrayIndexOutOfBoundsException in
# LinuxDisplay.getAvailableDisplayModes (first hit at Display.<clinit> from
# mc.Config.getDisplayModes in the avh$a clinit). The sandbox has no root, so
# x11-xserver-utils is extracted user-space at work/xutils/extracted.
export PATH="/home/z/my-project/work/xutils/extracted/usr/bin:$PATH"
Xvfb :99 -screen 0 1280x720x24 -nolisten tcp >/dev/null 2>&1 &
XVFB_PID=$!
sleep 2
DISPLAY=${DISPLAY:-:99} "$JAVA_BIN" \
  -Xmx1024M \
  ${NATIVES_DIR:+-Djava.library.path=$NATIVES_DIR} \
  -Dwing.offline=true \
  -DlogLocation="$GAME/logs" \
  -cp "$CP" \
  net.badlion.clientcommon.main.Launch \
  --badlionToken null \
  --badlionuuid 069a79f4-44e9-4726-a5be-fca90e57a4d5 \
  --badlionusername Dev \
  --badlionPath "$BLC" \
  --badlionPort 0 \
  --width 1280 --height 720 \
  --version 1.8 \
  --accessToken 0 \
  --userProperties '{}' \
  > "$LOG" 2>&1 &
PID=$!
sleep "$SECS"
if kill -0 $PID 2>/dev/null; then
  kill -9 $PID 2>/dev/null
  echo "RUN: still alive after ${SECS}s (killed); log: $LOG"
else
  wait $PID; echo "RUN: exited rc=$?; log: $LOG"
fi
kill -9 $XVFB_PID 2>/dev/null
exit 0
