import zipfile
z = zipfile.ZipFile('D:\\Projects\\WingClient\\analysis\\out\\client\\BLClient-1.8.9.decrypted.zip')
names = [n for n in z.namelist() if 'Main' in n.upper() or 'main' in n.lower()]
print('Found %d Main-related entries:' % len(names))
for n in names[:30]:
    print(n)