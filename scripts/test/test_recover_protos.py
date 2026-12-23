"""Regression tests for scripts/recover_protos.py.

This script recovered every gRPC service definition in recovered/proto/ —
the contract source the reconstructed/grpc layer is pinned against. Its core
is a small protobuf wire-format walker plus a descriptor renderer; a
regression there would have corrupted the recovered contracts silently.
These tests pin the wire parsing against hand-built byte sequences and the
descriptor handling end-to-end through the real protobuf runtime (same
dependency the recovery itself used).

Run:  python3 -m unittest discover -s scripts/test   (requires `protobuf`)
"""

import contextlib
import io
import os
import sys
import tempfile
import unittest
from pathlib import Path

SCRIPTS_DIR = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(SCRIPTS_DIR))

from google.protobuf import descriptor_pb2  # noqa: E402

import recover_protos as rp  # noqa: E402


def make_fd(name="thing.proto", package="pkg"):
    """A descriptor big enough to clear the extractor's 64-byte floor."""
    fd = descriptor_pb2.FileDescriptorProto()
    fd.name = name
    fd.package = package
    fd.syntax = "proto3"
    enum = fd.enum_type.add()
    enum.name = "Mode"
    for value_name, number in (("OFF", 0), ("ON", 1)):
        value = enum.value.add()
        value.name = value_name
        value.number = number
    message = fd.message_type.add()
    message.name = "Req"
    field = message.field.add()
    field.name, field.number, field.label, field.type = "label", 1, 1, 9  # string
    ref = message.field.add()
    ref.name, ref.number, ref.label, ref.type = "target", 2, 1, 11  # message
    ref.type_name = f".{package}.Req"
    nested = message.nested_type.add()
    nested.name = "Part"
    nested_field = nested.field.add()
    nested_field.name, nested_field.number, nested_field.label, nested_field.type = \
        "size", 3, 1, 5  # int32
    service = fd.service.add()
    service.name = "Thing"
    method = service.method.add()
    method.name = "Do"
    method.input_type = f".{package}.Req"
    method.output_type = f".{package}.Req"
    return fd


class ReadVarintTests(unittest.TestCase):
    def test_single_byte(self):
        self.assertEqual(rp.read_varint(b"\x00", 0), (0, 1))
        self.assertEqual(rp.read_varint(b"\x2a", 0), (42, 1))

    def test_multi_byte(self):
        self.assertEqual(rp.read_varint(b"\xac\x02", 0), (300, 2))

    def test_varint_embedded_at_offset(self):
        self.assertEqual(rp.read_varint(b"\x08\xac\x02", 1), (300, 3))

    def test_truncated_buffer_raises_index_error(self):
        with self.assertRaises(IndexError):
            rp.read_varint(b"\x80", 0)
        with self.assertRaises(IndexError):
            rp.read_varint(b"", 0)

    def test_overlong_varint_raises_value_error(self):
        with self.assertRaises(ValueError):
            rp.read_varint(b"\x80" * 10, 0)

    def test_maximal_length_varint_is_accepted(self):
        value, end = rp.read_varint(b"\x80" * 9 + b"\x01", 0)
        self.assertEqual(value, 1 << 63)
        self.assertEqual(end, 10)


class WalkMessageTests(unittest.TestCase):
    def test_walks_length_prefixed_and_varint_fields(self):
        buf = b"\x0a\x03abc" + b"\x08\x01"
        self.assertEqual(rp.walk_message(buf, 0, len(buf)), 7)

    def test_stops_at_an_invalid_wire_type(self):
        buf = b"\x0a\x03abc" + b"\x0f" + b"\xff" * 8
        self.assertEqual(rp.walk_message(buf, 0, len(buf)), 5)

    def test_stops_at_a_truncated_length_prefix(self):
        buf = b"\x0a\x05ab"  # claims 5 bytes, only 2 present
        self.assertEqual(rp.walk_message(buf, 0, len(buf)), 0)

    def test_stops_at_field_zero(self):
        buf = b"\x08\x01" + b"\x00\x01"
        self.assertEqual(rp.walk_message(buf, 0, len(buf)), 2)

    def test_nested_message_content_is_spanned(self):
        inner = b"\x0a\x03abc"
        outer = b"\x12" + bytes([len(inner)]) + inner
        self.assertEqual(rp.walk_message(outer, 0, len(outer)), len(outer))


