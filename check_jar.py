#!/usr/bin/env python

import zipfile

z = zipfile.ZipFile(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar')
for name in z.namelist():
    if 'logmanager' in name.lower() or 'LogManager' in name:
        print(name)
z.close()