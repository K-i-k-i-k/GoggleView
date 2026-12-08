# Changelog

All notable changes to **GoggleView** are documented here, from the first public build (v0.1.4) to the latest (v0.3.2).
Format loosely follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

> **How this was compiled**
> Entries marked *(release notes)* come from the "What's new" text shipped inside the app itself.
> All other entries were reconstructed by comparing consecutive builds (new screens, settings, permissions and components), so wording is descriptive rather than official.
> Dates are build dates taken from the APK files.
> Builds whose only changes were in areas excluded from this repository (v0.2.1, v0.2.16, v0.2.17) are omitted.
> Builds between v0.2.17 and v0.3.2 were not available for comparison, so their changes are folded into v0.3.2.

## [0.3.2] - 2026-12-08 (build 49)

### Added
- Stats, RTMP Server and Map Overlay are now synced with the companion app GoggleView-R *(release notes)*.
- Wi-Fi Liveview and WebRTC menu entries now show a checkbox state, and the Wi-Fi entry has its own "Goggles Wi-Fi" item.
- HDMI waiting screen with its own visual effects.
- Features menu hints, menu lock, and an updated drag-to-reorder implementation.

### Changed
- Reworked app interface: new vector icons for cast, exit, features, waiting, info, log, pin, replay, RTMP, stats and Wi-Fi; new popup background and press feedback *(release notes: "Improving App Interface")*.
- Additional WebView cache folders are cleared on exit.

## [0.2.15] - 2026-11-27 (build 35)

### Changed *(release notes)*
- Map: **SAVE MAP** now also saves the last 28 s replay clip and exports it to Downloads, even when Replay Before Loss is off, while the live drone feed keeps running.
- Map: the Replay button in the fullscreen map stays available while the live feed is running after SAVE MAP.
- Map: **DISCARD** is now only a cancel (SAVED goes back to SAVE MAP). Coordinates and clip are kept so you can press SAVE MAP again, and are only erased when you exit the app.

## [0.2.14] - 2026-11-23 (build 34)

### Changed
- Waiting Feed: effects are now Blink and Retro; the Cat effect from v0.2.13 was removed and its image assets dropped, which makes the app smaller *(release notes)*.
- RTMP Server: improved handling of a stream that ends, and a second connection-timeout setting.

## [0.2.13] - 2026-11-21 (build 33)

### Added *(release notes)*
- Waiting Feed: additional screen effects **Blink**, **Retro** and **Cat**.

## [0.2.12] - 2026-11-20 (build 32)

### Added *(release notes)*
- RTMP Server: new **Auto startup** toggle in the Advanced settings.
- RTMP Server: **Recheck** RTMP server performance.

### Changed
- RTMP Server accepts one publisher at a time; a second client is rejected.

## [0.2.11] - 2026-11-19 (build 31)

### Added *(release notes)*
- Compatibility with the GoggleViewR app.
- RTMP Server: **Advanced** button that reveals the advanced settings, with a **Hide Advanced** button to collapse them again.

### Changed *(release notes)*
- RTMP Server: the menu shrinks back to its original size when the server is turned off or Advanced is hidden.
- RTMP Server and Wi-Fi Liveview: the scroll bar stays visible.
- WebRTC: the menu shrinks back to its original size when Wireless stream is turned off.

## [0.2.10] - 2026-11-18 (build 30)

### Added *(release notes)*
- Waiting Feed: checkbox to switch the feature on or off.
- Waiting Feed: slider for the Logo mode, with opacity feedback while sliding the logo size.
- In-app **Release Notes** dialog.

### Changed
- Improved cleanup when exiting the app.

## [0.2.9] - 2026-11-18 (build 29)

### Added
- **Waiting Feed**: choose what is shown while no live video is available, either a custom logo image or a looping video picked from the phone.

### Changed
- Internal clean-up of the replay recorder.

## [0.2.8] - 2026-11-17 (build 28)

