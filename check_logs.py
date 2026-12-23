import zipfile

zip1 = zipfile.ZipFile('analysis/out/client/BLClient-1.8.9-bin.decrypted.zip')
names1 = [n for n in zip1.namelist() if 'log' in n.lower()]
print('Bin ZIP log-related entries (first 30):')
for n in names1[:30]:
    print('  ', n)
zip1.close()

zip2 = zipfile.ZipFile('analysis/out/client/BLClient-1.8.9.decrypted.zip')
names2 = [n for n in zip2.namelist() if 'log' in n.lower()]
print('Decrypted ZIP log-related entries (first 30):')
for n in names2[:30]:
    print('  ', n)
zip2.close()