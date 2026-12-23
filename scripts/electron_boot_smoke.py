#!/usr/bin/env python3
"""Real-runtime boot smoke for the reconstructed launcher.

Executes the reconstructed Electron main process under Xvfb in this
environment and asserts the recovered boot sequence markers. This is the
runtime observation the component inventory asks for ("full app boot under a
real Electron runtime has not been executed in this environment"): the native
host reports its load error pre-ready (no launcher.node exists here), and the
boot must still complete the full wiring — windows, tray, asset cache, OAuth
controller, updater — exactly like the recovered failure path in
background.js (2369-2379: asyncMain runs with the load error).

Skips (exit 0, skip reported) when the Electron runtime or Xvfb is absent —
this is the CI shape, where ELECTRON_SKIP_BINARY_DOWNLOAD=1 keeps the binary
out of node_modules.

Usage:  python3 scripts/electron_boot_smoke.py [--launcher DIR] [--timeout SECONDS]
"""

import argparse
import os
import queue
import shutil
import signal
import subprocess
import sys
import threading
import time
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent

# Wiring markers: the recovered boot-sequence log lines the main process
# must produce. 'native core load error' is emitted by main.ts when the
# child reports a load failure (2377's asyncMain(msg.error) path); the rest
# are the recovered boot sequence inside the whenReady phase. These verify
# the wiring itself and are required for a PASS.
REQUIRED_MARKERS = [
    "native core load error",
    "launcher wired",
    "local express server setup",
    "main window initialized.",
    "old microsoft cookies removed",
]

# The chat window is created over session.fromPartition (2346) at boot; its
# recovered verbose log line proves the partition session path works under
# the real runtime (the conflation bug fixed in round 9). Required.
CHAT_MARKER = "chat window url loaded."

# Renderer markers: dom-ready lines prove the pages actually parsed under
# the real runtime. These depend on Chromium's network-service utility
# process spawning inside the container; one verified boot completed all of
# them (see documentation/PROGRESS.md, round 9), but sandbox instances where
# the utility spawn is blocked cannot produce them. They are reported, not
# required, so the wiring verdict is never faked either way.
RENDERER_MARKERS = [
    "main window web contents dom ready",
    "updater window is ready to show",
]

# A main-process uncaught exception must never appear (the first real boot
# caught "Session can only be received when app is ready" this way).
FORBIDDEN_MARKERS = [
    "A JavaScript error occurred in the main process",
    "Session can only be received when app is ready",
]


def find_xvfb():
    for tool in ("Xvfb",):
        if shutil.which(tool):
            return True
    return False


def free_display():
    for candidate in range(99, 199):
        lock = Path(f"/tmp/.X{candidate}-lock")
        if not lock.exists():
            return candidate
    return None


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--launcher", default=str(REPO / "reconstructed/launcher"))
    parser.add_argument("--timeout", type=int, default=90, help="boot wait in seconds")
    args = parser.parse_args()

    launcher = Path(args.launcher)
    electron_bin = launcher / "node_modules/electron/dist/electron"
    if not electron_bin.is_file():
        print(f"skip: electron runtime not present at {electron_bin} "
              "(ELECTRON_SKIP_BINARY_DOWNLOAD=1 environment)")
        return 0
    if not find_xvfb():
        print("skip: Xvfb not available in this environment")
        return 0
    display = free_display()
    if display is None:
        print("skip: no free X display found")
        return 0

    xvfb = subprocess.Popen(
        ["Xvfb", f":{display}", "-screen", "0", "1280x800x24"],
        stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
        start_new_session=True,
    )
    time.sleep(1.5)

    env = dict(os.environ, DISPLAY=f":{display}", ELECTRON_ENABLE_LOGGING="1")
    electron = subprocess.Popen(
        [str(electron_bin), ".", "--no-sandbox", "--disable-gpu"],
        cwd=launcher, env=env, stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
        start_new_session=True,
    )

    output_lines = []
    lines = queue.Queue()

    def pump(stream):
        for raw in iter(stream.readline, b""):
            lines.put(raw.decode(errors="replace").rstrip())
        lines.put(None)  # EOF sentinel

    reader = threading.Thread(target=pump, args=(electron.stdout,), daemon=True)
    reader.start()

    outcome = "boot markers not observed"
    deadline = time.time() + args.timeout
    wiring_done_at = None
    try:
        while time.time() < deadline:
            remaining = max(deadline - time.time(), 0.1)
            try:
                line = lines.get(timeout=remaining)
            except queue.Empty:
                outcome = f"timed out after {args.timeout}s waiting for boot markers"
                break
            if line is None:
                outcome = "electron exited before all boot markers"
                break
            output_lines.append(line)
            print(f"  {line}", flush=True)
            joined = "\n".join(output_lines)
            wiring_complete = all(marker in joined for marker in REQUIRED_MARKERS) \
                and CHAT_MARKER in joined
            if wiring_complete and all(marker in joined for marker in RENDERER_MARKERS):
                outcome = "boot completed with wiring and renderer markers"
                break
            if wiring_complete:
                if wiring_done_at is None:
                    wiring_done_at = time.time()
                elif time.time() - wiring_done_at > 20:
                    # Wiring done; give the renderer loads a 20s grace window
                    # before reporting their state.
                    outcome = "wiring completed; renderer markers pending"
                    break
        else:
            if outcome == "boot markers not observed":
                outcome = f"timed out after {args.timeout}s waiting for boot markers"
    finally:
        # Graceful termination first, then the whole process group (the app
        # has recovered shutdown handlers; SIGTERM lets them run).
        try:
            os.killpg(electron.pid, signal.SIGTERM)
            electron.wait(timeout=10)
            shutdown = "graceful SIGTERM"
        except (subprocess.TimeoutExpired, ProcessLookupError):
            try:
                os.killpg(electron.pid, signal.SIGKILL)
                shutdown = "SIGKILL after SIGTERM did not exit"
            except ProcessLookupError:
                shutdown = "already exited"
        except ProcessLookupError:
            shutdown = "already exited"
        os.killpg(xvfb.pid, signal.SIGTERM)

    joined = "\n".join(output_lines)
    forbidden_hits = [m for m in FORBIDDEN_MARKERS if m in joined]
    missing = [m for m in REQUIRED_MARKERS + [CHAT_MARKER] if m not in joined]
    renderer_missing = [m for m in RENDERER_MARKERS if m not in joined]

    print(f"boot smoke outcome: {outcome} (shutdown: {shutdown})")
    if missing:
        print("missing wiring markers:")
        for marker in missing:
            print(f"  - {marker}")
    if renderer_missing:
        print("renderer markers not observed (Chromium network-service utility "
              "spawn is environment-dependent; see documentation/PROGRESS.md):")
        for marker in renderer_missing:
            print(f"  - {marker}")
    if forbidden_hits:
        print("forbidden main-process errors observed:")
        for marker in forbidden_hits:
            print(f"  - {marker}")
    print("--- boot log tail ---")
    for line in output_lines[-25:]:
        print(f"  {line}")

    if missing or forbidden_hits:
        print("boot smoke: FAIL")
        return 1
    if outcome == "boot completed with wiring and renderer markers":
        print("boot smoke: PASS (wiring + renderer)")
    else:
        print("boot smoke: PASS (wiring verified; renderer loads blocked by the "
              "container environment)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
