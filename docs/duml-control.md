# Control channel (DUML-framed JSON)

A separate USB interface (**interface id 4, alt 0**) exposes two bulk
endpoints: **OUT `0x04`** and **IN `0x85`**. `GogglesControl` claims it and
exchanges DUML-style frames carrying a JSON request.

## Frame layout (little-endian)

| Offset | Size | Field | Value in requests |
|---|---|---|---|
| 0 | 1 | Start | `0x55` |
| 1 | 1 | Length low byte | total frame length |
| 2 | 1 | `((len>>8)&3) \| 0x04` | length high bits + version |
| 3 | 1 | CRC-8 of bytes 0..2 | init `0x77`, reflected poly `0x8C` |
| 4 | 1 | Source | `0x0A` |
| 5 | 1 | Destination | `0x1E` |
| 6 | 2 | Sequence | increments per call |
| 8 | 1 | Command type | `0x40` |
| 9 | 1 | Fixed | `0x3F` |
| 10 | 1 | Fixed | `0x7F` |
| 11 | 4 | Tag | ASCII `PLB1` |
| 15 | 3 | Fixed | `01 02 03` |
| 18 | 1 | | `00` |
| 19 | 4 | Request ID | increments per call |
| 23 | 4 | JSON length | |
| 27 | 4 | Reserved | 0 |
| 31 | 2 | JSON length (16-bit) | |
| 33 | 2 | Status | 0 in requests; non-zero in a response = rejected |
| 35 | n | JSON (UTF-8) | |
| end-2 | 2 | CRC-16 of all prior bytes | init `0x3692`, reflected poly `0x8408` |

Total length = `35 + n + 2`; the length field is 10 bits (max 1023).

Responses swap source/destination (`0x1E` → `0x0A`), echo the tag and request
ID, and are located by scanning for `0x55` and validating both CRCs.

## Methods seen
```json
{"v":1,"id":1,"method":"desktop.plugins"}
```
`desktop.plugins` returns the list of on-goggle plugins; the app displays
the first 3,500 characters in its status line. No other method was found in
v0.3.2. A clean-room implementation is in `tools/duml.py`.
