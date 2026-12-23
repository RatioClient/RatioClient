import subprocess, tempfile, shutil, os, zipfile

# Try to compile A.java source
# Read the source
p = r'D:\Projects\WingClient\reconstructed\java-client\src\main\java\s00017\A.java'
source = open(p, encoding='utf-8', errors='ignore').read()

# Write it to a temp file
tmp = tempfile.mkdtemp()
src_path = os.path.join(tmp, 'A.java')
with open(src_path, 'w', encoding='utf-8') as f:
    f.write(source)

# Try to compile with javac
classpath = r'D:\Projects\WingClient\reconstructed\java-client\target\wing-client-java-4.5.12.jar'
cmd = [r'C:\Program Files\Java\jdk1.8.0_202\bin\javac', '-source', '8', '-target', '8',
       '-cp', classpath, src_path]

print(f'Compiling A.java...')
print(f'Command: {cmd}')
result = subprocess.run(cmd, capture_output=True, text=True, timeout=60)

print(f'Return code: {result.returncode}')
print(f'stdout: {result.stdout}')
print(f'stderr: {result.stderr}')

# Clean up
shutil.rmtree(tmp, ignore_errors=True)
