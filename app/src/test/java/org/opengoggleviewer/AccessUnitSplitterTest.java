package org.opengoggleviewer;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

public class AccessUnitSplitterTest {
    private static byte[] nal(boolean long4, int... b) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        if (long4) o.write(0);
        o.write(0); o.write(0); o.write(1);
        for (int x : b) o.write(x);
        return o.toByteArray();
    }

    private static byte[] cat(byte[]... parts) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        for (byte[] p : parts) o.write(p, 0, p.length);
        return o.toByteArray();
    }

    @Test public void groupsNalsIntoPictures() {
        byte[] au1 = cat(nal(true, 0x67, 1, 2), nal(true, 0x68, 3), nal(true, 0x65, 0x88, 9, 9));
        byte[] au2 = cat(nal(true, 0x41, 0x9A, 5, 5, 5));
        byte[] au3 = cat(nal(true, 0x06, 7), nal(true, 0x41, 0x9A, 6));
        byte[] stream = cat(au1, au2, au3);

        final List<byte[]> out = new ArrayList<>();
        AccessUnitSplitter s = new AccessUnitSplitter((b, o, l) -> out.add(java.util.Arrays.copyOfRange(b, o, o + l)));
        for (byte x : stream) s.feed(new byte[]{x}, 0, 1); // worst case: one byte at a time
        s.flush();

        assertEquals(3, out.size());
        assertArrayEquals(au1, out.get(0));
        assertArrayEquals(au2, out.get(1));
        assertArrayEquals(au3, out.get(2));
    }

    @Test public void secondSliceOfSamePictureStaysTogether() {
        byte[] first = cat(nal(true, 0x65, 0x88, 1), nal(true, 0x65, 0x10, 2)); // second slice: first_mb != 0
        byte[] next = nal(true, 0x41, 0x9A, 3);
        final List<Integer> sizes = new ArrayList<>();
        AccessUnitSplitter s = new AccessUnitSplitter((b, o, l) -> sizes.add(l));
        byte[] all = cat(first, next);
        s.feed(all, 0, all.length);
        s.flush();
        assertEquals(2, sizes.size());
        assertEquals(first.length, (int) sizes.get(0));
    }
}
