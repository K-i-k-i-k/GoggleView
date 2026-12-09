package mod.goggleview;
public final class DumlProbe {
    private static long bytes;
    private static int cand;
    private static int chunks;
    private static int crc16Ok;
    private static int crc8Ok;
    private static String hexHead;
    private static long lastLog;
    private static double lat;
    private static double lon;
    private static int posCount;
    private static final java.util.HashMap seen;

    static DumlProbe()
    {
        mod.goggleview.DumlProbe.lat = 9221120237041090560;
        mod.goggleview.DumlProbe.lon = 9221120237041090560;
        mod.goggleview.DumlProbe.seen = new java.util.HashMap();
        mod.goggleview.DumlProbe.hexHead = "";
        return;
    }

    private DumlProbe()
    {
        return;
    }

    public static void clear()
    {
        mod.goggleview.DumlProbe.posCount = 0;
        mod.goggleview.DumlProbe.lat = 9221120237041090560;
        mod.goggleview.DumlProbe.lon = 9221120237041090560;
        return;
    }

    public static int crc16(byte[] p5, int p6, int p7)
    {
        int v0_0 = 13970;
        int v3 = 0;
        while (v3 < p7) {
            v0_0 ^= (p5[(p6 + v3)] & 255);
            int v1_0 = 0;
            while (v1_0 < 8) {
                if ((v0_0 & 1) == 0) {
                    v0_0 >>= 1;
                } else {
                    v0_0 = ((v0_0 >> 1) ^ 33800);
                }
                v1_0++;
            }
            v3++;
        }
        return (v0_0 & 65535);
    }

    public static int crc8(byte[] p5, int p6, int p7)
    {
        int v0_0 = 119;
        int v3 = 0;
        while (v3 < p7) {
            v0_0 ^= (p5[(p6 + v3)] & 255);
            int v1_0 = 0;
            while (v1_0 < 8) {
                if ((v0_0 & 1) == 0) {
                    v0_0 >>= 1;
                } else {
                    v0_0 = ((v0_0 >> 1) ^ 140);
                }
                v1_0++;
            }
            v3++;
        }
        return (v0_0 & 255);
    }

    private static double dbl(byte[] p6, int p7)
    {
        long v2_0 = 0;
        double v0_0 = 7;
        while (v0_0 >= 0) {
            v2_0 = ((v2_0 << 8) | ((long) (p6[(p7 + v0_0)] & 255)));
            v0_0--;
        }
        return Double.longBitsToDouble(v2_0);
    }

