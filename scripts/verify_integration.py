#!/usr/bin/env python3
"""Verify that the integration branch is complete and green.

Coordinator-side check for the parallel-lane workflow: for every lane
branch, confirm it is merged into origin/integration, then run each
reconstructed package's verification (tsc + tests). Exits nonzero when
anything is missing or failing, so a merge round can end on this script.

Usage:  python3 scripts/verify_integration.py [--no-fetch] [--skip-tests]
"""

import argparse
import re
import subprocess
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent

# Lane branches whose tip must be an ancestor of integration.
LANE_BRANCHES = [
    "grpc-layer",
    "launch-pipeline",
    "streams-auth",
    "native-core",
    "renderer-recovery",
    "resources-recovery",
    "launch-hardening",
    "broker-events",
    "window-surface",
    "renderer-flows",
    "renderer-flows-2",
    "ci-pipeline",
    "e2e-wiring",
    "oauth-broker-main",
    "renderer-accounts",
    "native-callbacks",
    "renderer-presentation",
    "native-launch-surface",
]

# Packages to verify: (relative dir, run tsc before tests).
PACKAGES = [
    ("reconstructed/grpc", True),
    ("reconstructed/launcher", False),
    ("reconstructed/native-core", False),
    ("reconstructed/renderer", False),
    ("reconstructed/e2e", False),
]


def run(cmd: list[str], cwd: Path | None = None, check: bool = True) -> subprocess.CompletedProcess:
    result = subprocess.run(
        cmd, cwd=cwd or REPO, capture_output=True, text=True, check=False
    )
    if check and result.returncode != 0:
        sys.stderr.write(result.stdout[-2000:] + result.stderr[-2000:])
        raise SystemExit(f"command failed ({result.returncode}): {' '.join(cmd)}")
    return result


def git(*args: str, check: bool = True) -> subprocess.CompletedProcess:
    return run(["git", *args], check=check)


def ancestry_matrix() -> list[tuple[str, bool]]:
    git("fetch", "origin", "--prune")
    rows = []
    for branch in LANE_BRANCHES:
        merged = run(
            ["git", "merge-base", "--is-ancestor", f"origin/{branch}", "origin/integration"],
            check=False,
        ).returncode == 0
        rows.append((branch, merged))
    return rows


def run_tests() -> list[tuple[str, str]]:
    rows = []
    for pkg_dir, with_tsc in PACKAGES:
        pkg = REPO / pkg_dir
        if with_tsc:
            tsc = run(["npx", "tsc", "--noEmit"], cwd=pkg, check=False)
            if tsc.returncode != 0:
                rows.append((pkg_dir, "FAIL tsc"))
                continue
        test = run(["npm", "test", "--silent"], cwd=pkg, check=False)
        tail = (test.stdout + test.stderr).strip().splitlines()
        if test.returncode != 0:
            rows.append((pkg_dir, "FAIL tests"))
            sys.stderr.write("\n".join(tail[-15:]) + "\n")
        else:
            # Match only the reporter's count line ("ℹ pass 62"), never a
            # test name that happens to contain the word "pass".
            passed = next(
                (ln.strip() for ln in tail if re.search(r"pass\s+\d+\s*$", ln)), ""
            )
            rows.append((pkg_dir, f"PASS ({passed})" if passed else "PASS"))
    return rows


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--no-fetch", action="store_true", help="skip git fetch")
    parser.add_argument("--skip-tests", action="store_true", help="only check ancestry")
    args = parser.parse_args()

    if not args.no_fetch:
        rows = ancestry_matrix()
    else:
        rows = [
            (
                branch,
                run(
                    ["git", "merge-base", "--is-ancestor", f"origin/{branch}", "origin/integration"],
                    check=False,
                ).returncode == 0,
            )
            for branch in LANE_BRANCHES
        ]

    ok = True
    print("== lane branches merged into origin/integration ==")
    for branch, merged in rows:
        print(f"  {'IN ' if merged else 'MISSING'}  {branch}")
        ok = ok and merged

    if not args.skip_tests:
        print("== package verification ==")
        for pkg_dir, status in run_tests():
            print(f"  {status:<28} {pkg_dir}")
            ok = ok and status.startswith("PASS")

    print("RESULT:", "GREEN" if ok else "RED")
    raise SystemExit(0 if ok else 1)


if __name__ == "__main__":
    main()
