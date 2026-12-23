"""Regression tests for tools/progress.py.

The generator is the single source of truth behind the README badge and the
GitHub Pages dashboards: a regression here silently corrupts the published
reconstruction-percentage or, worse, publishes unexecuted "evidence". These
tests pin the metric rules (executed-checks-only numerator, floor rounding,
no-inflation validation), the path-claiming coverage check, the history
ledger upsert semantics and the full pipeline on a synthetic inventory.

Run:  python3 -m unittest discover -s tools/test
"""

import json
import sys
import tempfile
import unittest
from pathlib import Path
from unittest import mock

TOOLS_DIR = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(TOOLS_DIR))

import progress  # noqa: E402


def compile_components(raw_components):
    """Mirror the compilation main() applies before use."""
    components = []
    for raw in raw_components:
        component = dict(raw)
        component["_include"] = [progress.glob_to_regex(p) for p in raw.get("paths", [])]
        component["_exclude"] = [progress.glob_to_regex(p) for p in raw.get("exclude_paths", [])]
        component["_updated"] = raw.get("state_updated_utc", "2026-12-17")
        components.append(component)
    return components


def make_component(**overrides):
    component = {
        "id": "comp",
        "name": "Component",
        "group": "Group",
        "role": "engineering",
        "summary": "Summary.",
        "recovery": "recovered",
        "implementation": "reconstructed",
        "verification": "tested",
        "confidence": "high",
        "paths": ["src/**"],
        "outstanding": [],
    }
    component.update(overrides)
    return component


class GlobToRegexTests(unittest.TestCase):
    def test_exact_file_matches_only_itself(self):
        regex = progress.glob_to_regex("README.md")
        self.assertTrue(regex.match("README.md"))
        self.assertFalse(regex.match("docs/README.md"))
        self.assertFalse(regex.match("README.md.bak"))

    def test_trailing_slash_is_stripped(self):
        self.assertTrue(progress.glob_to_regex("docs/").match("docs"))

    def test_single_star_is_one_level(self):
        regex = progress.glob_to_regex("reconstructed/launcher/*.ts")
        self.assertTrue(regex.match("reconstructed/launcher/main.ts"))
        self.assertFalse(regex.match("reconstructed/launcher/src/main.ts"))
        self.assertFalse(regex.match("reconstructed/launcher/main.js"))

    def test_trailing_globstar_matches_nested_files(self):
        regex = progress.glob_to_regex("reconstructed/**")
        self.assertTrue(regex.match("reconstructed/a.ts"))
        self.assertTrue(regex.match("reconstructed/deep/nested/a.ts"))
        self.assertFalse(regex.match("reconstructed"))
        self.assertFalse(regex.match("recovered/reconstructed/a.ts"))

    def test_mid_pattern_globstar_spans_zero_or_more_dirs(self):
        regex = progress.glob_to_regex("a/**/b")
        self.assertTrue(regex.match("a/b"))
        self.assertTrue(regex.match("a/x/b"))
        self.assertTrue(regex.match("a/x/y/b"))
        self.assertFalse(regex.match("a/b/c"))

    def test_dots_are_literal(self):
        regex = progress.glob_to_regex("a.b/c")
        self.assertTrue(regex.match("a.b/c"))
        self.assertFalse(regex.match("axb/c"))


class ClaimFileTests(unittest.TestCase):
    def test_first_match_wins(self):
        components = compile_components([
            make_component(id="wide", paths=["src/**"]),
            make_component(id="narrow", paths=["src/special/**"]),
        ])
        self.assertEqual(progress.claim_file("src/special/file.ts", components), "wide")

    def test_exclude_rejects_even_when_include_matches(self):
        components = compile_components([
            make_component(id="owner", paths=["scripts/**"],
                           exclude_paths=["scripts/generated/**"]),
            make_component(id="fallback", paths=["scripts/generated/**"]),
        ])
        self.assertEqual(progress.claim_file("scripts/generated/out.py", components), "fallback")
        self.assertEqual(progress.claim_file("scripts/manual.py", components), "owner")

    def test_unclaimed_returns_none(self):
        components = compile_components([make_component(id="owner", paths=["src/**"])])
        self.assertIsNone(progress.claim_file("orphan.txt", components))


