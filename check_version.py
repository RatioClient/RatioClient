import zipfile
import re

for zippath, label in [
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip', 'decrypted'),
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip', 'bin'),
]:
    print(f'=== {label} ===')
    z = zipfile.ZipFile(zippath)
    version_finders = {}
    class_count = 0
    for n in z.namelist():
        if n.endswith('.class'):
            class_count += 1
            try:
                data = z.read(n).decode('utf-8', errors='ignore')
                # Look for version-like patterns
                if '4.5' in data or '4.4' in data:
                    # Find version strings
                    vs = re.findall(r'v?\d+\.\d+\.\d+[-\w]*', data)
                    for v in vs:
                        # Filter to reasonable version strings
                        if len(v) > 3 and v not in ['4.4.4', '4.4.1', '4.4.3', '4.4.2']:
                            if v not in version_finders:
                                version_finders[v] = []
                            version_finders[v].append(n)
            except:
                pass
    for v, classes in sorted(version_finders.items()):
        print(f'  Version {v}: {len(classes)} classes')
    print(f'  Total class files: {class_count}')
    z.close()
print()
