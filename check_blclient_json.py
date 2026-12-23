import json
with open('C:/Users/Zamin/AppData/Roaming/.minecraft/versions/BLClient/PRODUCTION4/1.8.9/BLClient.json', encoding='utf-8') as f:
    data = json.load(f)
print('=== BLClient.json keys ===')
for k in sorted(data.keys()):
    print('  ' + k + ' = ' + str(data[k]))
print()
print('=== Main class ===')
print(data.get('mainClass'))
print('=== Assets ===')
print(data.get('assets'))
print('=== Asset Index ===')
print(data.get('assetIndex'))
print('=== Minecraft Arguments ===')
print(data.get('minecraftArguments'))
print('=== Libraries count ===')
libs = data.get('libraries', [])
print('Total libraries: ' + str(len(libs)))
for l in libs:
    print('  ' + l.get('name', 'N/A'))
