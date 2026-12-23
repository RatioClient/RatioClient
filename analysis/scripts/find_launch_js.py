import os, re
root = r'C:\Users\Zamin\AppData\Local\Temp\opencode\asar'
for dp, dn, fn in os.walk(root):
    for f in fn:
        p = os.path.join(dp, f)
        if not f.endswith(('.js', '.json')):
            continue
        try:
            d = open(p, encoding='utf-8', errors='ignore').read()
        except Exception:
            continue
        for pat in ['launchWithArguments', 'buildArguments', 'BuildArguments', 'LaunchWithArguments', 'launchGame', 'launchMinecraft', 'badlionPath', '--badlion', 'prelaunch', 'Prelaunch', 'launchClient', 'optifineTweaker', 'tweakClass']:
            ms = list(re.finditer(re.escape(pat), d, re.I))
            if ms:
                print(fn, pat, len(ms), [m.start() for m in ms[:5]])
                m = ms[0]
                print(d[max(0, m.start()-250):m.start()+700].replace('\n', ' ')[:950])
                print('---')
