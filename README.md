# GoggleView Teardown

Independent reverse-engineering notes and tools for **GoggleView v0.3.2**
(`mod.goggleview`, versionCode 49), an Android app that connects to the
**DJI Goggles 3** over USB and shows/re-streams its video.

This repo documents *how the app works*. It does **not** contain the APK,
decompiled source, DJI firmware or any DJI code. Everything here is original
documentation and a small clean-room Python implementation of the control
framing, written from observation of the app's behaviour.

## What is in here

| Path | Contents |
|---|---|
| `docs/architecture.md` | Package map, components, data flow |
| `docs/usb-link.md` | USB identifiers, RNDIS-over-bulk link, user-space TCP stack |
| `docs/duml-control.md` | Control channel framing, CRCs, JSON methods |
| `docs/video-pipeline.md` | NAL splitting, HEVC/H.264 decode, SEI inspection |
| `docs/outputs.md` | RTMP in, WebRTC out, Wi-Fi source, recording, map |
| `docs/manifest-and-security.md` | Permissions, signing, integrity check, updater |
| `docs/open-questions.md` | What was not analysed or is uncertain |
| `tools/duml.py` | Frame builder/parser + CRC8/CRC16 (clean-room) |
| `tools/inventory.py` | Prints APK inventory (dex, assets, libs, signer) |
| `tools/teardown.sh` | Reproduces the decompile with jadx |
| `tests/test_duml.py` | Round-trip tests for `duml.py` |

## Quick start

```bash
python3 tools/inventory.py path/to/GoggleView_v0.3.2.apk
bash tools/teardown.sh path/to/GoggleView_v0.3.2.apk out/   # needs jadx
python3 -m unittest discover -s tests
```

## Summary of findings

- Talks to the goggles as a **USB host**: RNDIS-style Ethernet over bulk
  endpoints, with its own ARP + minimal TCP stack in Java (no root, no VPN).
- Goggles appear at `192.168.60.2`; the app uses `192.168.60.1`. Default
  viewer target is `192.168.60.2:9100`.
- A separate USB interface carries a **DUML-framed JSON control channel**
  (e.g. `desktop.plugins`).
- Video is an Annex-B H.265/H.264 byte stream, split into NALs, patched
  (`HevcFix`), and decoded with `MediaCodec`.
- Extras: RTMP ingest server, WebRTC re-broadcast (bundled libwebrtc, ARMv7
  only), Wi-Fi source, MP4 clip recording, offline map, self-update via Zenodo.

## Scope and respect for the original work

GoggleView is someone else's project. These notes are for interoperability,
learning and documentation. Please don't redistribute the APK or its
decompiled code from this repo, and don't use the notes to strip attribution,
the signature check from the original app.

## License

Documentation and tools are licensed under
[Creative Commons Attribution 4.0 International](https://creativecommons.org/licenses/by/4.0/)
(`LICENSE`). Note that CC BY is designed for content rather than software; the
code in `tools/` is small, and you may wish to relicense it under a software
license if you grow it.

This is an unofficial project, not affiliated with DJI or the GoggleView author.
