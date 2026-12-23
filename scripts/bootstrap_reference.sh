#!/usr/bin/env bash
# Rebuild the local reference workspace from the GitHub Release asset.
#
# Idempotent: every step is skipped when its output already exists. The
# downloaded installer is never modified and is hash-verified against the
# SHA-256 recorded in reconnaissance/INVENTORY.md.
#
# Layout produced:
#   reference/setup/  untouched installer copy (hash-checked)
#   reference/installer/   NSIS payload extraction ($PLUGINSDIR/app-64.7z)
#   reference/app/         application payload (Badlion Client.exe, native-modules/, resources/)
#   reference/asar/        app.asar extraction (asar/app/...)
#   tools/7zz              static 7-Zip binary (not committed)

set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
REF="$ROOT/reference"
ASSET_NAME="Badlion.Client.Setup.4.5.12.exe"
INSTALLER="$REF/setup/$ASSET_NAME"
SHA256="2ad2ab5c346b84bcb66ac319a2b40644c4288e528e89948079708239d65440ce"
SEVENZZ="$ROOT/tools/7zz"

mkdir -p "$REF/setup" "$ROOT/tools"

# Credential for API calls: workspace token if present, else the remote URL
# credential (never printed).
TOKEN=""
if [ -f "$ROOT/upload/AGENTS.md" ]; then
  TOKEN=$(grep -oE 'ghp_[A-Za-z0-9]+' "$ROOT/upload/AGENTS.md" | head -n1 || true)
fi
if [ -z "$TOKEN" ]; then
  TOKEN=$(git -C "$ROOT" remote get-url origin 2>/dev/null | sed -E 's|https://x-access-token:([^@]+)@.*|\1|' || true)
fi
CURL_AUTH=()
if [ -n "$TOKEN" ]; then CURL_AUTH=(-H "Authorization: Bearer $TOKEN"); fi

# 1. Installer: download if missing or hash mismatch.
if [ ! -f "$INSTALLER" ] || ! echo "$SHA256  $INSTALLER" | sha256sum -c --status; then
  echo "Downloading $ASSET_NAME ..."
  URL=$(curl -sf "${CURL_AUTH[@]}" "https://api.github.com/repos/ZaminMC/WingClient/releases" | python3 -c '
import json, sys
rs = json.load(sys.stdin)
for r in rs:
    for a in r["assets"]:
        if a["name"] == "'"$ASSET_NAME"'":
            print(a["browser_download_url"])
            break
')
  if [ -z "$URL" ]; then
    echo "Asset not found in releases" >&2
    exit 1
  fi
  curl -sfL "${CURL_AUTH[@]}" -o "$INSTALLER" "$URL"
  if ! echo "$SHA256  $INSTALLER" | sha256sum -c --status; then
    echo "Hash mismatch; retrying via authenticated API endpoint ..." >&2
    API_URL=$(curl -sf -H "Authorization: Bearer $TOKEN" "https://api.github.com/repos/ZaminMC/WingClient/releases" | python3 -c '
import json, sys
rs = json.load(sys.stdin)
for r in rs:
    for a in r["assets"]:
        if a["name"] == "'"$ASSET_NAME"'":
            print(a["url"])
            break
')
    curl -sfL -H "Authorization: Bearer $TOKEN" -H "Accept: application/octet-stream" -o "$INSTALLER" "$API_URL"
  fi
  echo "$SHA256  $INSTALLER" | sha256sum -c --status
  echo "Installer verified: SHA-256 $SHA256"
else
  echo "Installer present and hash-verified."
fi

# 2. Static 7-Zip binary.
if [ ! -x "$SEVENZZ" ]; then
  echo "Fetching static 7zz ..."
  # Resolve the current linux-x64 tarball name from the download page; fall
  # back to the official GitHub mirror if parsing fails.
  REL=$(curl -sf https://www.7-zip.org/download.html | grep -oE 'a/7z[0-9]{4}-linux-x64\.tar\.xz' | head -n1 || true)
  if [ -n "$REL" ]; then
    curl -sfL -o /tmp/7z.tar.xz "https://www.7-zip.org/$REL" || rm -f /tmp/7z.tar.xz
  fi
  if [ ! -s /tmp/7z.tar.xz ]; then
    for VER in 24.09 24.08; do
      if curl -sfL -o /tmp/7z.tar.xz "https://github.com/ip7z/7zip/releases/download/$VER/${VER/./}z-linux-x64.tar.xz" 2>/dev/null; then
        break
      fi
      rm -f /tmp/7z.tar.xz
    done
  fi
  rm -rf /tmp/7z && mkdir -p /tmp/7z
  tar -xf /tmp/7z.tar.xz -C /tmp/7z
  cp /tmp/7z/7zz "$SEVENZZ"
  chmod +x "$SEVENZZ"
fi

# 3-4. Two-stage extraction.
if [ ! -f "$REF/app/Badlion Client.exe" ]; then
  echo "Extracting installer payload ..."
  rm -rf "$REF/installer" "$REF/app"
  mkdir -p "$REF/installer" "$REF/app"
  "$SEVENZZ" x -y -o"$REF/installer" "$INSTALLER" >/dev/null
  "$SEVENZZ" x -y -o"$REF/app" "$REF/installer/\$PLUGINSDIR/app-64.7z" >/dev/null
  echo "Payload extracted."
else
  echo "Payload already extracted."
fi

# 5. asar extraction.
if [ ! -f "$REF/asar/app/background.js" ]; then
  echo "Extracting app.asar ..."
  python3 "$ROOT/scripts/asar_extract.py" "$REF/app/resources/app.asar" "$REF/asar/"
fi

echo "Reference workspace ready:"
du -sh "$REF/setup" "$REF/installer" "$REF/app" "$REF/asar" 2>/dev/null
