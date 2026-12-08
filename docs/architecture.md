# Architecture

APK: `mod.goggleview` v0.3.2 (code 49), minSdk 26, targetSdk 36, 9 dex files,
one native library (`libjingle_peerconnection_so.so`, armeabi-v7a only).
~1,100 classes after decompile (jadx 1.5.1); many are Kotlin runtime and
libwebrtc Java bindings.

| Package | Role |
|---|---|
| `app.gogglesstream` | USB bridge: `UsbBridgeService` (foreground service), `RndisLink`, `RndisInterfaces`, `UserTcpStack`, `UserTcpSocket`, `Duml`, `GogglesControl` |
| `com.visor.viewer` | Viewer core: `MainActivity` (stream loop, decoder), `NalSplitter`, `AuJoin`, `HevcFix`, `UsbNet`, `AppLog` |
| `mod.goggleview` | UI and features: main activity, feature menu, recording (`GvRec`), map (`GvMap`, `PbfFs`), Wi-Fi source (`WifiRx`, `WifiSet`), WebRTC glue, RTMP tuning, updater (`UpdChk`, `UpdRx`), SEI probes, `IntegrityGuard` |
| `io.basco.djiaoa` | WebRTC broadcaster, signaling server, H.264 SPS parsing, decoder-to-capturer bridge |
| `fi.iki.elonen` | NanoHTTPD / NanoWSD (embedded HTTP + WebSocket) |
| `org.webrtc` | libwebrtc Java bindings |
| `vk.kotlin` | Relocated Kotlin stdlib |
| `a` | Small obfuscated helpers |

Components in the manifest: `mod.goggleview.MainActivity` (launcher, also
handles `USB_DEVICE_ATTACHED`), `mod.goggleview.WaitPick`,
`com.visor.viewer.MainActivity` (landscape, not exported), and the
`app.gogglesstream.UsbBridgeService` foreground service
(`foregroundServiceType=connectedDevice`).

## Data flow

```
Goggles 3 ──USB──▶ UsbBridgeService ──RNDIS frames──▶ UserTcpStack
                        │                                 │
                        │ (control iface 4, DUML/JSON)    ▼ TCP 192.168.60.2:9100
                        ▼                              NalSplitter → HevcFix → MediaCodec
                  GogglesControl                           │
                                                           ├─▶ screen (viewer)
                                                           ├─▶ GvRec (MP4 clip)
                                                           ├─▶ WebRTC broadcaster (:8080 signaling)
                                                           └─▶ SEI probes (debug)
RTMP publisher ──▶ built-in RTMP server ──▶ same viewer pipeline
```
