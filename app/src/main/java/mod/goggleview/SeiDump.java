package mod.goggleview;
public final class SeiDump {
    private static final char[] HEX;
    private static final StringBuilder buf;
    private static int curMs;
    private static boolean failed;
    private static final java.util.HashMap gpsHits;
    private static final java.util.HashMap gpsLast;
    private static final java.util.HashMap gpsLogT;
    private static int isoN;
    private static final int[] isoRing;
    private static final java.util.HashMap last;
    private static long lastDecT;
    private static long lastFlush;
    private static double lastIso;
    private static int lastMs;
    private static final java.util.HashMap lastT;
    private static int liveCodec;
    private static int liveMs;
    private static int liveN;
    private static final int[] liveRing;
    private static long liveT;
    private static int markN;
    private static java.io.OutputStream os;
    private static java.text.SimpleDateFormat tf;

    static SeiDump()
    {
        mod.goggleview.SeiDump.buf = new StringBuilder();
        mod.goggleview.SeiDump.last = new java.util.HashMap();
        mod.goggleview.SeiDump.lastT = new java.util.HashMap();
        mod.goggleview.SeiDump.HEX = "0123456789abcdef".toCharArray();
        mod.goggleview.SeiDump.gpsLast = new java.util.HashMap();
        mod.goggleview.SeiDump.gpsHits = new java.util.HashMap();
        mod.goggleview.SeiDump.gpsLogT = new java.util.HashMap();
        mod.goggleview.SeiDump.lastMs = -2;
        mod.goggleview.SeiDump.lastIso = -4616189618054758400;
        int[] v0_12 = new int[30];
        mod.goggleview.SeiDump.isoRing = v0_12;
        mod.goggleview.SeiDump.curMs = -1;
        mod.goggleview.SeiDump.liveMs = -1;
        int[] v0_16 = new int[30];
        mod.goggleview.SeiDump.liveRing = v0_16;
        return;
    }

    public SeiDump()
    {
        return;
    }

    private static void cand(int p10, int p11, int p12, String p13, double p14, double p16, long p18)
    {
        if ((!Double.isNaN(p14)) && ((!Double.isNaN(p16)) && ((Math.abs(p14) <= 4636033603912859648) && ((Math.abs(p16) <= 4640537203540230144) && ((Math.abs(p14) >= 4602678819172646912) && (Math.abs(p16) >= 4602678819172646912)))))) {
            int v3_15 = new StringBuilder().append(p10).append(":").append(p11).append(":").append(p12).append(":").append(p13).toString();
            StringBuilder v2_41 = ((double[]) mod.goggleview.SeiDump.gpsLast.get(v3_15));
            java.util.Date v5_4 = new double[2];
            v5_4[0] = p14;
            v5_4[1] = p16;
            mod.goggleview.SeiDump.gpsLast.put(v3_15, v5_4);
            if ((v2_41 != null) && ((Math.abs((v2_41[0] - p14)) <= 4576918229304087675) && (Math.abs((v2_41[1] - p16)) <= 4576918229304087675))) {
                StringBuilder v2_47;
                StringBuilder v2_46 = ((Integer) mod.goggleview.SeiDump.gpsHits.get(v3_15));
                if (v2_46 != null) {
                    v2_47 = v2_46.intValue();
                } else {
                    v2_47 = 0;
                }
                int v4_16 = (v2_47 + 1);
                mod.goggleview.SeiDump.gpsHits.put(v3_15, Integer.valueOf(v4_16));
                StringBuilder v2_52 = ((Long) mod.goggleview.SeiDump.gpsLogT.get(v3_15));
                if ((v4_16 >= 5) && ((v2_52 == null) || ((p18 - v2_52.longValue()) > 2000))) {
                    StringBuilder v2_9;
                    mod.goggleview.SeiDump.gpsLogT.put(v3_15, Long.valueOf(p18));
                    StringBuilder vtmp33 = mod.goggleview.SeiDump.buf.append(p18).append(44).append(mod.goggleview.SeiDump.tf.format(new java.util.Date(p18))).append(44);
                    if (p10 != 2) {
                        v2_9 = "HEVC";
                    } else {
                        v2_9 = "AVC";
                    }
                    vtmp33.append(v2_9).append(",GPSCAND,").append(p11).append(" off=").append(p12).append(" fmt=").append(p13).append(" lat=").append(p14).append(" lon=").append(p16).append(" stable=").append(v4_16).append(10);
                }
            } else {
                mod.goggleview.SeiDump.gpsHits.put(v3_15, Integer.valueOf(0));
            }
        }
        return;
    }

