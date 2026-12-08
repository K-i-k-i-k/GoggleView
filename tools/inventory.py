#!/usr/bin/env python3
"""Print a quick inventory of an APK (zip listing, dex/lib/asset sizes, signer files)."""
import sys, zipfile, collections

def main(path):
    z = zipfile.ZipFile(path)
    groups = collections.defaultdict(list)
    for i in z.infolist():
        top = i.filename.split("/")[0] if "/" in i.filename else "(root)"
        groups[top].append(i)
    print(f"{path}: {len(z.infolist())} entries")
    for k, v in sorted(groups.items()):
        print(f"  {k:<14} {len(v):>3} files  {sum(i.file_size for i in v):>10} bytes")
    print("dex:", ", ".join(i.filename for i in z.infolist() if i.filename.endswith(".dex")))
    print("libs:", ", ".join(i.filename for i in z.infolist() if i.filename.startswith("lib/")) or "none")
    print("assets:", ", ".join(i.filename[7:] for i in z.infolist() if i.filename.startswith("assets/")) or "none")
    print("signature files:", ", ".join(i.filename for i in z.infolist() if i.filename.startswith("META-INF/")))

if __name__ == "__main__":
    if len(sys.argv) != 2:
        sys.exit("usage: inventory.py app.apk")
    main(sys.argv[1])
