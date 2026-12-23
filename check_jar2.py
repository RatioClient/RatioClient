#!/usr/bin/env python

import zipfile

z = zipfile.ZipFile(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar')
print("Total entries:", len(z.namelist()))
print()
# Print first 30 entries
for i, name in enumerate(z.namelist()):
    if i < 30:
        print(f"  {name}")
print("...")
# Print last 30 entries
for i, name in enumerate(z.namelist()):
    if i >= len(z.namelist()) - 30:
        print(f"  {name}")
# Search for any LogManager-related entries
print()
print("Entries containing 'LogManager':")
for name in z.namelist():
    if 'LogManager' in name or 'logmanager' in name.lower():
        print(f"  {name}")
# Search for any log4j-related entries
print()
print("Entries containing 'log4j':")
for name in z.namelist():
    if 'log4j' in name.lower():
        print(f"  {name}")
z.close()