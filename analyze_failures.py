import json, os

# Load attribution data
attrib_path = r'D:\Projects\WingClient\analysis\out\attribution\attribution.json'
with open(attrib_path, 'r') as f:
    data = json.load(f)

# Load build report
build_path = r'D:\Projects\WingClient\reconstructed\java-client\target\build-report.json'
with open(build_path, 'r') as f:
    br = json.load(f)

# Count failing sources by classification
badlion = [e for e in data if e['classification'] == 'Badlion-owned']
print(f'Badlion-owned total: {len(badlion)}')

# Check which Badlion files are synthetic
synth_badlion = [e for e in badlion if e.get('is_synthetic', False)]
non_synth_badlion = [e for e in badlion if not e.get('is_synthetic', False)]

print(f'Badlion-owned synthetic: {len(synth_badlion)}')
print(f'Badlion-owned non-synthetic: {len(non_synth_badlion)}')

# Show a few non-synthetic Badlion files with their paths
print('\nSample non-synthetic Badlion files:')
for e in non_synth_badlion[:5]:
    print(f'  {e["path"]}')

# Now let me check the classification statistics
with open(r'D:\Projects\WingClient\analysis\out\attribution\statistics.json', 'r') as f:
    stat = json.load(f)

print('\nClassification stats:')
for k, v in stat['classification_files'].items():
    print(f'  {k}: {v} files')

print(f'\nClassification code LOC:')
for k, v in stat['classification_code_loc'].items():
    print(f'  {k}: {v} LOC')

# The 3,014 failing sources - let's see what percentage are Badlion-owned
# We need to map source files to their classification
# The source files are numbered s00001 through s6282 (roughly)
# Let's count how many Badlion-owned files are in the failing category

# Build a map of path -> classification
path_to_class = {}
for e in data:
    path_to_class[e['path']] = e['classification']

# Count how many Badlion-owned files would be in the failing group
# We know 3,014 sources have errors out of 6,282 total
# Let's see what percentage of Badlion-owned are likely failing

# All 5,773 non-synthetic Badlion files are potential candidates
# Let's just examine a few to understand the error types

print('\nExamining error types for Badlion-owned sources...')

# Check the classification statistics
print(f'\nClassification stats from statistics.json:')
for k, v in stat['classification_files'].items():
    print(f'  {k}: {v} files')

print(f'\nClassification code LOC:')
for k, v in stat['classification_code_loc'].items():
    print(f'  {k}: {v} LOC')

print(f'\nBuild report:')
print(f'  java_sources: {br["java_sources"]}')
print(f'  source_files_clean: {br["source_files_clean"]}')
print(f'  source_files_with_errors: {br["source_files_with_errors"]}')
print(f'  archive_bytecode_entries: {br["archive_bytecode_entries"]}')

PYEOF