#!/usr/bin/env python3
"""Deterministic progress data generator for the WingClient reconstruction.

Reads the evidence-based component inventory (tools/component_inventory.json),
the recorded verification results (tools/verification.json, overridden by a
live test-results file when provided), the AGENTS.md maintenance metadata and
the historical snapshot ledger (tools/history.json), validates everything, and
emits the current progress document plus the site data consumed by the
dashboards.

Metric rules (enforced, not advisory):
- No LOC, file-count, commit-count or generated-code-volume proxies. Files are
  counted only by the coverage check, which requires every tracked file to be
  claimed by exactly one inventory component.
- Reconstruction progress counts engineering components whose implementation is
  reconstructed AND whose verification is an executed check (tested or
  behavior-verified). Partial implementations and blocked verifications stay in
  the denominator and out of the numerator.
- A test total is only ever reported from an executed run: either the live
  results captured in the same run, or a recorded manifest entry with its date
  and commit. Nothing is inferred.

Outputs:
- <output>/progress.json       current machine-readable progress (site data)
- <output>/history.json        snapshot ledger plus the derived daily series
- <output>/progress-badge.svg  reconstruction-progress badge consumed by the README
"""

import argparse
import json
import re
import subprocess
import sys
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
REPO_URL = f"https://github.com/{__import__('os').environ.get('GITHUB_REPOSITORY', 'ZaminMC/WingClient')}"
DEFAULT_BRANCH = "integration"

RECOVERY_LADDER = ["not-applicable", "unknown", "discovered", "analyzed", "recovered"]
IMPLEMENTATION_LADDER = ["not-applicable", "not-started", "stubbed", "partial", "reconstructed"]
VERIFICATION_LADDER = ["not-applicable", "unverified", "blocked", "static-analysis-only", "tested", "behavior-verified"]
EXECUTED_VERIFICATION = {"tested", "behavior-verified"}
ROLES = {"engineering", "reference", "process"}
DATE_RE = re.compile(r"^\d{4}-\d{2}-\d{2}$")

# Reconstruction progress numerator/denominator rules.
PROGRESS_IMPLEMENTATION = "reconstructed"
PROGRESS_VERIFICATION = EXECUTED_VERIFICATION


def fail(message):
    raise SystemExit(f"progress: {message}")


def utc_today():
    return datetime.now(timezone.utc).strftime("%Y-%m-%d")


def git(*args):
    result = subprocess.run(["git", "-C", str(ROOT), *args], capture_output=True)
    if result.returncode:
        fail(f"git {' '.join(args)} failed: {result.stderr.decode(errors='replace').strip()}")
    return result.stdout.decode().strip()


def load_json(path):
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except FileNotFoundError:
        fail(f"required input missing: {path}")
    except json.JSONDecodeError as error:
        fail(f"invalid JSON in {path}: {error}")


