# Video pipeline

1. **Transport** - TCP stream from `192.168.60.2:9100` (or RTMP/Wi-Fi source).
2. **`NalSplitter`** - scans for Annex-B start codes (`00 00 01`), emits NAL
   units, caps a NAL at 2 MiB and resyncs on overflow.
3. **`AuJoin`** - groups NALs into access units.
4. **`HevcFix`** - parses and rewrites HEVC SPS/PPS (own bit reader/writer,
   tables for 16 SPS / 64 PPS) so the platform decoder accepts the stream.
   Exact rewrite rules were not documented here.
5. **Decode** - `android.media.MediaCodec`; `createDecoder()` prefers a
   hardware codec and has a software fallback path.
6. **H.264 path** - `io.basco.djiaoa.VideoDecoder` and `H264Sps` handle H.264
   for the WebRTC/RTMP side.

## SEI inspection
`VisorSei.peek` and `SeiDump` look at HEVC prefix/suffix SEI NALs (types 39 and
40), count payload types and log the first bytes. This looks like a
discovery/debug aid for finding telemetry in the stream; no decoded OSD
fields were found in v0.3.2.