class BadgeTests(unittest.TestCase):
    def test_floor_never_inflates(self):
        self.assertIn(">66%</tspan>", progress.render_progress_badge(2, 3))

    def test_exact_percentage(self):
        badge = progress.render_progress_badge(1, 4)
        self.assertIn(">25%</tspan>", badge)

    def test_zero_denominator_renders_na(self):
        badge = progress.render_progress_badge(0, 0)
        self.assertIn(">n/a</tspan>", badge)
        self.assertIn("reconstruction progress: n/a", badge)

    def test_output_is_deterministic(self):
        self.assertEqual(
            progress.render_progress_badge(5, 9),
            progress.render_progress_badge(5, 9),
        )

    def test_badge_is_wellformed_svg(self):
        badge = progress.render_progress_badge(5, 9)
        self.assertTrue(badge.startswith('<svg xmlns="http://www.w3.org/2000/svg"'))
        self.assertTrue(badge.endswith("</svg>\n"))
        self.assertIn('height="20"', badge)
        self.assertIn('aria-label="reconstruction progress: 55%"', badge)

    def test_wider_value_text_grows_the_badge(self):
        short = progress.render_progress_badge(1, 2)   # "50%"
        long = progress.render_progress_badge(1, 1)    # "100%"
        self.assertLess(int(short.split("width=")[1].split()[0].strip('"')),
                        int(long.split("width=")[1].split()[0].strip('"')))


class CollectTestResultsTests(unittest.TestCase):
    manifest = {
        "recorded_utc": "2026-12-01",
        "commit": "recordedcommit",
        "packages": {
            "pkg-a": {"pass": 10, "fail": 0, "skipped": 2},
            "pkg-b": {"pass": 5, "fail": 0, "skipped": 0},
        },
    }

    def test_recorded_manifest_alone(self):
        packages = progress.collect_test_results(self.manifest, None, "head", "2026-12-17")
        self.assertEqual(set(packages), {"pkg-a", "pkg-b"})
        self.assertEqual(packages["pkg-a"]["pass"], 10)
        self.assertEqual(packages["pkg-a"]["skipped"], 2)
        self.assertEqual(packages["pkg-a"]["executed_utc"], "2026-12-01")
        self.assertEqual(packages["pkg-a"]["commit"], "recordedcommit")
        self.assertIn("recorded", packages["pkg-a"]["evidence"])

    def test_live_results_override_the_manifest(self):
        with tempfile.TemporaryDirectory() as live_dir:
            live_path = str(Path(live_dir) / "live.json")
            Path(live_path).write_text(json.dumps(
                {"packages": {"pkg-a": {"pass": 99, "fail": 0, "skipped": 0}}}))
            packages = progress.collect_test_results(
                self.manifest, live_path, "livecommit", "2026-12-17")
        self.assertEqual(packages["pkg-a"]["pass"], 99)
        self.assertEqual(packages["pkg-a"]["executed_utc"], "2026-12-17")
        self.assertEqual(packages["pkg-a"]["commit"], "livecommit")
        self.assertIn("executed during this progress run", packages["pkg-a"]["evidence"])

    def test_recorded_entries_fill_packages_missing_from_live(self):
        with tempfile.TemporaryDirectory() as live_dir:
            live_path = str(Path(live_dir) / "live.json")
            Path(live_path).write_text(json.dumps(
                {"packages": {"pkg-a": {"pass": 99, "fail": 0, "skipped": 0}}}))
            packages = progress.collect_test_results(
                self.manifest, live_path, "livecommit", "2026-12-17")
        self.assertEqual(packages["pkg-b"]["pass"], 5)
        self.assertEqual(packages["pkg-b"]["commit"], "recordedcommit")

    def test_missing_skipped_defaults_to_zero(self):
        packages = progress.collect_test_results(
            {"packages": {"p": {"pass": 1, "fail": 0}}}, None, "c", "2026-12-17")
        self.assertEqual(packages["p"]["skipped"], 0)

    def test_empty_manifest_without_live_fails(self):
        with self.assertRaises(SystemExit):
            progress.collect_test_results({"packages": {}}, None, "c", "2026-12-17")


