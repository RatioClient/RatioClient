import os, re

# Find all Java source files and update version strings from 4.4.4 to 4.5.12
version_patterns = [
    (r'v4\.4\.4-d239cc2-PRODUCTION4', 'v4.5.12-PRODUCTION'),  # Main version string
    (r'version\s*=\s*["\']v?4\.4\.4["\']', 'version = "v4.5.12"'),  # Simple version assignment
]

changed = 0
for dp, dn, fn in os.walk(r'D:\Projects\WingClient\reconstructed\java-client\src\main\java'):
    for f in fn:
        if not f.endswith('.java'):
            continue
        p = os.path.join(dp, f)
        try:
            t = open(p, encoding='utf-8', errors='ignore').read()
            original = t
            for pattern, replacement in version_patterns:
                new_t = re.sub(pattern, replacement, t)
                if new_t != t:
                    t = new_t
                    changed += 1
            if t != original:
                open(p, 'w', encoding='utf-8').write(t)
        except:
            pass

print('Changed %d files with version string updates' % changed)
