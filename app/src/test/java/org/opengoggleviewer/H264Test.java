package org.opengoggleviewer;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

public class H264Test {
    // 1920x1080 High profile SPS produced by x264 (cropped from 1088 to 1080)
    private static final byte[] SPS_1080 = Protocol.hex("67f40028919b280f0044fc4e0220000003002000000781e30632c0");

    @Test public void parsesSpsDimensions() {
        H264.SpsInfo i = H264.parseSps(SPS_1080, 0, SPS_1080.length);
        assertNotNull(i);
        assertEquals(1920, i.width);
        assertEquals(1080, i.height);
    }

    @Test public void splitsNalUnits() {
        byte[] s = {0, 0, 0, 1, 0x67, 1, 2, 0, 0, 1, 0x68, 3, 0, 0, 0, 1, 0x65, 4, 5};
        final List<Integer> types = new ArrayList<>();
        H264.forEachNal(s, 0, s.length, (a, st, e, t) -> types.add(t * 1000 + (e - st)));
        assertEquals(List.of(7 * 1000 + 3, 8 * 1000 + 2, 5 * 1000 + 3), types);
    }

    @Test public void truncatedSpsReturnsNull() {
        assertNull(H264.parseSps(SPS_1080, 0, 6));
    }
}
