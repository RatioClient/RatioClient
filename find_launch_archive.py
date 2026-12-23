import zipfile
z = zipfile.ZipFile('D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-decrypted.zip')
launch_classes = [n for n in z.namelist() if 'Launch' in n.upper() and n.endsWith('.class')]
print('Launch-related classes in archive:')
for c in launch_classes[:30]:
    print(c)
print('Total:', len(launch_classes))