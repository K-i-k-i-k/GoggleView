# Open Goggle Viewer

A small, open-source Android app that shows the live video feed from compatible FPV goggles on your
phone or tablet over a USB cable.

> **Not affiliated with DJI.** This project contains no DJI code or assets. See [DISCLAIMER.md](DISCLAIMER.md).

## How it works

1. The goggles connect to the phone in USB *accessory* mode, which launches the app.
2. The app opens the accessory and sends a start-of-live-view request.
3. The goggles reply with a stream of containers:

   ```
   55 CC <type> 57 <payload length: u32 LE> <payload>
   type 0x4A = H.264 Annex-B video     type 0x49 = control packets (ignored)
   ```
4. `FrameParser` splits the stream (and re-syncs on garbage), `H264` finds SPS/PPS and the picture
   size, and `VideoDecoder` feeds a hardware `MediaCodec` that renders directly to a `SurfaceView`.

| File | Role |
|---|---|
| `FrameParser.java` | container framing, pure Java, unit tested |
| `H264.java` | NAL splitting and SPS parsing, pure Java, unit tested |
| `Protocol.java` | start-of-live-view bytes |
| `UsbAccessorySource.java` | accessory I/O thread |
| `VideoDecoder.java` | low-latency `MediaCodec` wrapper |
| `MainActivity.java` | permission flow, fullscreen surface, status overlay |

## Build

Requires JDK 17 and the Android SDK (API 35).

```
gradle assembleDebug          # app/build/outputs/apk/debug/
gradle testDebugUnitTest
```

Every push also builds a debug APK in GitHub Actions (see the *build* workflow artifacts).

## Status

The framing and H.264 parsing are unit tested against real encoder output. **The USB path has not
yet been tested against real goggles**, so expect rough edges; issues and pull requests with logs
are welcome. The decoder falls back from hardware low-latency to plain hardware to a software decoder, and the
live-view request is re-sent if the video stalls. Not yet supported: audio, USB host mode,
recording, network (Wi-Fi/RTMP/WebRTC) inputs, telemetry overlay.

## License

[Creative Commons Attribution 4.0 International](https://creativecommons.org/licenses/by/4.0/) (CC BY 4.0), see [LICENSE](LICENSE).
You may share and adapt this project, including commercially, as long as you give appropriate credit,
provide a link to the license, and indicate if changes were made.
