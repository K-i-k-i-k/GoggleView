package mod.goggleview.util;
public final class AuJoin {
    private static int codec;
    private static byte[] cur;
    private static int curLen;
    private static boolean hasVcl;

    static AuJoin()
    {
        byte[] v0_1 = new byte[262144];
        mod.goggleview.util.AuJoin.cur = v0_1;
        return;
    }

    private AuJoin()
    {
        return;
    }

    public static declared_synchronized byte[] add(byte[] p7, int p8)
    {
        byte[] v2_1 = 0;
        if (p8 >= 6) {
            if (mod.goggleview.util.AuJoin.codec == 0) {
                byte[] v1_13 = mod.goggleview.util.AuJoin.detect(p7);
                mod.goggleview.util.AuJoin.codec = v1_13;
                if (v1_13 == null) {
                    return 0;
                }
            }
            if ((mod.goggleview.util.AuJoin.curLen > 0) && ((mod.goggleview.util.AuJoin.hasVcl) && (mod.goggleview.util.AuJoin.startsNewAu(p7, p8)))) {
                v2_1 = java.util.Arrays.copyOf(mod.goggleview.util.AuJoin.cur, mod.goggleview.util.AuJoin.curLen);
                mod.goggleview.util.AuJoin.curLen = 0;
                mod.goggleview.util.AuJoin.hasVcl = 0;
            }
            byte[] v1_5 = mod.goggleview.util.AuJoin.curLen;
            byte[] v5 = mod.goggleview.util.AuJoin.cur;
            if ((v1_5 + p8) > v5.length) {
                mod.goggleview.util.AuJoin.cur = java.util.Arrays.copyOf(v5, Math.max((v5.length * 2), (v1_5 + p8)));
            }
            System.arraycopy(p7, 0, mod.goggleview.util.AuJoin.cur, mod.goggleview.util.AuJoin.curLen, p8);
            mod.goggleview.util.AuJoin.curLen = (mod.goggleview.util.AuJoin.curLen + p8);
            if (mod.goggleview.util.AuJoin.isVcl(p7)) {
                mod.goggleview.util.AuJoin.hasVcl = 1;
            }
            return v2_1;
        } else {
            return 0;
        }
    }

    private static int detect(byte[] p4)
    {
        int v4_1 = p4[4];
        if (((v4_1 & 128) != 0) || ((v4_1 & 31) != 7)) {
            int v0_1 = (((v4_1 & 255) >> 1) & 63);
            if (((v4_1 & 129) != 0) || ((v0_1 != 32) && (v0_1 != 33))) {
                return 0;
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public static declared_synchronized int flags(byte[] p8)
    {
        int v2 = 0;
        while ((v2 + 5) < p8.length) {
            if ((p8[v2] == null) && ((p8[(v2 + 1)] == null) && ((p8[(v2 + 2)] == null) && (p8[(v2 + 3)] == 1)))) {
                int v3_6 = p8[(v2 + 4)];
                if (mod.goggleview.util.AuJoin.codec != 2) {
                    if ((v3_6 & 31) == 5) {
                        return 1;
                    }
                } else {
                    int v3_10 = (((v3_6 & 255) >> 1) & 63);
                    if ((v3_10 >= 16) && (v3_10 <= 21)) {
                        return 1;
                    }
                }
            }
            v2++;
        }
        return 0;
    }

    private static boolean isVcl(byte[] p5)
    {
        int v5_1 = p5[4];
        int v3 = 0;
        if (mod.goggleview.util.AuJoin.codec != 2) {
            int v5_4 = (v5_1 & 31);
            if ((v5_4 >= 1) && (v5_4 <= 5)) {
                v3 = 1;
            }
            return v3;
        } else {
            if ((((v5_1 & 255) >> 1) & 63) < 32) {
                v3 = 1;
            }
            return v3;
        }
    }

    public static declared_synchronized String mime(byte[] p2)
    {
        int v0_1;
        int v0_0 = mod.goggleview.util.AuJoin.codec;
        if (v0_0 != 2) {
            if (v0_0 != 1) {
                v0_1 = 0;
            } else {
                v0_1 = "video/avc";
            }
        } else {
            v0_1 = "video/hevc";
        }
        return v0_1;
    }

    public static declared_synchronized void reset()
    {
        mod.goggleview.util.AuJoin.codec = 0;
        mod.goggleview.util.AuJoin.curLen = 0;
        mod.goggleview.util.AuJoin.hasVcl = 0;
        return;
    }

    private static boolean startsNewAu(byte[] p7, int p8)
    {
        int v0_1 = p7[4];
        int v5 = 0;
        if (mod.goggleview.util.AuJoin.codec != 2) {
            int v0_4 = (v0_1 & 31);
            if ((v0_4 != 9) && ((v0_4 != 6) && ((v0_4 != 7) && (v0_4 != 8)))) {
                if (((v0_4 == 1) || (v0_4 == 5)) && ((p8 > 5) && ((p7[5] & 128) != 0))) {
                    v5 = 1;
                }
                return v5;
            } else {
                return 1;
            }
        } else {
            int v0_3 = (((v0_1 & 255) >> 1) & 63);
            if ((v0_3 != 35) && ((v0_3 != 32) && ((v0_3 != 33) && ((v0_3 != 34) && (v0_3 != 39))))) {
                if ((v0_3 < 32) && ((p8 > 6) && ((p7[6] & 128) != 0))) {
                    v5 = 1;
                }
                return v5;
            } else {
                return 1;
            }
        }
    }
}
