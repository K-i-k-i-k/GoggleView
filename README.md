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
| `UsbAccessorySource.java` / `TcpSource.java` | USB accessory and network input threads |
| `AccessUnitSplitter.java` | groups a raw H.264 stream into pictures, pure Java, unit tested |
| `Mp4Recorder.java` | MP4 recording via `MediaMuxer` |
| `VideoDecoder.java` | low-latency `MediaCodec` wrapper |
| `MainActivity.java` | permission flow, fullscreen surface, status overlay |

## Features

- Live video over the USB accessory link, fullscreen with a status overlay
- **NET** mode: H.264 over TCP (`host:port`, tap the USB/NET button). Both the container format above
  and a plain Annex-B stream are auto-detected; the connection retries on its own
- **REC**: records the stream to MP4 without re-encoding (saved to the app's `Movies` folder on the
  device, starts at the next keyframe)
- Decoder fallback: hardware low-latency, then plain hardware, then software; the live-view request is
  re-sent if the video stalls

## Build

Build it yourself, no CI is provided. You need JDK 17, the Android SDK (API 35) and Gradle:

```
gradle assembleDebug          # app/build/outputs/apk/debug/
gradle testDebugUnitTest
```

## Status

Framing, H.264 parsing and access-unit splitting are unit tested against synthetic data and real
encoder output. **The USB path, recording and the network input have not been tested on real hardware
or built on a device**, so expect rough edges; issues and pull requests with logs are welcome.
Not supported: audio, USB host mode, RTMP/WebRTC, maps, and telemetry/overlay data.

## License

[Creative Commons Attribution 4.0 International](https://creativecommons.org/licenses/by/4.0/) (CC BY 4.0), see [LICENSE](LICENSE).
You may share and adapt this project, including commercially, as long as you give appropriate credit,
provide a link to the license, and indicate if changes were made.
