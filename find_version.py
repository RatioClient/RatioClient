import os, re

# Search for version string in reconstructed source
version_pattern = re.compile(r'v?4\.4\.4[-\w]*|v?4\.5\.12[-\w]*|version\s*[=:]\s*["\']?([^"\']+)["\']?', re.IGNORECASE)

found = set()
for dp, dn, fn in os.walk(r'D:\Projects\WingClient\reconstructed\java-client\src\main\java'):
    for f in fn:
        if f.endswith('.java'):
            p = os.path.join(dp, f)
            try:
                t = open(p, encoding='utf-8', errors='ignore').read(500)
                for m in version_pattern.finditer(t):
                    found.add(m.group())
            except:
                pass

for f in sorted(found):
    print(f)

# Also check the analysis scripts
for dp, dn, fn in os.walk(r'D:\Projects\WingClient\analysis'):
    for f in fn:
        if f.endswith('.py') or f.endswith('.asm') or f.endswith('.txt'):
            p = os.path.join(dp, f)
            try:
                t = open(p, encoding='utf-8', errors='ignore').read(500)
                for m in version_pattern.finditer(t):
                    found.add(m.group())
            except:
                pass

print("\n--- Also in analysis ---")
for f in sorted(found):
    print(f)
