import zipfile

# Check log4j-core
zip1 = zipfile.ZipFile(r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar')
names1 = [n for n in zip1.namelist() if 'LogManager' in n or 'logmanager' in n.lower()]
print('log4j-core LogManager/logmanager entries:')
for n in names1[:20]:
    print('  ', n)
zip1.close()

# Check log4j-api
zip2 = zipfile.ZipFile(r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-api\2.17.0\log4j-api-2.17.0.jar')
names2 = [n for n in zip2.namelist() if 'LogManager' in n or 'logmanager' in n.lower()]
print('log4j-api LogManager/logmanager entries:')
for n in names2[:20]:
    print('  ', n)
zip2.close()