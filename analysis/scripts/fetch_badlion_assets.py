import concurrent.futures
import hashlib
import json
import os
import subprocess
import sys
import time

MANIFEST = r"C:\Users\Zamin\AppData\Roaming\.minecraft\assets\objects\1f\1f1034a308991edda4988384f46c10c5029f582e"
OUTDIR = r"C:\Users\Zamin\AppData\Roaming\.minecraft\assets\blclient\objects"
PARTS = os.path.join(OUTDIR, "parts")
LOG = r"D:\Projects\WingClient\analysis\work\launch\blclient-assets-download.log"
HOSTS = [
    "https://client-jars-cdn77.badlion.net",
    "https://client-jars.badlion.net",
]
PART_SIZE = 2 * 1024 * 1024
WORKERS = 14


def log(msg):
    line = f"{time.strftime('%H:%M:%S')} {msg}"
    with open(LOG, "a", encoding="utf-8") as f:
        f.write(line + "\n")
    print(line, flush=True)


def sha1_file(path):
    h = hashlib.sha1()
    with open(path, "rb") as f:
        for block in iter(lambda: f.read(1 << 20), b""):
            h.update(block)
    return h.hexdigest()


def curl_range(url, start, end, dest):
    expected = end - start + 1
    if os.path.exists(dest) and os.path.getsize(dest) == expected:
        return True
    tmp = dest + ".part"
    if os.path.exists(tmp):
        os.remove(tmp)
    for attempt in range(5):
        cmd = [
            "curl.exe", "-sS", "--fail", "--location",
            "--connect-timeout", "20", "--max-time", "120",
            "-r", f"{start}-{end}", "-o", tmp, url,
        ]
        try:
            subprocess.run(cmd, check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
            if os.path.exists(tmp) and os.path.getsize(tmp) == expected:
                os.replace(tmp, dest)
                return True
        except Exception:
            pass
        if os.path.exists(tmp):
            os.remove(tmp)
        time.sleep(1 + attempt)
    return False


def fetch_chunk(chunk, executor):
    cid = chunk["chunkId"]
    hsh = chunk["chunkHash"]
    dest = os.path.join(OUTDIR, f"data{cid}.jar")
    if os.path.exists(dest) and sha1_file(dest) == hsh:
        log(f"data{cid}.jar already complete")
        return True
    if os.path.exists(dest):
        log(f"data{cid}.jar invalid hash, replacing")
        os.remove(dest)
    base_url = f"{HOSTS[0]}/common-assets-v2/assets/chunks/{hsh}-{cid}.zip"
    # Resolve total size from HEAD.
    head = subprocess.run(
        ["curl.exe", "-sS", "-I", "--max-time", "30", base_url],
        capture_output=True, text=True, check=True,
    ).stdout
    size = None
    for line in head.splitlines():
        if line.lower().startswith("content-length:"):
            size = int(line.split(":", 1)[1].strip())
            break
    if not size:
        log(f"data{cid}.jar HEAD missing content-length")
        return False
    chunk_parts = os.path.join(PARTS, str(cid))
    os.makedirs(chunk_parts, exist_ok=True)
    ranges = []
    for idx, start in enumerate(range(0, size, PART_SIZE)):
        end = min(start + PART_SIZE - 1, size - 1)
        ranges.append((idx, start, end, os.path.join(chunk_parts, f"{idx:04d}.bin")))
    log(f"starting data{cid}.jar ({size} bytes, {len(ranges)} ranges)")
    futs = [executor.submit(curl_range, base_url, s, e, p) for _, s, e, p in ranges]
    ok = all(f.result() for f in futs)
    if not ok:
        log(f"data{cid}.jar range download failed")
        return False
    tmp = dest + ".assembling"
    with open(tmp, "wb") as out:
        for _, _, _, p in ranges:
            with open(p, "rb") as inp:
                while True:
                    b = inp.read(1 << 20)
                    if not b:
                        break
                    out.write(b)
    actual = sha1_file(tmp)
    if actual != hsh:
        log(f"data{cid}.jar assembled hash mismatch {actual} != {hsh}")
        os.remove(tmp)
        return False
    os.replace(tmp, dest)
    for _, _, _, p in ranges:
        try:
            os.remove(p)
        except OSError:
            pass
    log(f"data{cid}.jar OK ({size} bytes, sha1 {actual})")
    return True


def main():
    os.makedirs(OUTDIR, exist_ok=True)
    os.makedirs(PARTS, exist_ok=True)
    # Ensure the launcher's own assets.json copy is present as well.
    try:
        import shutil
        shutil.copyfile(MANIFEST, os.path.join(os.path.dirname(OUTDIR), "assets.json"))
    except Exception:
        pass
    for stale in os.listdir(OUTDIR):
        if stale.endswith(".tmp"):
            try:
                os.remove(os.path.join(OUTDIR, stale))
            except OSError:
                pass
    data = json.load(open(MANIFEST, encoding="utf-8"))
    chunks = data["chunkData"]
    only = set(int(x) for x in sys.argv[1:]) if len(sys.argv) > 1 else None
    if only is not None:
        chunks = [c for c in chunks if c["chunkId"] in only]
    else:
        # Fetch chunk 0 (fonts/startup resources) and the small chunk 9 first.
        chunks.sort(key=lambda c: (0 if c["chunkId"] == 0 else 1 if c["chunkId"] == 9 else 2, c["chunkId"]))
    log("start asset download " + (",".join(str(c["chunkId"]) for c in chunks)))
    all_ok = True
    with concurrent.futures.ThreadPoolExecutor(max_workers=WORKERS) as ex:
        for c in chunks:
            ok = fetch_chunk(c, ex)
            all_ok = all_ok and ok
            if not ok:
                log(f"chunk {c['chunkId']} FAILED")
    log(f"DONE all_ok={all_ok}")
    sys.exit(0 if all_ok else 1)


if __name__ == "__main__":
    main()
