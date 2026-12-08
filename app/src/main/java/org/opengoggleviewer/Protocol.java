package org.opengoggleviewer;

/**
 * Opaque byte sequences that ask the goggles to start streaming live video.
 *
 * <p>These are interoperability constants: they are written to the USB accessory after it opens and
 * are sent verbatim. Both are framed with the same {@code 55 CC 49 57} container header used for
 * control traffic. Their exact semantics are not fully documented here.
 */
final class Protocol {
    private Protocol() {}

    static final byte[][] LIVEVIEW_START = {
        hex("55cc49572d000000552d04f20228f3fe40009902020000d507000000000013000d0063616d6361705f636f6d6d6f6e00000000d093923a"),
        hex("55cc49571b000000551b0475023cf4fe400088170000230041505000000000000258a63418"),
    };

    static byte[] hex(String s) {
        byte[] out = new byte[s.length() / 2];
        for (int i = 0; i < out.length; i++) {
            out[i] = (byte) Integer.parseInt(s.substring(2 * i, 2 * i + 2), 16);
        }
        return out;
    }
}
