# GoggleView

A lightweight live-video viewer for DJI Goggles on Android phones and the DJI RC 2.

**Current version:** v0.3.2 (build 49). See [CHANGELOG.md](CHANGELOG.md) for the full history from v0.1.4.

## Features

- Live goggles video over USB (H.264 hardware decoding)
- Wi-Fi Liveview receiver with loss recovery and a performance mode
- WebRTC wireless stream to any browser on the same network
- RTMP Server input (H.264)
- Map Overlay with SAVE MAP
- Instant Replay and Replay Before Loss
- Waiting Feed (logo, video, Blink and Retro effects)
- Goggles Wi-Fi name and password reader
- In-app update check and release notes

## Repository layout

```
app/src/main/assets/   web panels (WebRTC, RTMP, Wi-Fi), map, viewer page, offline map placeholder
app/src/main/res/      menu icons, popup background, launcher icon, USB accessory filter
CHANGELOG.md
LICENSE
```

This repository holds the app's resources and documentation. Compiled APKs are not committed (see `.gitignore`).

## License

Licensed under the [Creative Commons Attribution 4.0 International](https://creativecommons.org/licenses/by/4.0/) license (CC BY 4.0). See [LICENSE](LICENSE).
