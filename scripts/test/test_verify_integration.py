"""Regression tests for scripts/verify_integration.py.

The lane gate is the coordinator's merge discipline in executable form: every
lane branch must be an ancestor of origin/integration and every package suite
must pass before a merge round ends. These tests pin the ancestry mapping,
the pass/fail parsing of the package runner (including the decoy-line rule)
and the structural integrity of the tracked lane and package lists.

Run:  python3 -m unittest discover -s scripts/test
"""

import subprocess
import sys
import unittest
from pathlib import Path
from unittest import mock

SCRIPTS_DIR = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(SCRIPTS_DIR))

import verify_integration as gate  # noqa: E402


def proc(cmd, returncode=0, stdout="", stderr=""):
    return subprocess.CompletedProcess(cmd, returncode, stdout=stdout, stderr=stderr)


class LaneListIntegrityTests(unittest.TestCase):
    def test_lane_branches_are_unique_and_clean(self):
        self.assertEqual(len(gate.LANE_BRANCHES), len(set(gate.LANE_BRANCHES)))
        for branch in gate.LANE_BRANCHES:
            self.assertTrue(branch)
            self.assertNotIn(" ", branch)

    def test_merged_lanes_are_tracked(self):
        # These lanes were merged (9114cc4, e94c8bc, native-launch-surface);
        # the gate must keep checking them so a future unmerge cannot go
        # unnoticed.
        self.assertIn("native-callbacks", gate.LANE_BRANCHES)
        self.assertIn("renderer-presentation", gate.LANE_BRANCHES)
        self.assertIn("native-launch-surface", gate.LANE_BRANCHES)

    def test_every_package_dir_exists_with_a_manifest(self):
        for pkg_dir, with_tsc in gate.PACKAGES:
            package = gate.REPO / pkg_dir
            self.assertTrue(package.is_dir(), pkg_dir)
            self.assertTrue((package / "package.json").is_file(), pkg_dir)

    def test_tsc_flags_are_declared_exactly_once(self):
        with_tsc = [pkg for pkg, flag in gate.PACKAGES if flag]
        self.assertEqual(with_tsc, ["reconstructed/grpc"])


class RunTestsParsingTests(unittest.TestCase):
    def run_gate_tests(self, npm_outputs, tsc_outputs=None):
        """Drive gate.run_tests() with scripted subprocess results keyed by
        package directory."""
        calls = []

        def fake_run(cmd, cwd=None, check=True):
            calls.append((cmd, cwd))
            cwd_name = Path(cwd).name if cwd else ""
            if cmd[1].startswith("tsc") or "tsc" in cmd[1]:
                scripted = (tsc_outputs or {}).get(cwd_name)
                return proc(cmd, scripted if scripted is not None else 0)
            scripted = npm_outputs.get(cwd_name, 0)
            stdout = npm_outputs.get(cwd_name + ":out", "")
            return proc(cmd, scripted, stdout=stdout)

        with mock.patch.object(gate, "run", side_effect=fake_run):
            rows = gate.run_tests()
        return rows, calls

    def test_pass_line_is_parsed_from_the_reporter_summary(self):
        stdout = "some test name mentioning pass words\n# pass 62\n"
        rows, _ = self.run_gate_tests({"grpc": 0, "grpc:out": stdout,
                                       "native-core": 0, "launcher": 0,
                                       "renderer": 0, "e2e": 0},
                                      tsc_outputs={"grpc": 0})
        grpc_row = next(row for row in rows if row[0] == "reconstructed/grpc")
        self.assertEqual(grpc_row[1], "PASS (# pass 62)")

    def test_decoy_line_without_trailing_count_is_not_matched(self):
        stdout = "the pass words are here\ni pass 7\n"
        rows, _ = self.run_gate_tests({"grpc": 0, "grpc:out": stdout,
                                       "native-core": 0, "launcher": 0,
                                       "renderer": 0, "e2e": 0},
                                      tsc_outputs={"grpc": 0})
        grpc_row = next(row for row in rows if row[0] == "reconstructed/grpc")
        self.assertEqual(grpc_row[1], "PASS (i pass 7)")

    def test_failing_suite_reports_fail(self):
        rows, _ = self.run_gate_tests({"grpc": 0, "native-core": 0, "launcher": 1,
                                       "renderer": 0, "e2e": 0},
                                      tsc_outputs={"grpc": 0})
        launcher_row = next(row for row in rows if row[0] == "reconstructed/launcher")
        self.assertEqual(launcher_row[1], "FAIL tests")

    def test_tsc_failure_skips_the_test_run(self):
        rows, calls = self.run_gate_tests({"grpc": 0, "native-core": 0,
                                           "launcher": 0, "renderer": 0, "e2e": 0},
                                          tsc_outputs={"grpc": 1})
        grpc_row = next(row for row in rows if row[0] == "reconstructed/grpc")
        self.assertEqual(grpc_row[1], "FAIL tsc")
        npm_calls = [call for call in calls if call[0][0] == "npm"]
        self.assertFalse(any(Path(call[1]).name == "grpc" for call in npm_calls))

    def test_every_package_is_reported(self):
        rows, _ = self.run_gate_tests({"grpc": 0, "native-core": 0, "launcher": 0,
                                       "renderer": 0, "e2e": 0},
                                      tsc_outputs={"grpc": 0})
        self.assertEqual([row[0] for row in rows],
                         [pkg for pkg, _ in gate.PACKAGES])
        self.assertTrue(all(row[1].startswith("PASS") for row in rows))


class AncestryMatrixTests(unittest.TestCase):
    def test_merge_base_results_map_to_merged_flags(self):
        def fake_run(cmd, cwd=None, check=True):
            if cmd[:2] == ["git", "fetch"]:
                return proc(cmd, 0)
            if "merge-base" in cmd:
                merged = cmd[3] == "origin/grpc-layer"
                return proc(cmd, 0 if merged else 1)
            return proc(cmd, 0)

        with mock.patch.object(gate, "run", side_effect=fake_run):
            rows = gate.ancestry_matrix()
        by_branch = dict(rows)
        self.assertEqual(len(rows), len(gate.LANE_BRANCHES))
        self.assertEqual(set(by_branch), set(gate.LANE_BRANCHES))
        self.assertTrue(by_branch["grpc-layer"])

    def test_unmerged_branch_is_reported_missing(self):
        def fake_run(cmd, cwd=None, check=True):
            if cmd[:2] == ["git", "fetch"]:
                return proc(cmd, 0)
            if "merge-base" in cmd:
                return proc(cmd, 0 if cmd[3] == "origin/grpc-layer" else 1)
            return proc(cmd, 0)

        with mock.patch.object(gate, "run", side_effect=fake_run):
            rows = gate.ancestry_matrix()
        by_branch = dict(rows)
        # Everything but grpc-layer is reported MISSING in this scripted tree.
        missing = [branch for branch, merged in rows if not merged]
        self.assertIn("native-callbacks", missing)
        self.assertNotIn("grpc-layer", missing)

    def test_fetch_failure_aborts(self):
        def fake_run(cmd, cwd=None, check=True):
            if cmd[:2] == ["git", "fetch"]:
                result = proc(cmd, 128, stderr="no network")
                if check:
                    raise SystemExit(f"command failed (128): {' '.join(cmd)}")
                return result
            return proc(cmd, 0)

        with mock.patch.object(gate, "run", side_effect=fake_run):
            with self.assertRaises(SystemExit):
                gate.ancestry_matrix()


if __name__ == "__main__":
    unittest.main()
