# Outputs and extras

- **RTMP server** (`RtmpTune`, `rtmp-panel.html`): accepts H.264 publishers and
  opens the stream in the viewer. Tunables: receive buffer, latency catch-up
  (skip to next keyframe), connection timeout, flow window.
- **WebRTC broadcast** (`WebRtcGlue`, `WebRtcBroadcaster`, `SignalingServer`):
  `WebRtcBroadcaster.start(8080)` runs a NanoHTTPD/NanoWSD signaling server;
  `webrtc-panel.html` shows an IP and QR code, `webrtc-viewer.html` is the web
  client. Uses bundled libwebrtc (ARMv7 only, so 64-bit-only devices may not
  load it).
- **Wi-Fi source** (`WifiRx`, `WifiSet`, `wifi-panel.html`): alternative
  input labelled "DJI Goggles 3 (Wi-Fi)".
- **Recording** (`GvRec`): `MediaMuxer` writes `clip_tmp.mp4`, finalised to
  `clip.mp4`; `GvRecExp` handles export.
- **Map** (`GvMap`, `PbfFs`, `gvmap.html`): WebView served from
  `https://map.goggleview.local/` using a bundled `.osm.pbf` placeholder.
- **RAM cleaner** (`RamClean`): uses `KILL_BACKGROUND_PROCESSES`.
- **Reference download** (`RblDl`, `rbl_ref.bin`): not analysed.
