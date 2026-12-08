"""Clean-room DUML-style frame builder/parser for the GoggleView control channel.

Layout and CRC parameters are documented in docs/duml-control.md.
"""
import struct

START = 0x55
SRC_HOST, DST_GOGGLES = 0x0A, 0x1E
TAG = b"PLB1"


def _crc(data: bytes, init: int, poly: int, mask: int) -> int:
    c = init
    for b in data:
        c ^= b
        for _ in range(8):
            c = (c >> 1) ^ poly if c & 1 else c >> 1
    return c & mask


def crc8(data: bytes) -> int:
    return _crc(data, 0x77, 0x8C, 0xFF)


def crc16(data: bytes) -> int:
    return _crc(data, 0x3692, 0x8408, 0xFFFF)


def _frame(src, dst, seq, req_id, payload: bytes, status: int) -> bytes:
    n = len(payload)
    total = 35 + n + 2
    if total > 1023:
        raise ValueError("frame too large for 10-bit length")
    f = bytearray(total)
    f[0] = START
    f[1] = total & 0xFF
    f[2] = ((total >> 8) & 3) | 0x04
    f[3] = crc8(bytes(f[:3]))
    f[4], f[5] = src, dst
    struct.pack_into("<H", f, 6, seq)
    f[8] = 0x40
    f[9], f[10] = 0x3F, 0x7F
    f[11:15] = TAG
    f[15:19] = bytes([1, 2, 3, 0])
    struct.pack_into("<III", f, 19, req_id, n, 0)
    struct.pack_into("<HH", f, 31, n, status)
    f[35:35 + n] = payload
    struct.pack_into("<H", f, total - 2, crc16(bytes(f[:total - 2])))
    return bytes(f)


def build_request(seq: int, req_id: int, json_text: str) -> bytes:
    return _frame(SRC_HOST, DST_GOGGLES, seq, req_id, json_text.encode(), 0)


def build_response(seq: int, req_id: int, json_text: str, status: int = 0) -> bytes:
    """Only for tests/simulation: swaps src/dst like a device reply."""
    return _frame(DST_GOGGLES, SRC_HOST, seq, req_id, json_text.encode(), status)


def parse_response(buf: bytes, req_id: int):
    """Scan buf for a valid response to req_id; return JSON text or None."""
    i = 0
    while i + 4 <= len(buf):
        if buf[i] != START:
            i += 1
            continue
        n = (((buf[i + 2] << 8) | buf[i + 1]) & 0x3FF)
        if n < 37 or i + n > len(buf):
            i += 1
            continue
        f = buf[i:i + n]
        ok = (crc8(f[:3]) == f[3]
              and crc16(f[:-2]) == struct.unpack_from("<H", f, n - 2)[0]
              and f[4] == DST_GOGGLES and f[5] == SRC_HOST
              and f[11:15] == TAG
              and struct.unpack_from("<I", f, 19)[0] == req_id)
        if ok:
            plen, status = struct.unpack_from("<HH", f, 31)
            if status:
                raise IOError(f"goggles rejected control request (status {status})")
            if plen + 37 <= n:
                return f[35:35 + plen].decode()
        i += max(n, 1)
    return None


if __name__ == "__main__":
    print(build_request(1, 1, '{"v":1,"id":1,"method":"desktop.plugins"}').hex(" "))
