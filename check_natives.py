import os
natives_dir = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives'
amd64_dir = os.path.join(natives_dir, 'amd64')
if os.path.exists(amd64_dir):
    print('amd64 natives:')
    for f in sorted(os.listdir(amd64_dir)):
        print('  ' + f)
print()
print('root natives:')
for f in sorted(os.listdir(natives_dir)):
    if os.path.isfile(os.path.join(natives_dir, f)):
        print('  ' + f)
