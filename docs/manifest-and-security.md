# Manifest, signing and updater

## Permissions
`WAKE_LOCK`, `KILL_BACKGROUND_PROCESSES`, `QUERY_ALL_PACKAGES`,
`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `INTERNET`,
`REQUEST_INSTALL_PACKAGES`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`,
`FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_CONNECTED_DEVICE`,
`CHANGE_NETWORK_STATE`, `POST_NOTIFICATIONS`. Optional features: USB host and
USB accessory. `allowBackup=false`.

Broad ones worth knowing about: `QUERY_ALL_PACKAGES` (lists installed apps)
and `REQUEST_INSTALL_PACKAGES` (needed for the self-updater).

## Signing
- Subject `CN=GoggleView Mod, O=GoggleView`, SHA384withRSA
- Valid 2026-11-16 to 2054-04-03
- Certificate SHA-256: `3A:36:48:5A:A1:05:F9:43:3B:75:54:8C:BB:4E:A1:24:B9:31:F7:B5:BE:AF:5B:D9:EC:09:C5:19:56:5A:73:98`

## Integrity check
`IntegrityGuard.valid()` computes SHA-256 over the APK signer and compares it
to a stored value kept XOR-obfuscated in code. It is a self-check against
repackaged builds. A rebuilt/resigned APK will fail it; this repo does not
document how to defeat it.

## UI "feature lock"
`FeatLock`/`FeatHint` are not licensing. They briefly (2 s) swallow touches
while a one-time drag-to-reorder hint animates in the feature menu.

## Updater
`UpdChk` queries the Zenodo API (`records/24010665` and `records/24273088`,
`versions/latest`), compares dotted versions, and downloads
`GoggleView_v<version>.apk` from the record's files.
