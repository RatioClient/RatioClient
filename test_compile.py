import subprocess, tempfile, shutil, os, zipfile

# Try to compile A.java
jar = zipfile.ZipFile(r'D:\Projects\WingClient\reconstructed\java-client\target\wing-client-java-4.5.12.jar')

# Find A.class
for name in jar.namelist():
    if 'A.class' in name:
        print(f'Found A.class: {name}')
        data = jar.read(name)
        tmp = tempfile.mkdtemp()
        path = os.path.join(tmp, 'A.class')
        with open(path, 'wb') as f:
            f.write(data)
        
        # Try javap
        r = subprocess.run([r'C:\Program Files\Java\jdk1.8.0_202\bin\javap', '-p', path], 
                          capture_output=True, text=True, timeout=30)
        print('javap output:')
        print(r.stdout[:500])
        print(f'stderr: {r.stderr[:200] if r.stderr else "none"}')
        print(f'return code: {r.returncode}')
        
        shutil.rmtree(tmp, ignore_errors=True)
        break
