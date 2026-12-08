# Open questions / not analysed

- Which USB PID (`0x1020` vs `0x20`) real goggles use in PC Sim mode.
- The exact HEVC rewrites performed by `HevcFix`.
- Meaning of the SEI payloads from the goggles.
- Contents and purpose of `rbl_ref.bin` and `RblDl`.
- Full `UserTcpStack` behaviour (retransmit, windowing).
- RTMP implementation details beyond the tuning knobs.
- Whether the ARMv7-only native library blocks arm64-only devices.

Analysis was static (jadx 1.5.1); nothing was run against real hardware.