    public static declared_synchronized String feed(byte[] p12, int p13)
    {
        try {
            mod.goggleview.DumlProbe.chunks = (mod.goggleview.DumlProbe.chunks + 1);
            mod.goggleview.DumlProbe.bytes = (mod.goggleview.DumlProbe.bytes + ((long) p13));
        } catch (int v0_66) {
            throw v0_66;
        }
        if ((mod.goggleview.DumlProbe.chunks <= 2) && (p13 >= 32)) {
            mod.goggleview.DumlProbe.hexHead = new StringBuilder().append(mod.goggleview.DumlProbe.hexHead).append("c").append(mod.goggleview.DumlProbe.chunks).append("[").append(mod.goggleview.DumlProbe.hex(p12, 32)).append("] ").toString();
        }
        String v1_15 = 0;
        while ((v1_15 + 13) <= p13) {
            int v0_26;
            if (p12[v1_15] == 85) {
                int v0_21 = (p12[(v1_15 + 2)] & 255);
                int v2_4 = ((p12[(v1_15 + 1)] & 255) | ((v0_21 & 3) << 8));
                if (((v0_21 & 252) != 4) || ((v2_4 < 13) || (v2_4 > 1023))) {
                    v0_26 = v1_15;
                } else {
                    if ((v1_15 + v2_4) <= p13) {
                        mod.goggleview.DumlProbe.cand = (mod.goggleview.DumlProbe.cand + 1);
                        if (mod.goggleview.DumlProbe.crc8(p12, v1_15, 3) == (p12[(v1_15 + 3)] & 255)) {
                            int v0_44;
                            mod.goggleview.DumlProbe.crc8Ok = (mod.goggleview.DumlProbe.crc8Ok + 1);
                            double v4_9 = ((p12[(v1_15 + 10)] & 255) | ((p12[(v1_15 + 9)] & 255) << 8));
                            int v0_42 = ((Integer) mod.goggleview.DumlProbe.seen.get(Integer.valueOf(v4_9)));
                            double v6_7 = Integer.valueOf(v4_9);
                            if (v0_42 != 0) {
                                v0_44 = (v0_42.intValue() + 1);
                            } else {
                                v0_44 = 1;
                            }
                            mod.goggleview.DumlProbe.seen.put(v6_7, Integer.valueOf(v0_44));
                            if (mod.goggleview.DumlProbe.crc16(p12, v1_15, (v2_4 - 2)) == ((p12[((v1_15 + v2_4) - 2)] & 255) | ((p12[((v1_15 + v2_4) - 1)] & 255) << 8))) {
                                mod.goggleview.DumlProbe.crc16Ok = (mod.goggleview.DumlProbe.crc16Ok + 1);
                            }
                            if ((v4_9 == 835) && (v2_4 >= 29)) {
                                double v4_11 = Math.toDegrees(mod.goggleview.DumlProbe.dbl(p12, (v1_15 + 11)));
                                double v6_9 = Math.toDegrees(mod.goggleview.DumlProbe.dbl(p12, (v1_15 + 19)));
                                if ((Math.abs(v6_9) <= 4636033603912859648) && ((Math.abs(v4_11) <= 4640537203540230144) && ((v6_9 != 0) || (v4_11 != 0)))) {
                                    mod.goggleview.DumlProbe.lat = v6_9;
                                    mod.goggleview.DumlProbe.lon = v4_11;
                                    mod.goggleview.DumlProbe.posCount = (mod.goggleview.DumlProbe.posCount + 1);
                                }
                            }
                            v0_26 = ((v2_4 - 1) + v1_15);
                        } else {
                            v0_26 = v1_15;
                        }
                    } else {
                        v0_26 = v1_15;
                    }
                }
            } else {
                v0_26 = v1_15;
            }
            v1_15 = (v0_26 + 1);
        }
        int v0_17;
        int v0_72 = System.currentTimeMillis();
        if ((v0_72 - mod.goggleview.DumlProbe.lastLog) >= 3000) {
            mod.goggleview.DumlProbe.lastLog = v0_72;
            double v4_16 = new StringBuilder("DUML probe: bytes=").append(mod.goggleview.DumlProbe.bytes).append(" chunks=").append(mod.goggleview.DumlProbe.chunks).append(" cand=").append(mod.goggleview.DumlProbe.cand).append(" crc8=").append(mod.goggleview.DumlProbe.crc8Ok).append(" crc16=").append(mod.goggleview.DumlProbe.crc16Ok);
            int v5_9 = mod.goggleview.DumlProbe.seen.entrySet().iterator();
            String v1_4 = 0;
            while (v5_9.hasNext()) {
                int v0_88 = ((java.util.Map$Entry) v5_9.next());
                int v2_6 = (v1_4 + 1);
                if (v1_4 >= 12) {
                    break;
                }
                String v1_32 = ((Integer) v0_88.getKey()).intValue();
                v4_16.append(" | ").append(Integer.toHexString((v1_32 >> 8))).append(47).append(Integer.toHexString((v1_32 & 255))).append(120).append(v0_88.getValue());
                v1_4 = v2_6;
            }
            if (mod.goggleview.DumlProbe.posCount > 0) {
                v4_16.append(" | POS ").append(mod.goggleview.DumlProbe.lat).append(44).append(mod.goggleview.DumlProbe.lon).append(" n=").append(mod.goggleview.DumlProbe.posCount);
            }
            if (mod.goggleview.DumlProbe.hexHead.length() > 0) {
                v4_16.append(" | head ").append(mod.goggleview.DumlProbe.hexHead);
                mod.goggleview.DumlProbe.hexHead = "";
            }
            v0_17 = v4_16.toString();
            android.util.Log.i("GVduml", v0_17);
            mod.goggleview.GvMap.file(v0_17);
            return v0_17;
        } else {
            v0_17 = 0;
            return v0_17;
        }
    }

    private static String hex(byte[] p4, int p5)
    {
        StringBuilder v1_1 = new StringBuilder();
        int v0_0 = 0;
        while (v0_0 < p5) {
            int v2_3 = (p4[v0_0] & 255);
            if (v2_3 < 16) {
                v1_1.append(48);
            }
            v1_1.append(Integer.toHexString(v2_3));
            v1_1.append(32);
            v0_0++;
        }
        return v1_1.toString();
    }

    public static void remote(String p6)
    {
        try {
            Throwable v0_3 = p6.split(",");
            double v2 = Double.parseDouble(v0_3[0]);
            double v4 = Double.parseDouble(v0_3[1]);
            mod.goggleview.DumlProbe.lat = v2;
            mod.goggleview.DumlProbe.lon = v4;
            mod.goggleview.DumlProbe.posCount = (mod.goggleview.DumlProbe.posCount + 1);
            return;
        } catch (Throwable v0) {
            return;
        }
    }

    public static String snapshot()
    {
        String v0_0 = mod.goggleview.DumlProbe.posCount;
        if (v0_0 > null) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(mod.goggleview.DumlProbe.lat);
            v1_1.append(44);
            v1_1.append(mod.goggleview.DumlProbe.lon);
            v1_1.append(44);
            v1_1.append(v0_0);
            return v1_1.toString();
        } else {
            return "";
        }
    }
}
