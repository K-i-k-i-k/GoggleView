#!/usr/bin/env bash
# Usage: teardown.sh app.apk outdir   (requires jadx on PATH)
set -euo pipefail
apk="${1:?apk}"; out="${2:?outdir}"
command -v jadx >/dev/null || { echo "jadx not found: https://github.com/skylot/jadx"; exit 1; }
jadx -q -d "$out" --show-bad-code --no-debug-info "$apk"
echo "Decompiled to $out. Keep it local; do not commit it."
