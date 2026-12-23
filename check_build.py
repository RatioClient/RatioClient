import json

with open('D:\\Projects\\WingClient\\reconstructed\\java-client\\target\\build-report.json', 'r') as f:
    br = json.load(f)

print('Build report:')
print('  java_sources:', br['java_sources'])
print('  source_files_clean:', br['source_files_clean'])
print('  source_files_with_errors:', br['source_files_with_errors'])
print('  archive_bytecode_entries:', br['archive_bytecode_entries'])