class UpdateHistoryTests(unittest.TestCase):
    def snapshot(self, commit, date, tests_pass):
        return {
            "commit": commit,
            "date_utc": date,
            "reconstructed_tested": 3,
            "tests_pass": tests_pass,
        }

    def test_new_commit_appends_sorted(self):
        history = {"snapshots": [self.snapshot("mmm", "2026-12-17", 5)]}
        history, daily = progress.update_history(history, self.snapshot("aaa", "2026-12-16", 4))
        self.assertEqual([entry["commit"] for entry in history["snapshots"]], ["aaa", "mmm"])
        self.assertEqual(len(daily), 2)

    def test_same_commit_upserts_instead_of_duplicating(self):
        history = {"snapshots": [self.snapshot("aaa", "2026-12-16", 4)]}
        history, _ = progress.update_history(history, self.snapshot("aaa", "2026-12-16", 9))
        self.assertEqual(len(history["snapshots"]), 1)
        self.assertEqual(history["snapshots"][0]["tests_pass"], 9)

    def test_schema_version_defaults_to_one(self):
        history, _ = progress.update_history({"snapshots": []}, self.snapshot("aaa", "2026-12-16", 1))
        self.assertEqual(history["schema_version"], 1)

    def test_daily_series_takes_last_snapshot_per_date(self):
        history = {"snapshots": []}
        history, _ = progress.update_history(history, self.snapshot("aaa", "2026-12-16", 1))
        history, _ = progress.update_history(history, self.snapshot("zzz", "2026-12-16", 2))
        _, daily = progress.update_history(history, self.snapshot("bbb", "2026-12-17", 3))
        self.assertEqual([entry["commit"] for entry in daily], ["zzz", "bbb"])


class DaysSinceTests(unittest.TestCase):
    def test_future_date_clamps_to_zero(self):
        self.assertEqual(progress.days_since("2026-12-20", "2026-12-17"), 0)

    def test_positive_delta(self):
        self.assertEqual(progress.days_since("2026-12-15", "2026-12-17"), 2)


class ValidateFailureTests(unittest.TestCase):
    def base_snapshot(self):
        return {
            "date_utc": "2026-12-17",
            "reconstruction_progress": {"numerator": 1, "denominator": 1},
            "verified_components": 1,
            "component_total": 1,
            "tests_fail": 0,
        }

    def components(self):
        return compile_components([make_component()])

    def test_unclaimed_files_fail_coverage(self):
        with self.assertRaises(SystemExit) as ctx:
            progress.validate(self.base_snapshot(), self.components(), ["orphan.txt"], {}, {})
        self.assertIn("coverage check failed", str(ctx.exception))

    def test_unknown_verification_state_fails(self):
        bad = compile_components([make_component(verification="invented-state")])
        with self.assertRaises(SystemExit) as ctx:
            progress.validate(self.base_snapshot(), bad, [], {}, {})
        self.assertIn("unknown verification state", str(ctx.exception))

    def test_unknown_recovery_state_fails(self):
        bad = compile_components([make_component(recovery="guessed")])
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), bad, [], {}, {})

    def test_unknown_implementation_state_fails(self):
        bad = compile_components([make_component(implementation="done")])
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), bad, [], {}, {})

    def test_unknown_role_fails(self):
        bad = compile_components([make_component(role="sideline")])
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), bad, [], {}, {})

    def test_numerator_above_denominator_fails(self):
        snapshot = self.base_snapshot()
        snapshot["reconstruction_progress"]["numerator"] = 2
        with self.assertRaises(SystemExit):
            progress.validate(snapshot, self.components(), [], {}, {})

    def test_failing_suites_are_never_published(self):
        snapshot = self.base_snapshot()
        snapshot["tests_fail"] = 1
        with self.assertRaises(SystemExit) as ctx:
            progress.validate(snapshot, self.components(), [], {}, {})
        self.assertIn("failures", str(ctx.exception))

    def test_live_run_with_zero_executed_tests_fails(self):
        packages = {"pkg": {"pass": 0, "fail": 0, "skipped": 0,
                            "evidence": "executed during this progress run"}}
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), self.components(), [], packages, {})

    def test_duplicate_history_commit_key_fails(self):
        history = {"snapshots": [
            {"commit": "aaa", "date_utc": "2026-12-16", "reconstructed_tested": 1, "tests_pass": 1},
            {"commit": "aaa", "date_utc": "2026-12-17", "reconstructed_tested": 1, "tests_pass": 1},
        ]}
        with self.assertRaises(SystemExit) as ctx:
            progress.validate(self.base_snapshot(), self.components(), [], {}, history)
        self.assertIn("duplicate commit key", str(ctx.exception))

    def test_history_entry_missing_field_fails(self):
        history = {"snapshots": [{"commit": "aaa", "date_utc": "2026-12-16"}]}
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), self.components(), [], {}, history)

    def test_malformed_history_date_fails(self):
        history = {"snapshots": [
            {"commit": "aaa", "date_utc": "December 2026", "reconstructed_tested": 1, "tests_pass": 1},
        ]}
        with self.assertRaises(SystemExit):
            progress.validate(self.base_snapshot(), self.components(), [], {}, history)

    def test_valid_inputs_pass(self):
        history = {"snapshots": [
            {"commit": "aaa", "date_utc": "2026-12-16", "reconstructed_tested": 1, "tests_pass": 1},
        ]}
        packages = {"pkg": {"pass": 3, "fail": 0, "skipped": 0, "evidence": "recorded"}}
        progress.validate(self.base_snapshot(), self.components(), [], packages, history)


