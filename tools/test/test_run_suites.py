"""Regression tests for tools/run_suites.py.

The suite runner is the live-evidence path of the progress system: it parses
the node:test TAP summaries and refuses to report zero executed tests when a
suite produces no parseable summary. These tests pin the parsing (both the
`# pass N` TAP and the `i pass N` spec-reporter shapes), the consistency
check against the reported total, and every refusal path.

Run:  python3 -m unittest discover -s tools/test
"""

import json
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path
from unittest import mock

TOOLS_DIR = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(TOOLS_DIR))

import run_suites  # noqa: E402

PACKAGE_DIRS = [package for package, _ in run_suites.SUITES]


def proc(stdout, returncode=0):
    return subprocess.CompletedProcess(["npm", "test"], returncode, stdout=stdout, stderr="")


class RunSuitesTests(unittest.TestCase):
    def run_runner(self, outputs):
        """Run main() with one fake subprocess result per suite."""
        self.assertEqual(len(outputs), len(PACKAGE_DIRS))
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        out_path = str(Path(tmp.name) / "results.json")
        with mock.patch.object(run_suites.subprocess, "run", side_effect=outputs):
            with mock.patch.object(sys, "argv", ["run_suites.py", "--out", out_path]):
                exit_code = run_suites.main()
        return exit_code, json.loads(Path(out_path).read_text())

    def test_tap_hash_summary_is_parsed(self):
        exit_code, data = self.run_runner([proc("# pass 6\n# fail 0\n# skipped 1\n# tests 7\n")] * 5)
        self.assertEqual(exit_code, 0)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertEqual(record["pass"], 6)
        self.assertEqual(record["fail"], 0)
        self.assertEqual(record["skipped"], 1)
        self.assertNotIn("note", record)
        self.assertEqual(data["suites_with_failures"], [])

    def test_spec_reporter_info_summary_is_parsed(self):
        _, data = self.run_runner([proc("ℹ pass 12\nℹ fail 0\nℹ skipped 0\nℹ tests 12\n")] * 5)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertEqual(record["pass"], 12)
        self.assertEqual(record["tests_reported"], 12)

    def test_counts_above_reported_total_force_a_failure(self):
        stdout = "# pass 5\n# fail 3\n# skipped 1\n# tests 5\n"
        _, data = self.run_runner([proc(stdout)] * 5)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertGreaterEqual(record["fail"], 1)
        self.assertIn("exceed", record["note"])

    def test_clean_exit_without_summary_refuses_zero_tests(self):
        exit_code, data = self.run_runner([proc("npm output without a summary")] * 5)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertEqual(record["fail"], 1)
        self.assertIn("refusing", record["note"])
        # The refusal is recorded for the generator to reject on publish; the
        # runner exit itself reflects process failures only.
        self.assertEqual(exit_code, 0)

    def test_nonzero_exit_without_summary_is_a_failure(self):
        outputs = [proc("", returncode=1)] + [proc("# pass 1\n# tests 1\n")] * 4
        exit_code, data = self.run_runner(outputs)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertEqual(record["fail"], 1)
        self.assertIn("nonzero", record["note"])
        self.assertEqual(data["suites_with_failures"], [PACKAGE_DIRS[0]])
        self.assertEqual(exit_code, 1)

    def test_nonzero_exit_with_tap_failures_reports_the_real_count(self):
        outputs = [proc("# pass 3\n# fail 2\n# tests 5\n", returncode=1)] + [proc("# pass 1\n# tests 1\n")] * 4
        exit_code, data = self.run_runner(outputs)
        record = data["packages"][PACKAGE_DIRS[0]]
        self.assertEqual(record["fail"], 2)
        self.assertNotIn("note", record)
        self.assertEqual(exit_code, 1)

    def test_all_green_run_has_zero_failures(self):
        exit_code, data = self.run_runner([proc("# pass 4\n# tests 4\n")] * 5)
        self.assertEqual(exit_code, 0)
        self.assertEqual(set(data["packages"]), set(PACKAGE_DIRS))
        self.assertEqual(data["schema_version"], 1)
        for record in data["packages"].values():
            self.assertEqual(record["fail"], 0)
        self.assertIn("generated_utc", data)

    def test_every_package_is_a_recorded_reconstructed_dir(self):
        for package in PACKAGE_DIRS:
            self.assertTrue(package.startswith("reconstructed/"), package)


if __name__ == "__main__":
    unittest.main()
