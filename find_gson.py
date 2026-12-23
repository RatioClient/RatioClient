#!/usr/bin/env python
import os
import glob

# Search for gson jars in common locations
search_paths = [
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\**\gson*',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\**\gson*',
    r'C:\**\gson*.jar',
]

for pattern in search_paths[:2]:
    matches = glob.glob(pattern, recursive=True)
    for m in matches:
        print(m)
    if not matches:
        print(f"No matches for: {pattern}")

# Also check the classpath entries from run_client_v3.py
gson_path = r'C:\Users\Zamin\AppData\Roaming\.microsoft\gson\gson\2.2.4\gson-2.2.4.jar'
print(f"\nChecking: {gson_path}")
print(f"Exists: {os.path.exists(gson_path)}")