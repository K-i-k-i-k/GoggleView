import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), "..", "tools"))
import duml

J = '{"v":1,"id":1,"method":"desktop.plugins"}'


class T(unittest.TestCase):
    def test_request_shape(self):
        f = duml.build_request(7, 3, J)
        self.assertEqual(f[0], 0x55)
        self.assertEqual(len(f), 35 + len(J) + 2)
        self.assertEqual(f[3], duml.crc8(f[:3]))
        self.assertEqual(f[11:15], b"PLB1")

    def test_roundtrip(self):
        r = duml.build_response(1, 3, '{"ok":true}')
        self.assertEqual(duml.parse_response(b"\x00\x01" + r, 3), '{"ok":true}')

    def test_wrong_request_id(self):
        r = duml.build_response(1, 4, "{}")
        self.assertIsNone(duml.parse_response(r, 3))

    def test_bad_crc(self):
        r = bytearray(duml.build_response(1, 3, "{}"))
        r[-1] ^= 1
        self.assertIsNone(duml.parse_response(bytes(r), 3))

    def test_status_rejected(self):
        r = duml.build_response(1, 3, "{}", status=5)
        with self.assertRaises(IOError):
            duml.parse_response(r, 3)


if __name__ == "__main__":
    unittest.main()