    public static void colorRes(android.widget.TextView p6, String p7)
    {
        if ((p6 != null) && ((p7 != null) && ((p7.equals("Resolution: 4K")) || (p7.equals("Resolution: 2.7K / 1080p (Undecided)"))))) {
            android.text.SpannableString v0_0 = p6.getText();
            if ((v0_0 instanceof android.text.Spanned)) {
                android.text.SpannableString v0_1 = ((android.text.Spanned) v0_0);
                if (v0_1.getSpans(0, v0_1.length(), Object).length > 0) {
                    return;
                }
            }
            android.text.SpannableString v0_6 = new android.text.SpannableString(p7);
            if (!p7.equals("Resolution: 4K")) {
                mod.goggleview.SeiDump.sp(v0_6, 12, 16, -65536);
                mod.goggleview.SeiDump.sp(v0_6, 17, 24, -43230);
                mod.goggleview.SeiDump.sp(v0_6, 25, 36, -65536);
                v0_6.setSpan(new android.text.style.RelativeSizeSpan(1056964608), 25, 36, 33);
            } else {
                mod.goggleview.SeiDump.sp(v0_6, 12, 14, -26624);
            }
            p6.setText(v0_6);
        }
        return;
    }

    private static android.content.Context ctx()
    {
        try {
            Object[] v3_3 = new Class[0];
            Object[] v3_1 = new Object[0];
            int v0_2 = ((android.app.Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", v3_3).invoke(0, v3_1));
        } catch (int v0) {
            v0_2 = 0;
        }
        return v0_2;
    }

    private static void decode(int p9, int p10, byte[] p11, int p12, int p13, long p14)
    {
        if ((p10 != 256) || (p13 < 22)) {
            if ((p10 == 240) && (p13 >= 3)) {
                mod.goggleview.SeiDump.isoRing[(mod.goggleview.SeiDump.isoN % mod.goggleview.SeiDump.isoRing.length)] = (p11[(p12 + 2)] & 255);
                mod.goggleview.SeiDump.isoN = (mod.goggleview.SeiDump.isoN + 1);
                if ((mod.goggleview.SeiDump.curMs >= 0) && (mod.goggleview.SeiDump.isoN >= 5)) {
                    String v1_22 = Math.min(mod.goggleview.SeiDump.isoN, mod.goggleview.SeiDump.isoRing.length);
                    int v2_13 = 0;
                    Throwable v0_21 = 0;
                    while (v0_21 < v1_22) {
                        v2_13 += ((double) mod.goggleview.SeiDump.isoRing[v0_21]);
                        v0_21++;
                    }
                    Throwable v0_41;
                    int v2_25 = (v2_13 / ((double) v1_22));
                    if ((mod.goggleview.SeiDump.curMs == mod.goggleview.SeiDump.lastMs) && (Math.abs((v2_25 - mod.goggleview.SeiDump.lastIso)) < 4605380978949069210)) {
                        v0_41 = 0;
                    } else {
                        v0_41 = 1;
                    }
                    if (((v0_41 != null) && ((p14 - mod.goggleview.SeiDump.lastDecT) >= 700)) || ((p14 - mod.goggleview.SeiDump.lastDecT) >= 5000)) {
                        Throwable v0_5;
                        mod.goggleview.SeiDump.lastMs = mod.goggleview.SeiDump.curMs;
                        mod.goggleview.SeiDump.lastIso = v2_25;
                        mod.goggleview.SeiDump.lastDecT = p14;
                        if (mod.goggleview.SeiDump.curMs > 0) {
                            v0_5 = new StringBuilder().append("~1/").append(Math.round((4652007308841189376 / ((double) mod.goggleview.SeiDump.curMs)))).toString();
                        } else {
                            v0_5 = "faster than 1/1000";
                        }
                        Throwable v0_14;
                        Throwable v0_7 = new StringBuilder().append("shutter_ms=").append(mod.goggleview.SeiDump.curMs).append(" (").append(v0_5).append(") iso_raw=");
                        Object[] v5_1 = new Object[1];
                        v5_1[0] = Double.valueOf(v2_25);
                        String v1_11 = v0_7.append(String.format(java.util.Locale.US, "%.1f", v5_1)).toString();
                        StringBuilder vtmp20 = mod.goggleview.SeiDump.buf.append(p14).append(44).append(mod.goggleview.SeiDump.tf.format(new java.util.Date(p14))).append(44);
                        if (p9 != 2) {
                            v0_14 = "HEVC";
                        } else {
                            v0_14 = "AVC";
                        }
                        vtmp20.append(v0_14).append(",DECODE,").append(v1_11).append(10);
                        try {
                            android.util.Log.i("GVsei", v1_11);
                        } catch (Throwable v0) {
                        }
                    }
                }
            }
        } else {
            Throwable v0_23 = -1;
            if (((p11[(p12 + 17)] & 255) != 45) || ((p11[(p12 + 19)] & 255) != 128)) {
                String v1_18 = 14;
                while ((v1_18 <= 24) && ((v1_18 + 2) < p13)) {
                    if (((p11[(p12 + v1_18)] & 255) != 45) || ((p11[((p12 + v1_18) + 2)] & 255) != 128)) {
                        v1_18++;
                    } else {
                        v0_23 = (p11[((p12 + v1_18) + 1)] & 255);
                        break;
                    }
                }
            } else {
                v0_23 = (p11[(p12 + 18)] & 255);
            }
            if (v0_23 < null) {
            } else {
                mod.goggleview.SeiDump.curMs = v0_23;
            }
        }
        return;
    }

    public static declared_synchronized void dump(int p9, int p10, byte[] p11, int p12, int p13)
    {
        if ((p10 != 508) && (p13 > 0)) {
            mod.goggleview.SeiDump.live(p9, p10, p11, p12, p13);
            try {
                if (!mod.goggleview.SeiDump.failed) {
                    mod.goggleview.SeiDump.open();
                    if (mod.goggleview.SeiDump.os != null) {
                        long v6 = System.currentTimeMillis();
                        try {
                            mod.goggleview.SeiDump.decode(p9, p10, p11, p12, p13, v6);
                        } catch (long v0) {
                        }
                        long v2_1 = mod.goggleview.SeiDump.hex(p11, p12, p13);
                        java.util.Date v3_1 = ((p9 << 16) | p10);
                        long v0_5 = ((String) mod.goggleview.SeiDump.last.get(Integer.valueOf(v3_1)));
                        int v1_4 = ((Long) mod.goggleview.SeiDump.lastT.get(Integer.valueOf(v3_1)));
                        if (v0_5 != 0) {
                            if (v0_5.equals(v2_1)) {
                                if (v1_4 != 0) {
                                    if ((v6 - v1_4.longValue()) < 1000) {
                                    }
                                }
                            }
                        }
                        mod.goggleview.SeiDump.last.put(Integer.valueOf(v3_1), v2_1);
                        mod.goggleview.SeiDump.lastT.put(Integer.valueOf(v3_1), Long.valueOf(v6));
                        StringBuilder vtmp17 = mod.goggleview.SeiDump.buf.append(v6).append(44).append(mod.goggleview.SeiDump.tf.format(new java.util.Date(v6))).append(44);
                        if (p9 != 2) {
                            long v0_18 = "HEVC";
                        } else {
                            v0_18 = "AVC";
                        }
                        vtmp17.append(v0_18).append(44).append(p10).append(44).append(p13).append(44).append(v2_1).append(10);
                        if ((v6 - mod.goggleview.SeiDump.lastFlush) > 500) {
                            mod.goggleview.SeiDump.flush(v6);
                        }
                    }
                }
            } catch (long v0_1) {
                throw v0_1;
            }
        }
        return;
    }

    private static void flush(long p4)
    {
        if ((mod.goggleview.SeiDump.os != null) && (mod.goggleview.SeiDump.buf.length() != 0)) {
            try {
                mod.goggleview.SeiDump.os.write(mod.goggleview.SeiDump.buf.toString().getBytes("UTF-8"));
                mod.goggleview.SeiDump.os.flush();
            } catch (StringBuilder v0) {
                mod.goggleview.SeiDump.failed = 1;
                mod.goggleview.SeiDump.os = 0;
            }
            mod.goggleview.SeiDump.buf.setLength(0);
            mod.goggleview.SeiDump.lastFlush = p4;
        }
        return;
    }

    private static void gps(int p21, int p22, byte[] p23, int p24, int p25, long p26)
    {
        int v4_0 = 0;
        while ((v4_0 + 8) <= p25) {
            int v14_0 = (p24 + v4_0);
            int v13_1 = 0;
            while (v13_1 < 2) {
                int v3_8;
                if (v13_1 != 0) {
                    v3_8 = 0;
                } else {
                    v3_8 = 1;
                }
                String v12_1;
                if (v3_8 == 0) {
                    v12_1 = "BE";
                } else {
                    v12_1 = "LE";
                }
                long v16 = mod.goggleview.SeiDump.rdI(p23, v14_0, v3_8);
                long v18 = mod.goggleview.SeiDump.rdI(p23, (v14_0 + 4), v3_8);
                if ((Math.abs(v16) >= 1000000) && (Math.abs(v18) >= 1000000)) {
                    mod.goggleview.SeiDump.cand(p21, p22, v4_0, new StringBuilder().append("i32/1e7-").append(v12_1).toString(), (((double) v16) / 4711630319722168320), (((double) v18) / 4711630319722168320), p26);
                }
                if ((Math.abs(v16) >= 1000000) && (Math.abs(v18) >= 1000000)) {
                    mod.goggleview.SeiDump.cand(p21, p22, v4_0, new StringBuilder().append("i32/1e7-lon,lat-").append(v12_1).toString(), (((double) v18) / 4711630319722168320), (((double) v16) / 4711630319722168320), p26);
                }
                v13_1++;
            }
            v4_0++;
        }
        int v4_1 = 0;
        while ((v4_1 + 16) <= p25) {
            int v14_1 = (p24 + v4_1);
            int v13_0 = 0;
            while (v13_0 < 2) {
                int v3_3;
                if (v13_0 != 0) {
                    v3_3 = 0;
                } else {
                    v3_3 = 1;
                }
                String v12_0;
                if (v3_3 == 0) {
                    v12_0 = "BE";
                } else {
                    v12_0 = "LE";
                }
                double v6_6 = mod.goggleview.SeiDump.rdD(p23, v14_1, v3_3);
                double v8_4 = mod.goggleview.SeiDump.rdD(p23, (v14_1 + 8), v3_3);
                mod.goggleview.SeiDump.cand(p21, p22, v4_1, new StringBuilder().append("f64deg-").append(v12_0).toString(), v6_6, v8_4, p26);
                mod.goggleview.SeiDump.cand(p21, p22, v4_1, new StringBuilder().append("f64rad-").append(v12_0).toString(), Math.toDegrees(v6_6), Math.toDegrees(v8_4), p26);
                v13_0++;
            }
            v4_1++;
        }
        return;
    }

    private static String hex(byte[] p6, int p7, int p8)
    {
        char[] v1 = new char[(p8 * 2)];
        String v0_1 = 0;
        while (v0_1 < p8) {
            char v2_4 = (p6[(p7 + v0_1)] & 255);
            v1[(v0_1 * 2)] = mod.goggleview.SeiDump.HEX[(v2_4 >> 4)];
            v1[((v0_1 * 2) + 1)] = mod.goggleview.SeiDump.HEX[(v2_4 & 15)];
            v0_1++;
        }
        return new String(v1);
    }

    public static declared_synchronized String info()
    {
        try {
            String v0_1;
            String v0_0 = mod.goggleview.SeiDump.liveMs;
        } catch (String v0_2) {
            throw v0_2;
        }
        if (v0_0 < null) {
            v0_1 = "Shutter: --   ISO: --";
        } else {
            int v1_5 = mod.goggleview.SeiDump.liveN;
            if ((v1_5 < 5) || ((System.currentTimeMillis() - mod.goggleview.SeiDump.liveT) > 3000)) {
            } else {
                StringBuilder v2_1 = mod.goggleview.SeiDump.liveRing;
                int v1_0 = Math.min(v1_5, v2_1.length);
                String v3_1 = 0;
                int v4_1 = 0;
                while (v4_1 < v1_0) {
                    v3_1 += v2_1[v4_1];
                    v4_1++;
                }
                int v1_10;
                String v3_3 = ((v3_1 * 100) / v1_0);
                if (v3_3 >= 2140) {
                    if (v3_3 >= 2205) {
                        if (v3_3 >= 2235) {
                            if (v3_3 >= 2275) {
                                if (v3_3 >= 2440) {
                                    if (v3_3 >= 2715) {
                                        if (v3_3 >= 3055) {
                                            if (v3_3 >= 3580) {
                                                v1_10 = 25600;
                                            } else {
                                                v1_10 = 12800;
                                            }
                                        } else {
                                            v1_10 = 6400;
                                        }
                                    } else {
                                        v1_10 = 3200;
                                    }
                                } else {
                                    v1_10 = 1600;
                                }
                            } else {
                                v1_10 = 800;
                            }
                        } else {
                            v1_10 = 400;
                        }
                    } else {
                        v1_10 = 200;
                    }
                } else {
                    v1_10 = 100;
                }
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("Shutter: ");
                if (v0_0 > null) {
                    v2_4.append("1/");
                    v2_4.append(Math.round((4652007308841189376 / ((double) v0_0))));
                } else {
                    v2_4.append("<1/1000");
                }
                v2_4.append("   ISO: ~");
                v2_4.append(v1_10);
                v0_1 = v2_4.toString();
            }
        }
        return v0_1;
    }

    private static void live(int p5, int p6, byte[] p7, int p8, int p9)
    {
        mod.goggleview.SeiDump.liveCodec = p5;
        if (p6 != 256) {
            if ((p6 == 240) && (p9 >= 3)) {
                int v0_9 = mod.goggleview.SeiDump.liveRing;
                int v1_8 = mod.goggleview.SeiDump.liveN;
                v0_9[(v1_8 % v0_9.length)] = (p7[(p8 + 2)] & 255);
                int v1_0 = (v1_8 + 1);
                if (v1_0 >= 2147483392) {
                    v1_0 = 30;
                }
                mod.goggleview.SeiDump.liveN = v1_0;
            }
        } else {
            if (p9 >= 22) {
                int v0_2 = -1;
                if (((p7[(p8 + 17)] & 255) != 45) || ((p7[(p8 + 19)] & 255) != 128)) {
                    int v1_7 = 14;
                    while ((v1_7 <= 24) && ((v1_7 + 2) < p9)) {
                        int v2_6 = (p8 + v1_7);
                        if (((p7[v2_6] & 255) != 45) || ((p7[(v2_6 + 2)] & 255) != 128)) {
                            v1_7++;
                        } else {
                            v0_2 = (p7[(v2_6 + 1)] & 255);
                            break;
                        }
                    }
                } else {
                    v0_2 = (p7[(p8 + 18)] & 255);
                }
                if (v0_2 >= 0) {
                    mod.goggleview.SeiDump.liveMs = v0_2;
                    mod.goggleview.SeiDump.liveT = System.currentTimeMillis();
                }
            }
        }
        return;
    }

    public static declared_synchronized void mark(android.content.Context p7, String p8)
    {
        return;
    }

    private static void open()
    {
        return;
    }

    public static String pick(String p6, boolean p7)
    {
        String v0_0 = mod.goggleview.SeiDump.info();
        if (!v0_0.startsWith("Shutter: --")) {
            int v1_4 = v0_0.indexOf("   ISO: ");
            if (v1_4 >= 0) {
                String v2_1;
                String v0_1;
                if (!p7) {
                    v0_1 = v0_0.substring(0, v1_4);
                    v2_1 = "Shutter: ";
                } else {
                    v0_1 = v0_0.substring((v1_4 + 3));
                    v2_1 = "ISO: ";
                }
                if (p6 != null) {
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append(v2_1);
                    v3_1.append("Auto");
                    if (p6.startsWith(v3_1.toString())) {
                        String v0_3 = v0_1.substring(v2_1.length()).replace("~", "");
                        StringBuilder v3_4 = new StringBuilder();
                        v3_4.append(v2_1);
                        v3_4.append("Auto (");
                        v3_4.append(v0_3);
                        v3_4.append(")");
                        v0_1 = v3_4.toString();
                    } else {
                        StringBuilder v3_6 = new StringBuilder();
                        v3_6.append(v2_1);
                        v3_6.append("--");
                        if (p6.startsWith(v3_6.toString())) {
                            String v0_4 = v0_1.substring(v2_1.length());
                            StringBuilder v3_9 = new StringBuilder();
                            v3_9.append(v2_1);
                            v3_9.append(v0_4);
                            return v3_9.toString();
                        }
                    }
                    return v0_1;
                }
                v0_4 = v0_1.substring(v2_1.length());
                v3_9 = new StringBuilder();
                v3_9.append(v2_1);
                v3_9.append(v0_4);
                return v3_9.toString();
            }
        }
        return p6;
    }

    private static double rdD(byte[] p9, int p10, boolean p11)
    {
        long v2_0 = 0;
        int v1 = 0;
        while (v1 < 8) {
            int v0_1;
            if (!p11) {
                v0_1 = (p10 + v1);
            } else {
                v0_1 = ((p10 + 7) - v1);
            }
            v2_0 = ((v2_0 << 8) | (((long) p9[v0_1]) & 255));
            v1++;
        }
        return Double.longBitsToDouble(v2_0);
    }

    private static long rdI(byte[] p9, int p10, boolean p11)
    {
        long v0_2;
        long v4 = 255;
        if (!p11) {
            v0_2 = ((((((long) p9[(p10 + 3)]) & 255) | ((((long) p9[(p10 + 2)]) & 255) << 8)) | ((((long) p9[(p10 + 1)]) & v4) << 16)) | ((((long) p9[p10]) & v4) << 24));
        } else {
            v0_2 = ((((((long) p9[p10]) & 255) | ((((long) p9[(p10 + 1)]) & 255) << 8)) | ((((long) p9[(p10 + 2)]) & 255) << 16)) | ((((long) p9[(p10 + 3)]) & 255) << 24));
        }
        return ((long) ((int) v0_2));
    }

    public static String resPick(String p2, String p3)
    {
        if ((p2 == null) || (p2.equals("Resolution: --"))) {
            if ((p3 == null) || (p3.equals("Resolution: --"))) {
                return p3;
            } else {
                String v0_1 = mod.goggleview.SeiDump.liveCodec;
                if (v0_1 != null) {
                    if (v0_1 != 2) {
                        return "Resolution: 2.7K / 1080p (Undecided)";
                    } else {
                        return "Resolution: 4K";
                    }
                } else {
                    return p3;
                }
            }
        } else {
            return p2;
        }
    }

    private static void sp(android.text.SpannableString p2, int p3, int p4, int p5)
    {
        p2.setSpan(new android.text.style.ForegroundColorSpan(p5), p3, p4, 33);
        return;
    }
}
