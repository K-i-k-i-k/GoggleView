package org.opengoggleviewer;

/** Minimal H.264 Annex-B helpers: NAL splitting and SPS dimension parsing. */
public final class H264 {
    public static final int NAL_SLICE_IDR = 5;
    public static final int NAL_SPS = 7;
    public static final int NAL_PPS = 8;

    private H264() {}

    public interface NalVisitor {
        /** @param start index of the NAL header byte, @param end exclusive end (start code of next NAL excluded) */
        void onNal(byte[] a, int start, int end, int type);
    }

    public static void forEachNal(byte[] a, int off, int len, NalVisitor v) {
        int limit = off + len;
        int cur = -1; // start of current NAL header
        int i = off;
        while (i + 2 < limit) {
            if (a[i] == 0 && a[i + 1] == 0 && a[i + 2] == 1) {
                if (cur >= 0) {
                    int e = i;
                    while (e > cur && a[e - 1] == 0) e--; // trailing zero of a 4-byte start code
                    v.onNal(a, cur, e, a[cur] & 0x1F);
                }
                cur = i + 3;
                i += 3;
            } else {
                i++;
            }
        }
        if (cur >= 0 && cur < limit) v.onNal(a, cur, limit, a[cur] & 0x1F);
    }

    public static final class SpsInfo {
        public final int width, height;
        SpsInfo(int w, int h) { width = w; height = h; }
        @Override public String toString() { return width + "x" + height; }
    }

    /** Parses an SPS NAL (starting at its header byte). Returns null if truncated or invalid. */
    public static SpsInfo parseSps(byte[] a, int start, int end) {
        try {
            return parseSpsUnchecked(a, start, end);
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static SpsInfo parseSpsUnchecked(byte[] a, int start, int end) {
        // strip header byte and emulation-prevention bytes
        byte[] r = new byte[end - start - 1];
        int n = 0, zeros = 0;
        for (int i = start + 1; i < end; i++) {
            int b = a[i] & 0xFF;
            if (zeros >= 2 && b == 3) { zeros = 0; continue; }
            r[n++] = (byte) b;
            zeros = (b == 0) ? zeros + 1 : 0;
        }
        Bits br = new Bits(r, n);
        int profile = br.u(8);
        br.u(8); br.u(8); // constraint flags, level
        br.ue();          // sps id
        int chroma = 1;
        boolean separate = false;
        switch (profile) {
            case 100: case 110: case 122: case 244: case 44: case 83: case 86:
            case 118: case 128: case 138: case 139: case 134: case 135:
                chroma = br.ue();
                if (chroma == 3) separate = br.u(1) == 1;
                br.ue(); br.ue(); br.u(1);
                if (br.u(1) == 1) {
                    int lists = chroma != 3 ? 8 : 12;
                    for (int i = 0; i < lists; i++) {
                        if (br.u(1) == 1) skipScalingList(br, i < 6 ? 16 : 64);
                    }
                }
                break;
            default:
                break;
        }
        br.ue(); // log2_max_frame_num_minus4
        int pocType = br.ue();
        if (pocType == 0) {
            br.ue();
        } else if (pocType == 1) {
            br.u(1); br.se(); br.se();
            int cnt = br.ue();
            for (int i = 0; i < cnt; i++) br.se();
        }
        br.ue(); br.u(1); // max_num_ref_frames, gaps
        int wMbs = br.ue() + 1;
        int hMapUnits = br.ue() + 1;
        int frameMbsOnly = br.u(1);
        if (frameMbsOnly == 0) br.u(1);
        br.u(1); // direct_8x8_inference
        int cropL = 0, cropR = 0, cropT = 0, cropB = 0;
        if (br.u(1) == 1) { cropL = br.ue(); cropR = br.ue(); cropT = br.ue(); cropB = br.ue(); }
        int cat = separate ? 0 : chroma;
        int fm = 2 - frameMbsOnly;
        int cropUnitX = cat == 0 ? 1 : (cat == 3 ? 1 : 2);
        int subH = cat == 1 ? 2 : 1;
        int cropUnitY = (cat == 0 ? 1 : subH) * fm;
        int w = wMbs * 16 - cropUnitX * (cropL + cropR);
        int h = fm * hMapUnits * 16 - cropUnitY * (cropT + cropB);
        if (w <= 0 || h <= 0 || w > 8192 || h > 8192) return null;
        return new SpsInfo(w, h);
    }

    private static void skipScalingList(Bits br, int size) {
        int last = 8, next = 8;
        for (int j = 0; j < size; j++) {
            if (next != 0) next = (last + br.se() + 256) % 256;
            last = next == 0 ? last : next;
        }
    }

    private static final class Bits {
        private final byte[] d; private final int bits; private int pos;
        Bits(byte[] d, int len) { this.d = d; this.bits = len * 8; }
        int u(int n) {
            int v = 0;
            for (int i = 0; i < n; i++) {
                if (pos >= bits) throw new IllegalStateException("truncated");
                v = (v << 1) | ((d[pos >> 3] >> (7 - (pos & 7))) & 1);
                pos++;
            }
            return v;
        }
        int ue() {
            int z = 0;
            while (u(1) == 0) { if (++z > 31) throw new IllegalStateException("bad ue"); }
            return z == 0 ? 0 : (int) ((1L << z) - 1 + (z == 32 ? 0 : u(z)));
        }
        int se() {
            int k = ue();
            return (k & 1) == 1 ? (k + 1) / 2 : -(k / 2);
        }
    }
}