class BuildSnapshotTests(unittest.TestCase):
    def test_metric_rules_engineering_only_and_executed_only(self):
        inventory = {"schema_version": 3, "updated_utc": "2026-12-17"}
        verification = {"gate": {"lanes_tracked": 17, "result": "GREEN"}, "packages": {}}
        packages = {"pkg": {"pass": 7, "fail": 0, "skipped": 1,
                            "executed_utc": "2026-12-17", "commit": "c", "evidence": "recorded"}}
        components = compile_components([
            make_component(id="counts", implementation="reconstructed", verification="tested"),
            make_component(id="blocked", implementation="reconstructed", verification="blocked"),
            make_component(id="partial", implementation="partial", verification="tested"),
            make_component(id="reference", role="reference"),
            make_component(id="process", role="process"),
        ])
        snapshot, freshness, state_counts, outstanding, blocked, verified = progress.build_snapshot(
            inventory, verification, packages, components, [], "2026-12-17", "commit")
        # Only engineering components count, and only executed checks.
        self.assertEqual(snapshot["reconstruction_progress"], {"numerator": 1, "denominator": 3})
        self.assertEqual(snapshot["engineering_total"], 3)
        self.assertEqual(snapshot["component_total"], 5)
        # verified_components counts every role, not only engineering.
        self.assertEqual(snapshot["verified_components"], 4)
        self.assertEqual(snapshot["tests_pass"], 7)
        self.assertEqual(snapshot["tests_skipped"], 1)
        self.assertEqual(snapshot["lanes_tracked"], 17)
        self.assertEqual(snapshot["gate_result"], "GREEN")
        self.assertEqual(state_counts["blocked"], 1)
        self.assertEqual(blocked, ["blocked"])

    def test_freshness_uses_agents_metadata(self):
        inventory = {"schema_version": 1, "updated_utc": "2026-12-17"}
        verification = {"gate": {}, "packages": {}}
        packages = {"pkg": {"pass": 1, "fail": 0, "skipped": 0,
                            "executed_utc": "2026-12-17", "commit": "c", "evidence": "recorded"}}
        snapshot, freshness, *_ = progress.build_snapshot(
            inventory, verification, packages, compile_components([make_component()]),
            [], "2026-12-17", "commit")
        # The real AGENTS.md in this repository carries both dates.
        self.assertEqual(freshness["days_since_update"], freshness["days_since_review"])
        self.assertGreaterEqual(freshness["days_since_update"], 0)


