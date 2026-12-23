#!/usr/bin/env python3
"""Execute every reconstructed package's test suite and record the counts.

This is the live-evidence path for the progress system: it runs the same
commands the verify gate runs, parses the node:test TAP summary lines and
writes a JSON file that tools/progress.py consumes as --test-results. A suite
that exits nonzero but produced no TAP summary is recorded with an extra
failure so the generator refuses to publish, instead of silently dropping it.
"""

import argparse
import json
import re
import subprocess
import sys
import tempfile
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent

SUITES = [
    ("reconstructed/grpc", ["npm", "test"]),
    ("reconstructed/native-core", ["npm", "test"]),
    ("reconstructed/launcher", ["npm", "test"]),
    ("reconstructed/renderer", ["npm", "test"]),
    ("reconstructed/e2e", ["npm", "test"]),
]

TAP_PASS = re.compile(r"^(?:#|\N{INFORMATION SOURCE})\s+pass\s+(\d+)", re.M)
TAP_FAIL = re.compile(r"^(?:#|\N{INFORMATION SOURCE})\s+fail\s+(\d+)", re.M)
TAP_SKIP = re.compile(r"^(?:#|\N{INFORMATION SOURCE})\s+skipped\s+(\d+)", re.M)
TAP_TOTAL = re.compile(r"^(?:#|\N{INFORMATION SOURCE})\s+tests\s+(\d+)", re.M)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--out", required=True, help="path of the results JSON to write")
    args = parser.parse_args()

    # Fresh clones lose exec bits on node_modules/.bin shims (git stores them, but
    # zip/checkout pipelines can drop them); restore before running any suite.
    import glob
    import stat
    for shim in glob.glob(str(ROOT / "reconstructed" / "*" / "node_modules" / ".bin" / "*")):
        try:
            st = os.stat(shim)
            os.chmod(shim, st.st_mode | stat.S_IEXEC | stat.S_IXGRP | stat.S_IXOTH)
        except OSError:
            pass

    results = {"schema_version": 1, "generated_utc": datetime.now(timezone.utc).isoformat(timespec="seconds"), "packages": {}}
    failed_runs = []

    for package, command in SUITES:
        print(f"[run_suites] {package}: {' '.join(command)}", flush=True)
        proc = subprocess.run(command, cwd=ROOT / package, capture_output=True, text=True)
        output = proc.stdout + "\n" + proc.stderr
        tail = "\n".join(output.strip().splitlines()[-6:])
        print(f"[run_suites] {package}: exit={proc.returncode}\n{tail}\n", flush=True)

        passed = TAP_PASS.search(proc.stdout)
        failed = TAP_FAIL.search(proc.stdout)
        skipped = TAP_SKIP.search(proc.stdout)
        total = TAP_TOTAL.search(proc.stdout)
        record = {
            "pass": int(passed.group(1)) if passed else 0,
            "fail": int(failed.group(1)) if failed else 0,
            "skipped": int(skipped.group(1)) if skipped else 0,
            "command": " ".join(command),
            "exit_code": proc.returncode,
        }
        # Consistency check against the reported total (TAP "# tests N" /
        # spec "ℹ tests N"): pass+fail+skipped (+todo/cancelled) must not
        # exceed it, and a zero parse on a clean exit means the summary
        # format was not understood.
        if total:
            reported = int(total.group(1))
            record["tests_reported"] = reported
            if record["pass"] + record["fail"] + record["skipped"] > reported:
                record["fail"] = max(record["fail"], 1)
                record["note"] = f"parsed counts exceed the reported total ({reported})"
        if proc.returncode == 0 and record["pass"] == 0 and record["fail"] == 0 and not total:
            record["fail"] = 1
            record["note"] = "clean exit but no test summary parsed; refusing to report zero executed tests"
        if proc.returncode != 0:
            failed_runs.append(package)
            if record["fail"] == 0:
                # No TAP summary at all: the suite could not even run. Record a
                # failure so the generator refuses to publish progress.
                record["fail"] = 1
                record["note"] = "suite exited nonzero without a TAP summary"
        results["packages"][package] = record

    results["suites_with_failures"] = failed_runs
    Path(args.out).write_text(json.dumps(results, indent=2) + "\n", encoding="utf-8")
    print(f"[run_suites] wrote {args.out}; suites with failures: {failed_runs or 'none'}", flush=True)
    return 1 if failed_runs else 0


if __name__ == "__main__":
    sys.exit(main())