def dump_json(path, data):
    path.write_text(json.dumps(data, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def glob_to_regex(pattern):
    pattern = pattern.strip("/")
    if pattern.endswith("/**"):
        # Trailing **: everything under the directory, including nested files.
        return re.compile(f"^{re.escape(pattern[:-3])}/.*$")
    parts = pattern.split("/")
    regex = ""
    for index, part in enumerate(parts):
        if part == "**":
            regex += "(?:[^/]+/)*"
        else:
            escaped = re.escape(part).replace(r"\*", "[^/]+")
            regex += escaped
            if index < len(parts) - 1:
                regex += "/"
    return re.compile(f"^{regex}$")


def claim_file(tracked, components):
    """First-match attribution; a component with exclude_paths rejects a file
    even when another pattern of the same component would claim it."""
    for component in components:
        claimed = any(regex.match(tracked) for regex in component["_include"])
        excluded = any(regex.match(tracked) for regex in component["_exclude"])
        if claimed and not excluded:
            return component["id"]
    return None


def coverage(components):
    tracked = [line for line in git("ls-files").splitlines() if line]
    unclaimed = []
    claims = {}
    for tracked_path in tracked:
        owner = claim_file(tracked_path, components)
        if owner is None:
            unclaimed.append(tracked_path)
        else:
            claims[tracked_path] = owner
    return tracked, unclaimed, claims


def agents_metadata():
    text = (ROOT / "AGENTS.md").read_text(encoding="utf-8")
    updated = re.search(r"^- Last updated:\s*(\d{4}-\d{2}-\d{2})", text, re.M)
    reviewed = re.search(r"^- Last reviewed:\s*(\d{4}-\d{2}-\d{2})", text, re.M)
    if not updated or not reviewed:
        fail("AGENTS.md is missing the 'Last updated' / 'Last reviewed' metadata block")
    return updated.group(1), reviewed.group(1)


def days_since(date_iso, today):
    delta = (datetime.fromisoformat(today) - datetime.fromisoformat(date_iso)).days
    return max(delta, 0)


def collect_test_results(manifest, live_path, commit, today):
    """Live results (executed in this run) override the recorded manifest.
    Every reported count carries the evidence of when it was executed."""
    packages = {}
    if live_path:
        live = load_json(Path(live_path))
        for name, result in live.get("packages", {}).items():
            packages[name] = {
                "pass": int(result["pass"]),
                "fail": int(result["fail"]),
                "skipped": int(result.get("skipped", 0)),
                "executed_utc": today,
                "commit": commit,
                "evidence": "executed during this progress run",
            }
        recorded = manifest.get("packages", {})
        for name, result in recorded.items():
            if name not in packages:
                packages[name] = {
                    "pass": int(result["pass"]),
                    "fail": int(result["fail"]),
                    "skipped": int(result.get("skipped", 0)),
                    "executed_utc": manifest.get("recorded_utc", "unknown"),
                    "commit": manifest.get("commit", "unknown"),
                    "evidence": "recorded verification manifest (not re-executed in this run)",
                }
    else:
        for name, result in manifest.get("packages", {}).items():
            packages[name] = {
                "pass": int(result["pass"]),
                "fail": int(result["fail"]),
                "skipped": int(result.get("skipped", 0)),
                "executed_utc": manifest.get("recorded_utc", "unknown"),
                "commit": manifest.get("commit", "unknown"),
                "evidence": "recorded verification manifest (not re-executed in this run)",
            }
    if not packages:
        fail("no test results available: verification manifest is empty and no live results were provided")
    return packages


def build_snapshot(inventory, verification, packages, components, unclaimed, today, commit):
    engineering = [c for c in components if c["role"] == "engineering"]
    numerator = [
        c for c in engineering
        if c["implementation"] == PROGRESS_IMPLEMENTATION and c["verification"] in PROGRESS_VERIFICATION
    ]
    state_counts = {}
    for component in components:
        state_counts[component["verification"]] = state_counts.get(component["verification"], 0) + 1
    verified_components = sum(1 for c in components if c["verification"] in EXECUTED_VERIFICATION)
    outstanding = [(c["id"], item) for c in components for item in c.get("outstanding", [])]
    blocked = [
        c["id"] for c in components
        if c["verification"] == "blocked"
    ]
    gate = verification.get("gate", {})
    totals = {
        "pass": sum(p["pass"] for p in packages.values()),
        "fail": sum(p["fail"] for p in packages.values()),
        "skipped": sum(p["skipped"] for p in packages.values()),
    }
    agents_updated, agents_reviewed = agents_metadata()
    commits_since_update = git("log", "--format=%H", f"--since={agents_updated}T00:00:00+00:00").split()
    snapshot = {
        "date_utc": today,
        "commit": commit,
        "inventory_schema_version": inventory["schema_version"],
        "component_total": len(components),
        "engineering_total": len(engineering),
        "reconstruction_progress": {
            "numerator": len(numerator),
            "denominator": len(engineering),
        },
        "reconstructed_tested": len(numerator),
        "verified_components": verified_components,
        "tests_pass": totals["pass"],
        "tests_fail": totals["fail"],
        "tests_skipped": totals["skipped"],
        "lanes_tracked": int(gate.get("lanes_tracked", 0)),
        "gate_result": gate.get("result", "unknown"),
        "outstanding_items": len(outstanding),
        "blocked_components": len(blocked),
        "agents_last_updated": agents_updated,
        "agents_last_reviewed": agents_reviewed,
    }
    freshness = {
        "last_updated": agents_updated,
        "last_reviewed": agents_reviewed,
        "days_since_update": days_since(agents_updated, today),
        "days_since_review": days_since(agents_reviewed, today),
        "commits_since_last_update": len(commits_since_update),
    }
    return snapshot, freshness, state_counts, outstanding, blocked, verified_components


def validate(snapshot, components, unclaimed, packages, history):
    # Coverage: every tracked file claimed by exactly one component.
    if unclaimed:
        fail("coverage check failed, unclaimed tracked files (add them to the inventory):\n  "
             + "\n  ".join(unclaimed[:40])
             + (f"\n  ... and {len(unclaimed) - 40} more" if len(unclaimed) > 40 else ""))
    # State ladders only contain known values.
    for component in components:
        if component["recovery"] not in RECOVERY_LADDER:
            fail(f"component {component['id']}: unknown recovery state {component['recovery']}")
        if component["implementation"] not in IMPLEMENTATION_LADDER:
            fail(f"component {component['id']}: unknown implementation state {component['implementation']}")
        if component["verification"] not in VERIFICATION_LADDER:
            fail(f"component {component['id']}: unknown verification state {component['verification']}")
        if component["role"] not in ROLES:
            fail(f"component {component['id']}: unknown role {component['role']}")
        if not DATE_RE.match(component.get("_updated", snapshot["date_utc"])):
            fail(f"component {component['id']}: invalid state date")
    # Metric sanity: counts can never exceed their totals.
    progress = snapshot["reconstruction_progress"]
    if progress["numerator"] > progress["denominator"]:
        fail("reconstruction progress numerator exceeds its denominator")
    if snapshot["verified_components"] > snapshot["component_total"]:
        fail("verified component count exceeds the component total")
    totals = snapshot
    if totals["tests_fail"] > 0:
        # Failures are reported honestly, but generation must not publish a
        # dashboard that presents a failing suite as progress.
        fail("executed test results contain failures; fix the suites before publishing progress")
    for name, package in packages.items():
        if "executed during this progress run" in package["evidence"] and package["pass"] == 0 and package["fail"] == 0:
            fail(f"{name}: the live run executed but recorded zero tests; the summary parsing failed")
    # History entries must be well-formed and unique per commit.
    seen = set()
    for entry in history.get("snapshots", []):
        key = entry.get("commit")
        if not key or key in seen:
            fail(f"history ledger has a missing or duplicate commit key: {key}")
        seen.add(key)
        for field in ("date_utc", "reconstructed_tested", "tests_pass"):
            if field not in entry:
                fail(f"history entry {key} is missing {field}")
        if not DATE_RE.match(entry["date_utc"]):
            fail(f"history entry {key} has a malformed date: {entry['date_utc']}")


def update_history(history, snapshot):
    """Upsert by commit SHA: a re-run for the same commit refreshes its entry
    (latest data for that commit), new commits append. The daily series in the
    site data takes the last snapshot per UTC date."""
    snapshots = [entry for entry in history.get("snapshots", []) if entry.get("commit") != snapshot["commit"]]
    snapshots.append(snapshot)
    snapshots.sort(key=lambda entry: (entry["date_utc"], entry["commit"]))
    history["schema_version"] = history.get("schema_version", 1)
    history["snapshots"] = snapshots
    daily = {}
    for entry in snapshots:
        daily[entry["date_utc"]] = entry
    return history, [daily[date] for date in sorted(daily)]


def component_site_data(components, claims, commit, today):
    ref = f"{REPO_URL}/blob/{commit}/"
    rendered = []
    counts = {}
    for component in components:
        owned = [path for path, owner in claims.items() if owner == component["id"]]
        rendered.append({
            "id": component["id"],
            "name": component["name"],
            "group": component["group"],
            "role": component["role"],
            "summary": component["summary"],
            "recovery": component["recovery"],
            "implementation": component["implementation"],
            "verification": component["verification"],
            "confidence": component["confidence"],
            "files": len(owned),
            "evidence": [ref + path for path in component.get("evidence", [])],
            "outstanding": component.get("outstanding", []),
            "state_updated_utc": component.get("_updated", today),
        })
        counts[component["group"]] = counts.get(component["group"], 0) + 1
    return rendered, counts


# Approximate DejaVu Sans 11px advance widths for badge text measurement. The
# badge renders the same font stack as the native GitHub workflow badges so the
# README badge row looks uniform; padding stays generous so text never clips.
_BADGE_DEFAULT_WIDTH = 6.9
_BADGE_CHAR_WIDTHS = {
    " ": 3.5, ".": 3.5, ",": 3.5, ":": 3.5, "-": 4.2,
    "i": 3.2, "j": 3.2, "l": 3.2, "1": 7.0,
    "f": 4.0, "r": 4.6, "t": 4.4, "%": 10.2, "/": 4.4,
}


def _badge_text_width(text):
    return sum(_BADGE_CHAR_WIDTHS.get(char, _BADGE_DEFAULT_WIDTH) for char in text)


def render_progress_badge(numerator, denominator):
    """Deterministic reconstruction-progress badge, geometry matched to the
    native GitHub workflow badges (20px tall, 3px radius, same gradients)."""
    if denominator > 0:
        percent = 100 * numerator // denominator  # floor: never inflate
        value = f"{percent}%"
        label_text = f"reconstruction progress: {value}"
    else:
        value = "n/a"
        label_text = "reconstruction progress: n/a"
    label = "reconstruction progress"
    label_w = round(_badge_text_width(label) + 20)
    value_w = round(_badge_text_width(value) + 16)
    total = label_w + value_w
    mid_label = label_w / 2
    inner = value_w - 3.061
    return (
        f'<svg xmlns="http://www.w3.org/2000/svg" width="{total}" height="20" '
        f'role="img" aria-label="{label_text}">\n'
        f"  <title>{label_text}</title>\n"
        f"  <defs>\n"
        f'    <linearGradient id="badge-label-fill" x1="50%" y1="0%" x2="50%" y2="100%">\n'
        f'      <stop stop-color="#444D56" offset="0%"></stop>\n'
        f'      <stop stop-color="#24292E" offset="100%"></stop>\n'
        f"    </linearGradient>\n"
        f'    <linearGradient id="badge-value-fill" x1="50%" y1="0%" x2="50%" y2="100%">\n'
        f'      <stop stop-color="#0E7BD6" offset="0%"></stop>\n'
        f'      <stop stop-color="#0969DA" offset="100%"></stop>\n'
        f"    </linearGradient>\n"
        f"  </defs>\n"
        f'  <g fill="none" fill-rule="evenodd">\n'
        f'    <g font-family="\'DejaVu Sans\',Verdana,Geneva,sans-serif" font-size="11">\n'
        f'      <path id="badge-label-bg" d="M0,3 C0,1.3431 1.3431,0 3,0 L{label_w},0 '
        f'L{label_w},20 L3,20 C1.3431,20 0,18.6569 0,17 L0,3 Z" '
        f'fill="url(#badge-label-fill)" fill-rule="nonzero"></path>\n'
        f'      <text fill="#010101" fill-opacity=".3">\n'
        f'        <tspan x="{mid_label}" y="15" text-anchor="middle" aria-hidden="true">{label}</tspan>\n'
        f"      </text>\n"
        f'      <text fill="#FFFFFF">\n'
        f'        <tspan x="{mid_label}" y="14" text-anchor="middle">{label}</tspan>\n'
        f"      </text>\n"
        f"    </g>\n"
        f'    <g transform="translate({label_w})" font-family="\'DejaVu Sans\',Verdana,Geneva,sans-serif" font-size="11">\n'
        f'      <path d="M0 0h{inner}C{value_w - 1.371} 0 {value_w} 1.343 {value_w} 3v14'
        f'c0 1.657-1.371 3-3.061 3H0V0z" id="badge-value-bg" '
        f'fill="url(#badge-value-fill)" fill-rule="nonzero"></path>\n'
        f'      <text fill="#010101" fill-opacity=".3" aria-hidden="true">\n'
        f'        <tspan x="{value_w / 2}" y="15" text-anchor="middle">{value}</tspan>\n'
        f"      </text>\n"
        f'      <text fill="#FFFFFF">\n'
        f'        <tspan x="{value_w / 2}" y="14" text-anchor="middle">{value}</tspan>\n'
        f"      </text>\n"
        f"    </g>\n"
        f"  </g>\n"
        f"</svg>\n"
    )


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", default=str(ROOT / "docs"), help="site output directory")
    parser.add_argument("--inventory", default=str(ROOT / "tools/component_inventory.json"))
    parser.add_argument("--verification", default=str(ROOT / "tools/verification.json"))
    parser.add_argument("--history", default=str(ROOT / "tools/history.json"))
    parser.add_argument("--test-results", help="live test results JSON (executed during this run)")
    parser.add_argument("--commit", help="commit SHA recorded on the snapshot (default: git HEAD)")
    parser.add_argument("--date", help="UTC date recorded on the snapshot (default: today)")
    args = parser.parse_args()

    commit = args.commit or git("rev-parse", "HEAD")
    today = args.date or utc_today()
    if not DATE_RE.match(today):
        fail(f"--date must be YYYY-MM-DD, got {today}")

    inventory = load_json(Path(args.inventory))
    verification = load_json(Path(args.verification))
    history = load_json(Path(args.history)) if Path(args.history).exists() else {"schema_version": 1, "snapshots": []}

    components = []
    for raw in inventory.get("components", []):
        component = dict(raw)
        component["_include"] = [glob_to_regex(p) for p in raw.get("paths", [])]
        component["_exclude"] = [glob_to_regex(p) for p in raw.get("exclude_paths", [])]
        component["_updated"] = raw.get("state_updated_utc", inventory.get("updated_utc", today))
        components.append(component)
    if not components:
        fail("component inventory is empty")

    packages = collect_test_results(verification, args.test_results, commit, today)
    tracked, unclaimed, claims = coverage(components)
    snapshot, freshness, state_counts, outstanding, blocked, verified = build_snapshot(
        inventory, verification, packages, components, unclaimed, today, commit)

    history, daily_series = update_history(history, snapshot)
    validate(snapshot, components, unclaimed, packages, history)

    rendered, group_counts = component_site_data(components, claims, commit, today)
    progress_doc = {
        "schema_version": 1,
        "generated_utc": f"{today}T{datetime.now(timezone.utc).strftime('%H:%M:%S')}Z",
        "commit": commit,
        "branch": DEFAULT_BRANCH,
        "repository": REPO_URL,
        "definitions": {
            "reconstruction_progress": (
                "Share of engineering components whose implementation state is 'reconstructed' and whose "
                "verification state is an executed check ('tested' or 'behavior-verified'). Partial "
                "implementations and blocked verifications stay in the denominator. Reference and process "
                "components are tracked but do not enter this percentage."),
            "recovery": " > ".join(RECOVERY_LADDER),
            "implementation": " > ".join(IMPLEMENTATION_LADDER),
            "verification": " + ".join(VERIFICATION_LADDER),
            "verification_note": (
                "'tested' means executed suites; 'behavior-verified' means executed comparison against the "
                "original reference or executed CI gate; 'blocked' means an identified dependency prevents "
                "verification; 'static-analysis-only' means evidence exists but nothing executed."),
            "no_proxies": (
                "Percentages never use LOC, file counts, commit counts or generated-code volume. File counts "
                "appear only as per-component scope and in the coverage check, which requires every tracked "
                "file to be claimed by exactly one component."),
            "historical_comparability": (
                "History entries record the inventory totals they were measured against. When totals change, "
                "the dashboards mark the series as not directly comparable across that boundary."),
        },
        "cards": {
            "reconstruction_progress": {
                "numerator": snapshot["reconstruction_progress"]["numerator"],
                "denominator": snapshot["reconstruction_progress"]["denominator"],
                "label": "engineering components reconstructed and executed-tested",
            },
            "component_total": len(components),
            "verified_components": verified,
            "tests": {
                "pass": snapshot["tests_pass"],
                "fail": snapshot["tests_fail"],
                "skipped": snapshot["tests_skipped"],
                "packages": packages,
            },
            "gate": {
                "lanes_tracked": snapshot["lanes_tracked"],
                "result": snapshot["gate_result"],
            },
            "outstanding_items": len(outstanding),
            "blocked_components": blocked,
            "agents_md": freshness,
            "coverage": {
                "tracked_files": len(tracked),
                "unclaimed_files": len(unclaimed),
            },
        },
        "state_counts": state_counts,
        "groups": group_counts,
        "components": rendered,
        "outstanding": [{"component": cid, "item": item} for cid, item in outstanding],
        "potential_progress": {
            "included": False,
            "reason": (
                "The reconstruction merges lane branches directly; there is no pull-request-based workflow "
                "(0 open PRs at generation time), so no reliable potential-progress estimate exists. "
                "Omitted rather than invented."),
        },
        "agents_md_freshness": freshness,
    }

    history_doc = {
        "schema_version": history["schema_version"],
        "generated_utc": progress_doc["generated_utc"],
        "snapshots": history["snapshots"],
        "daily_series": daily_series,
        "comparability": (
            "Each entry records the inventory totals it was measured against "
            "(component_total, engineering_total, inventory_schema_version). Values measured against "
            "different totals are marked incomparable by the dashboards."),
    }

    out = Path(args.output)
    out.mkdir(parents=True, exist_ok=True)
    dump_json(out / "progress.json", progress_doc)
    dump_json(out / "history.json", history_doc)
    (out / "progress-badge.svg").write_text(
        render_progress_badge(
            snapshot["reconstruction_progress"]["numerator"],
            snapshot["reconstruction_progress"]["denominator"]),
        encoding="utf-8")

    # Keep tools/history.json as the persistent ledger.
    ledger = Path(args.history)
    if ledger.resolve() != (out / "history.json").resolve():
        dump_json(ledger, history)

    print(f"progress: {snapshot['reconstruction_progress']['numerator']}/{snapshot['reconstruction_progress']['denominator']} "
          f"engineering components reconstructed and tested; "
          f"{snapshot['tests_pass']} executed test passes across {len(packages)} packages; "
          f"coverage {len(tracked) - len(unclaimed)}/{len(tracked)} files claimed; "
          f"{len(history['snapshots'])} history snapshots")


if __name__ == "__main__":
    main()