### Added
- Export the last Replay Before Loss clip to Downloads.

## [0.2.7] - 2026-11-17 (build 27)

### Added
- Features menu can be re-ordered by long-press and drag.
- RTMP Server tuning: port, receive buffer, flow window, latency catch-up, connection timeout, replace-current-stream, notices, auto-open and Wi-Fi performance mode, with Apply and Reset to default.
- Update check now asks for "install unknown apps" permission when needed.

## [0.2.6] - 2026-11-17 (build 26)

### Added
- **RTMP Server**: publish H.264 video from another device (for example a camera app or encoder) to `rtmp://<phone-ip>:4321/...` and watch it in GoggleView. Includes a settings panel, publisher/stream status and live decoding diagnostics. H.264 only.

## [0.2.5] - 2026-11-17 (build 25)

### Added
- **Features** menu that groups the optional tools, with a Back entry.

## [0.2.4] - 2026-11-16 (build 25)

### Added
- **Check Updates**: in-app update check, download and install of new builds.
- Permission to install packages (needed for the updater).

## [0.2.3] - 2026-11-16 (build 23)

### Added
- Wi-Fi diagnostic report: phone and device info, Wi-Fi link (SSID, RSSI, speed, frequency), DHCP, network validation state, live receive counters and the Wi-Fi Liveview settings in use, bundled with the session log for easy sharing.
- 64-bit build.

## [0.2.2] - 2026-11-16 (build 22)

### Added
- **Wi-Fi Liveview** panel with a performance mode (Gentle / Normal / Fast), receive buffer size, loss wait, resend speed and frame wait, plus live link stats.
- **RAM cleaner**: frees memory by stopping background apps before starting, while leaving screen-recording and gallery tools alone.

## [0.2.0] - 2026-11-14 (build 20)

### Added
- Read the goggles' Wi-Fi name (SSID) and password over the USB link, with a **Copy password** button.
- Warning dialog explaining which features are limited when using the goggles' Share Liveview to Mobile Device via Wi-Fi.
- 64-bit build (arm64-v8a).

## [0.1.9b] - 2026-11-13 (build 9)

### Added
- "ATTENTION" notice explaining that Replay Before Loss only saves the clip once the app no longer receives a live feed from the aircraft.

### Changed
- WebView caches (GPU, shader, code cache) are cleared on exit, and the app is smaller.

## [0.1.9] - 2026-11-13 (build 9)

### Added
- **Replay Before Loss (RBL)**: automatically saves the moments before the signal is lost. It detects the goggles' no-signal banner and standby picture, can be toggled ON/OFF, and saves the clip to Downloads.
- **Map Overlay** entry in the menu, and an option to open the Downloads folder.
- Session logger.

## [0.1.8] - 2026-11-12 (build 8)

### Added
- **Wi-Fi Liveview** receiver for DJI Goggles 3, with packet-loss recovery, Wi-Fi lock, performance statistics and a "No Goggles" state.
- Offline map placeholder so the map overlay can start without a downloaded region.

## [0.1.7] - 2026-11-11 (build 7)

### Added
- **Map Overlay**: shows the aircraft and phone position on a map above the video. Requires location permission.
- **Instant Replay**: tap to replay the last seconds of the feed and save the clip to Downloads.
- Shortcut to the goggles' hotspot settings.
- Diagnostic probe and log bundle for troubleshooting.
- "Press back again to exit" confirmation.

## [0.1.4] - 2026-11-06 (build 4)

First public build.

### Added
- Lightweight live-video viewer for DJI Goggles (V1, V2, Goggles 2, Goggles 3, N3, Integra, Racing Edition) over a USB accessory connection, running on phones and DJI RC 2.
- Hardware H.264 decoding with automatic IDR re-sync.
- **WebRTC wireless stream**: share the feed to a browser on the same Wi-Fi by address or QR code, with minimum and maximum bitrate settings.
- 32-bit (armeabi-v7a) and 64-bit (arm64-v8a) build.
