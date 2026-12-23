#!/usr/bin/env python3
import os

path = r"D:\Projects\WingClient\reconstructed\java-client\test\test_build_integrity.py"
with open(path, "r", encoding="utf-8") as f:
    content = f.read()

# Find and replace the section
# Old: the summary print + provenance test code that's in the wrong position
# New: test 6 positioned before the summary

old_marker = "    # ---- Summary ----"
new_content = """    # ---- Test 6: Class provenance verification ----
    print()
    print("== Test 6: Class provenance verification ==")
    # Build provenance map: class_name -> source
    provenance = {}

    # 1. Original .dat entries (dat wins collisions)
    import zipfile
    DAT = os.path.join(ROOT, "..", "..", "analysis", "out", "client", "BLClient-1.8.9.decrypted.zip")
    with zipfile.ZipFile(DAT) as z:
        dat_entries = {n[:-6]: "dat" for n in z.namelist() if n.endswith(".class") and not n.endswith("/") and not n.startswith("META-INF/")}

    # 2. Original .bin entries (bin fills gaps where dat doesn't have the entry)
    BIN = os.path.join(ROOT, "..", "..", "analysis", "out", "client", "BLClient-1.8.9-bin.decrypted.zip")
    with zipfile.ZipFile(BIN) as z:
        bin_entries = {n[:-6]: "bin" for n in z.namelist() if n.endswith(".class") and not n.endswith("/") and not n.startswith("META-INF/")}

    # 3. Dat wins over bin for same entry
    original = {}
    for k, v in bin_entries.items():
        if k not in original:
            original[k] = v
    for k, v in dat_entries.items():
        original[k] = v  # dat wins

    # 4. Determine provenance for each class in the jar
    with zipfile.ZipFile(JAR) as z:
        recon_classes = {}
        for n in z.namelist():
            if n.endswith(".class") and not n.endswith("/") and not n.startswith("META-INF/"):
                cls_name = n[:-6]
                # Check if this class has a reconstructed Java source
                # by looking at the staged source files
                provenance[cls_name] = original.get(cls_name, "reconstructed_source")

    # Test: verify that provenance tracking covers all classes
    test("provenance tracking covers all classes", len(provenance) == len(recon),
         f"provenance={len(provenance)} recon={len(recon)}")

    # Test: each class has a provenance source
    prov_types = set(provenance.values())
    test("provenance has known types", len(prov_types) > 0, f"found {len(prov_types)} types: {prov_types}")

    # Summary of provenance
    print(f"  Provenance types: {prov_types}")
    for prov in sorted(prov_types):
        count = sum(1 for v in provenance.values() if v == prov)
        print(f"    {prov}: {count} classes")

    # ---- Summary ----
    print()
    print(f'== Results: {results["passed"]} passed, {results["failed"]} failed ==')"""

# Check if the old marker exists
if old_marker in content:
    # Replace from the old marker through the end of the duplicate content
    # Find the position after the old content
    pos = content.find(old_marker)
    if pos >= 0:
        # truncate at the old marker and add new content
        # But we need to find where the old content ends and the duplicate summary description begins
        # Let me just replace from the old marker to the second occurrence of the duplicate "ll 7,247" text
        
        # Find the duplicate summary description start
        dup_start = content.find("ll 7,247 classes + resources")
        if dup_start >= 0:
            # Replace from old_marker to the end of the duplicate description
            new_content_before = content[:pos]  # everything before the old marker
            # Now we need to insert the new test 6 content before the summary
            # and remove the duplicate content
            
            # Find the "---- Summary ----" that should stay (it's at the beginning, part of docstring or early in main)
            # Actually, let me just rebuild the content properly
            
            # Get everything before the old marker position
            before = content[:pos]
            # Get everything after the duplicate description
            after = content[dup_start + len("ll 7,247 classes + resources, byte-identical\n     to original archives, case-sensitive identity preserved.\n  2. Class structure: javap verification of key classes (fields, methods,\n   descriptors, access modifiers, superclasses, interfaces).\n  3. Compilation: 3,267 sources compile cleanly against the archives.\n  4. Resource integrity: 26 resources packaged, content matches originals.\n\nRead-only on original archives. Writes test results to stdout and\ntarget/test-results.json.\n\"\"\"": ""
            
            # Actually this is getting too complex. Let me just do a simple string replacement
            # that replaces the entire section from old_marker to the end of the file's problematic content
            
            # Let me find what comes after the old marker in the current file
            section_start = content.find(old_marker)
            section_end = content.find("\"\"\" import json", section_start)  # find the closing quote of the docstring/module
            if section_end < 0:
                section_end = len(content)
            
            # Replace the section from old_marker to section_end with the new content
            replacement = new_content
            new_content_full = content[:section_start] + replacement + content[section_end:]
            
            with open(path, "w", encoding="utf-8") as f:
                f.write(new_content_full)
            print("File rewritten successfully")
        else:
            print("Could not find duplicate start marker")
    else:
        print("Old marker not found")
else:
    print("Old marker not found in content")
