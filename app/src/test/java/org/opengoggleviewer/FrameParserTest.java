package org.opengoggleviewer;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import org.junit.Test;

public class FrameParserTest {
    private static byte[] container(int type, byte[] payload) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        o.write(0x55); o.write(0xCC); o.write(type); o.write(0x57);
        int n = payload.length;
        o.write(n); o.write(n >> 8); o.write(n >> 16); o.write(n >> 24);
        o.write(payload, 0, n);
        return o.toByteArray();
    }

    private static final class Rec implements FrameParser.Listener {
        final ByteArrayOutputStream video = new ByteArrayOutputStream();
        int control;
        public void onVideo(byte[] b, int o, int l) { video.write(b, o, l); }
        public void onControl(byte[] b, int o, int l) { control++; }
    }

    @Test public void splitsAcrossArbitraryChunks() {
        Rec r = new Rec();
        FrameParser p = new FrameParser(r);
        byte[] a = container(FrameParser.TYPE_VIDEO, new byte[]{1, 2, 3});
        byte[] c = container(FrameParser.TYPE_CONTROL, new byte[]{9, 9});
        byte[] d = container(FrameParser.TYPE_VIDEO, new byte[]{4, 5});
        byte[] all = new byte[a.length + c.length + d.length];
        System.arraycopy(a, 0, all, 0, a.length);
        System.arraycopy(c, 0, all, a.length, c.length);
        System.arraycopy(d, 0, all, a.length + c.length, d.length);
        for (byte b : all) p.feed(new byte[]{b}, 0, 1);
        assertArrayEquals(new byte[]{1, 2, 3, 4, 5}, r.video.toByteArray());
        assertEquals(1, r.control);
        assertEquals(2, p.videoFrames());
    }

    @Test public void resyncsAfterGarbage() {
        Rec r = new Rec();
        FrameParser p = new FrameParser(r);
        byte[] f = container(FrameParser.TYPE_VIDEO, new byte[]{7});
        byte[] junk = {0x13, 0x55, 0x00, 0x55, (byte) 0xCC, 0x01};
        byte[] all = new byte[junk.length + f.length];
        System.arraycopy(junk, 0, all, 0, junk.length);
        System.arraycopy(f, 0, all, junk.length, f.length);
        p.feed(all, 0, all.length);
        assertArrayEquals(new byte[]{7}, r.video.toByteArray());
        assertTrue(p.skippedBytes() > 0);
    }

    @Test public void rejectsOversizedLength() {
        Rec r = new Rec();
        FrameParser p = new FrameParser(r);
        byte[] bad = {0x55, (byte) 0xCC, 0x4A, 0x57, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, 0x7F};
        byte[] f = container(FrameParser.TYPE_VIDEO, new byte[]{1});
        p.feed(bad, 0, bad.length);
        p.feed(f, 0, f.length);
        assertArrayEquals(new byte[]{1}, r.video.toByteArray());
    }
}
