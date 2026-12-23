import json, os, sys

with open(r'D:\Projects\WingClient\analysis\out\attribution\attribution.json', 'r') as f:
    data = json.load(f)

# Find Badlion-owned files
badlion = [e for e in data if e['classification'] == 'Badlion-owned']
print(f'Badlion-owned files: {len(badlion)}')

# Show some with synthetic markers
synthetic = [e for e in badlion if e.get('is_synthetic', False)]
print(f'Badlion-owned synthetic files: {len(synthetic)}')
for e in synthetic[:5]:
    path = e['path']
    dt = e['declared_types']
    print(f'  {path}: declared_type={dt}')

# Non-synthetic Badlion files
non_synth = [e for e in badlion if not e.get('is_synthetic', False)]
print(f'Badlion-owned non-synthetic files: {len(non_synth)}')
for e in non_synth[:10]:
    path = e['path']
    dt = e['declared_types']
    print(f'  {path}: declared_type={dt}')
