import json

with open(r'D:\Projects\WingClient\analysis\out\attribution\attribution.json', 'r') as f:
    data = json.load(f)

# Get vanilla entries
vanilla = [e for e in data if e['classification'] == 'Minecraft vanilla']
print('Vanilla sources: %d' % len(vanilla))

# Check a few entries
for e in vanilla[:5]:
    print('  %s: is_synthetic=%s, declared_type=%s' % (e['path'], e.get('is_synthetic', False), e['declared_types']))

# Check for any that are synthetic
synthetic_vanilla = [e for e in vanilla if e.get('is_synthetic')]
print('Synthetic vanilla: %d' % len(synthetic_vanilla))
