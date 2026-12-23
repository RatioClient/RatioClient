#!/usr/bin/env python

import zipfile

z = zipfile.ZipFile(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-api\2.17.0\log4j-api-2.17.0.jar')
print("Total entries:", len(z.namelist()))
print()
# Print entries containing LogManager
print("Entries containing 'LogManager':")
for name in z.namelist():
    if 'LogManager' in name or 'logmanager' in name.lower():
        print(f"  {name}")
print()
# Print first 30 entries
print("First 30 entries:")
for i, name in enumerate(z.namelist()):
    if i < 30:
        print(f"  {name}")
z.close()