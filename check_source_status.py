import json, os, re

# Load attribution data
attrib_path = r'D:\Projects\WingClient\analysis\out\attribution\attribution.json'
with open(attrib_path, 'r') as f:
    data = json.load(f)

# Build a map of source number -> is_synthetic, classification
source_info = {}
for e in data:
    path = e['path']
    m = re.search(r's(\d+)', path)
    if m:
        src_num = int(m.group(1))
        source_info[src_num] = {
            'classification': e['classification'],
            'is_synthetic': e.get('is_synthetic', False),
            'declared_type': e['declared_types'][0] if e['declared_types'] else None
        }

# Load build report
build_path = r'D:\Projects\WingClient\reconstructed\java-client\target\build-report.json'
with open(build_path, 'r') as f:
    br = json.load(f)

clean_count = br['source_files_clean']  # 3,267
failing_count = br['source_files_with_errors']  # 3,014
total = br['java_sources']  # 6,282

print(f'Build report: {clean_count} clean, {failing_count} failing, {total} total')
print()

# Check A.java (s00017)
a_java_info = source_info.get(17)
if a_java_info:
    print(f'A.java (s00017):')
    print(f'  Classification: {a_java_info["classification"]}')
    print(f'  Is synthetic: {a_java_info["is_synthetic"]}')
    print(f'  Declared type: {a_java_info["declared_type"]}')
else:
    print('A.java (s00017) not found in attribution data')
    
# Check a few more
for num in [18, 19, 20, 21, 100, 500, 6271]:
    info = source_info.get(num)
    if info:
        print(f's{num:05d}: cls={info["classification"]}, synth={info["is_synthetic"]}, type={info["declared_type"]}')
    else:
        print(f's{num:05d}: NOT in attribution data')

print()
print(f'Total sources in attribution: {len(source_info)}')
print(f'Expected total: {total}')