class EndToEndPipelineTests(unittest.TestCase):
    """Full main() run over a synthetic inventory with the repo-coverage
    check swapped for a synthetic tree."""

    def inventory(self):
        return {
            "schema_version": 1,
            "updated_utc": "2026-12-17",
            "components": [
                make_component(id="done", paths=["src/**"], evidence=["src/README.md"]),
                make_component(id="wip", implementation="partial", verification="unverified",
                               paths=["partial/**"], outstanding=["still partial"]),
                make_component(id="ref", role="reference", implementation="not-applicable",
                               verification="behavior-verified", paths=["ref/**"]),
            ],
        }

    def manifest(self, passes=10):
        return {
            "recorded_utc": "2026-12-17",
            "commit": "basecommit",
            "gate": {"lanes_tracked": 3, "result": "GREEN"},
            "packages": {"synthetic-pkg": {"pass": passes, "fail": 0, "skipped": 1}},
        }

    def tracked_state(self):
        tracked = ["src/main.ts", "partial/wip.py", "ref/original.bin"]
        claims = {"src/main.ts": "done", "partial/wip.py": "wip", "ref/original.bin": "ref"}
        return tracked, [], claims

    def run_generator(self, tmp, commit, passes=10, date="2026-12-17", init=True):
        inv = tmp / "inventory.json"
        ver = tmp / "verification.json"
        hist = tmp / "ledger.json"
        out = tmp / "site"
        inv.write_text(json.dumps(self.inventory()))
        ver.write_text(json.dumps(self.manifest(passes)))
        if init:
            hist.write_text(json.dumps({"schema_version": 1, "snapshots": []}))
        argv = ["progress.py", "--output", str(out), "--inventory", str(inv),
                "--verification", str(ver), "--history", str(hist),
                "--commit", commit, "--date", date]
        with mock.patch.object(progress, "coverage", return_value=self.tracked_state()):
            with mock.patch.object(sys, "argv", argv):
                progress.main()
        return out, json.loads(hist.read_text())

    def setUp(self):
        self._tmp = tempfile.TemporaryDirectory()
        self.tmp = Path(self._tmp.name)

    def tearDown(self):
        self._tmp.cleanup()

    def test_pipeline_produces_consistent_site_data(self):
        out, ledger = self.run_generator(self.tmp, "abc123")
        progress_doc = json.loads((out / "progress.json").read_text())
        # One of two engineering components is reconstructed + executed-tested.
        self.assertEqual(progress_doc["cards"]["reconstruction_progress"]["numerator"], 1)
        self.assertEqual(progress_doc["cards"]["reconstruction_progress"]["denominator"], 2)
        self.assertEqual(progress_doc["cards"]["tests"]["pass"], 10)
        self.assertEqual(progress_doc["cards"]["tests"]["skipped"], 1)
        self.assertEqual(progress_doc["cards"]["gate"], {"lanes_tracked": 3, "result": "GREEN"})
        self.assertEqual(progress_doc["cards"]["coverage"], {"tracked_files": 3, "unclaimed_files": 0})
        self.assertEqual(progress_doc["commit"], "abc123")
        # Per-component file counts and evidence links carry the commit.
        by_id = {component["id"]: component for component in progress_doc["components"]}
        self.assertEqual(by_id["done"]["files"], 1)
        self.assertEqual(by_id["done"]["evidence"],
                         [f"{progress.REPO_URL}/blob/abc123/src/README.md"])
        self.assertEqual(progress_doc["outstanding"],
                         [{"component": "wip", "item": "still partial"}])
        # Badge reflects the floor percentage.
        badge = (out / "progress-badge.svg").read_text()
        self.assertIn("50%", badge)
        # The ledger recorded exactly one snapshot for the run.
        self.assertEqual(len(ledger["snapshots"]), 1)
        self.assertEqual(ledger["snapshots"][0]["commit"], "abc123")

    def test_rerun_same_commit_refreshes_its_snapshot(self):
        _, ledger = self.run_generator(self.tmp, "abc123", passes=10)
        _, ledger = self.run_generator(self.tmp, "abc123", passes=12)
        self.assertEqual(len(ledger["snapshots"]), 1)
        self.assertEqual(ledger["snapshots"][0]["tests_pass"], 12)

    def test_second_commit_same_date_collapses_in_daily_series(self):
        _, ledger = self.run_generator(self.tmp, "abc123")
        out, ledger = self.run_generator(self.tmp, "def456", init=False)
        self.assertEqual(len(ledger["snapshots"]), 2)
        history_doc = json.loads((out / "history.json").read_text())
        self.assertEqual(len(history_doc["daily_series"]), 1)
        self.assertEqual(history_doc["daily_series"][0]["commit"], "def456")

    def test_unclaimed_tree_fails_the_run(self):
        inv = self.tmp / "inventory.json"
        ver = self.tmp / "verification.json"
        hist = self.tmp / "ledger.json"
        inv.write_text(json.dumps(self.inventory()))
        ver.write_text(json.dumps(self.manifest()))
        hist.write_text(json.dumps({"schema_version": 1, "snapshots": []}))
        argv = ["progress.py", "--output", str(self.tmp / "site"), "--inventory", str(inv),
                "--verification", str(ver), "--history", str(hist),
                "--commit", "abc123", "--date", "2026-12-17"]
        tracked, _, claims = self.tracked_state()
        with mock.patch.object(progress, "coverage",
                               return_value=(tracked + ["orphan.txt"], ["orphan.txt"], claims)):
            with mock.patch.object(sys, "argv", argv):
                with self.assertRaises(SystemExit) as ctx:
                    progress.main()
        self.assertIn("coverage check failed", str(ctx.exception))
        # Nothing was published.
        self.assertFalse((self.tmp / "site" / "progress.json").exists())


if __name__ == "__main__":
    unittest.main()
