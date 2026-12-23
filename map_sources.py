import json, re, os

# Load attribution data
attrib_path = r'D:\Projects\WingClient\analysis\out\attribution\attribution.json'
with open(attrib_path, 'r') as f:
    data = json.load(f)

# Build a mapping from source number to classification
badlion_sources = {}
for e in data:
    if e['classification'] == 'Badlion-owned':
        path = e['path']
        m = re.search(r's(\d+)', path)
        if m:
            src_num = int(m.group(1))
            badlion_sources[src_num] = e

print(f'Badlion-owned sources with numbers: {len(badlion_sources)}')

# Show first 10
print('First 10 Badlion-owned sources:')
for num in sorted(badlion_sources.keys())[:10]:
    print(f'  s{num:05d}: {badlion_sources[num]["path"]}')

# Show last 5
print('Last 5 Badlion-owned sources:')
for num in sorted(badlion_sources.keys())[-5:]:
    print(f'  s{num:05d}: {badlion_sources[num]["path"]}')