class FindCandidatesTests(unittest.TestCase):
    def test_finds_a_wellformed_descriptor_start(self):
        name = b"thing.proto"
        buf = b"junk\xff" + b"\x0a" + bytes([len(name)]) + name + b"tail"
        self.assertEqual(rp.find_candidates(buf), [(5, "thing.proto")])

    def test_length_prefix_must_match_the_name_length(self):
        buf = b"\x0a\x05thing.proto"
        self.assertEqual(rp.find_candidates(buf), [])

    def test_non_proto_suffixes_are_ignored(self):
        buf = b"\x0a\x08thing.pcc"
        self.assertEqual(rp.find_candidates(buf), [])

    def test_zero_length_prefix_is_outside_the_scan_range(self):
        buf = b"\x0a\x00" + b"thing.proto"
        self.assertEqual(rp.find_candidates(buf), [])

    def test_pb_cc_compilation_units_do_not_match(self):
        buf = b"\x0a\x10thing.pb.cc.protoX"
        self.assertEqual(rp.find_candidates(buf), [])


class RenderProtoTests(unittest.TestCase):
    def test_renders_the_recovered_contract_text(self):
        text = rp.render_proto(make_fd(), "launcher.node")
        self.assertTrue(text.startswith("// Recovered from launcher.node"))
        self.assertIn('syntax = "proto3";', text)
        self.assertIn("package pkg;", text)
        self.assertIn("enum Mode {", text)
        self.assertIn("OFF = 0;", text)
        self.assertIn("message Req {", text)
        self.assertIn("optional string label = 1;", text)
        self.assertIn("pkg.Req target = 2;", text)
        self.assertIn("message Part {", text)
        self.assertIn("optional int32 size = 3;", text)
        self.assertIn("service Thing {", text)
        self.assertIn("rpc Do(pkg.Req) returns (pkg.Req);", text)
        self.assertTrue(text.endswith("}\n"))

    def test_rendering_is_deterministic(self):
        self.assertEqual(rp.render_proto(make_fd(), "a"),
                         rp.render_proto(make_fd(), "a"))

    def test_source_parameter_is_recorded_in_the_header(self):
        self.assertIn("// Recovered from badlion_js.dll",
                      rp.render_proto(make_fd(), "badlion_js.dll"))


class ExtractRoundTripTests(unittest.TestCase):
    def test_serialized_descriptor_round_trips_through_the_extractor(self):
        fd = make_fd()
        buf = fd.SerializeToString()
        # The serialized name field doubles as the candidate signature.
        self.assertEqual(rp.find_candidates(buf), [(0, "thing.proto")])
        hit = rp.extract(buf, 0)
        self.assertIsNotNone(hit)
        cut, recovered = hit
        self.assertEqual(cut, len(buf))
        self.assertEqual(recovered, fd)

    def test_descriptor_after_noise_is_found(self):
        fd = make_fd(name="other.proto")
        prefix = b"\xde\xad\xbe\xef" * 9  # noise before the blob
        buf = prefix + fd.SerializeToString()
        start = len(prefix)
        self.assertEqual(rp.find_candidates(buf), [(start, "other.proto")])
        hit = rp.extract(buf, start)
        self.assertIsNotNone(hit)
        self.assertEqual(hit[1], fd)

    def test_garbage_yields_no_extraction(self):
        self.assertIsNone(rp.extract(b"\x08\x01" * 40, 0))


class MainPipelineTests(unittest.TestCase):
    def test_two_descriptors_are_recovered_to_files(self):
        with tempfile.TemporaryDirectory() as tmp:
            binary = Path(tmp) / "launcher.node"
            blob_a = make_fd(name="thing.proto").SerializeToString()
            blob_b = make_fd(name="deep/other.proto").SerializeToString()
            binary.write_bytes(blob_a + b"\x00" * 16 + blob_b)
            out_dir = Path(tmp) / "proto"
            buffer = io.StringIO()
            with contextlib.redirect_stdout(buffer):
                rp.main(str(binary), str(out_dir))
            output = buffer.getvalue()
            self.assertTrue((out_dir / "thing.proto").is_file())
            self.assertTrue((out_dir / "deep" / "other.proto").is_file())
            recovered = (out_dir / "thing.proto").read_text()
            self.assertIn("// Recovered from launcher.node", recovered)
            self.assertIn("message Req {", recovered)
            self.assertIn("total recovered: 2", output)

    def test_stock_descriptors_and_duplicates_are_skipped(self):
        with tempfile.TemporaryDirectory() as tmp:
            binary = Path(tmp) / "mod.node"
            stock = make_fd(name="google/protobuf/descriptor.proto").SerializeToString()
            real = make_fd(name="svc.proto").SerializeToString()
            binary.write_bytes(stock + real)
            out_dir = Path(tmp) / "proto"
            buffer = io.StringIO()
            with contextlib.redirect_stdout(buffer):
                rp.main(str(binary), str(out_dir))
            self.assertFalse((out_dir / "google").exists())
            self.assertTrue((out_dir / "svc.proto").is_file())
            self.assertIn("total recovered: 1", buffer.getvalue())


if __name__ == "__main__":
    unittest.main()
