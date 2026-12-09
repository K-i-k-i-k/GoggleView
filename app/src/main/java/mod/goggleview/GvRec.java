package mod.goggleview;
public final class GvRec {
    private static final int K_KEY = 1;
    private static final int K_NON = 0;
    private static final int K_PPS = 3;
    private static final int K_SPS = 2;
    private static final int MAX_PENDING = 12582912;
    private static final String TAG = "GVrec";
    private static final long WINDOW_US = 28000000;
    private static volatile boolean active;
    private static volatile android.content.Context ctx;
    private static int cur;
    public static volatile long cutUs;
    private static android.app.Dialog dlg;
    public static volatile boolean forceExp;
    private static int gvAu;
    private static int gvMax;
    private static int gvMulti;
    private static int gvPk;
    private static int gvSlices;
    public static volatile boolean hevc;
    private static android.os.HandlerThread ht;
    public static volatile boolean kept;
    private static volatile long lastCheck;
    private static volatile long lastFeed;
    private static volatile long lastIdrUs;
    private static volatile long lastPseudoUs;
    private static java.io.DataOutputStream out;
    private static final java.util.concurrent.atomic.AtomicInteger pending;
    public static volatile boolean pin;
    private static byte[] pps;
    private static volatile boolean pseudoMode;
    private static volatile long rblDone;
    private static boolean rblStarted;
    private static long segStartUs;
    private static final int[] seq;
    private static int seqCounter;
    private static byte[] sps;
    public static volatile int vh;
    private static byte[] vpsNal;
    public static volatile int vw;
    private static volatile android.webkit.WebView web;
    private static android.os.Handler wh;

    static GvRec()
    {
        mod.goggleview.GvRec.pending = new java.util.concurrent.atomic.AtomicInteger();
        mod.goggleview.GvRec.cur = -1;
        int[] v0_4 = new int[2];
        mod.goggleview.GvRec.seq = v0_4;
        return;
    }

    private GvRec()
    {
        return;
    }

    static synthetic void access$000(android.content.Context p0)
    {
        mod.goggleview.GvRec.reset(p0);
        return;
    }

    static synthetic java.util.concurrent.atomic.AtomicInteger access$100()
    {
        return mod.goggleview.GvRec.pending;
    }

    static synthetic void access$200(android.content.Context p0, byte[] p1, long p2)
    {
        mod.goggleview.GvRec.handle(p0, p1, p2);
        return;
    }

    static synthetic java.io.File access$300(android.content.Context p1)
    {
        return mod.goggleview.GvRec.clipFile(p1);
    }

    static synthetic void access$400()
    {
        mod.goggleview.GvRec.notifyJs();
        return;
    }

    static synthetic void access$500(android.content.Context p0)
    {
        mod.goggleview.GvRec.doSave(p0);
        return;
    }

    static synthetic void access$600(android.app.Activity p0)
    {
        mod.goggleview.GvRec.show(p0);
        return;
    }

    static synthetic android.app.Dialog access$700()
    {
        return mod.goggleview.GvRec.dlg;
    }

    static synthetic android.app.Dialog access$702(android.app.Dialog p0)
    {
        mod.goggleview.GvRec.dlg = p0;
        return p0;
    }

    public static void attach(android.content.Context p2, android.webkit.WebView p3)
    {
        mod.goggleview.GvRec.ctx = p2;
        mod.goggleview.GvRec.web = p3;
        mod.goggleview.GvRec.lastCheck = 0;
        if (!mod.goggleview.GvRec.rblStarted) {
            mod.goggleview.GvRec.rblStarted = 1;
            mod.goggleview.GvRec.rbl();
        }
        return;
    }

    public static void clearCut()
    {
        mod.goggleview.GvRec.cutUs = 0;
        return;
    }

    private static java.io.File clipFile(android.content.Context p3)
    {
        return new java.io.File(mod.goggleview.GvRec.dir(p3), "clip.mp4");
    }

    private static byte[] craFirst(byte[] p7)
    {
        try {
            Throwable v0_1 = new mod.goggleview.util.HevcFix();
            byte[] v1_0 = mod.goggleview.GvRec.sps;
            byte[] v2 = mod.goggleview.GvRec.pps;
        } catch (Throwable v0) {
            return p7;
        }
        if ((v1_0 != null) && (v2 != null)) {
            int v3_2 = v1_0.length;
            int v4 = 4;
            while ((v4 + 3) < v3_2) {
                if ((v1_0[v4] != 0) || ((v1_0[(v4 + 1)] != 0) || ((v1_0[(v4 + 2)] != 0) || (v1_0[(v4 + 3)] != 1)))) {
                    v4++;
                } else {
                    v1_0 = java.util.Arrays.copyOfRange(v1_0, v4, v3_2);
                    break;
                }
            }
            v0_1.param(v1_0, v1_0.length);
            v0_1.param(v2, v2.length);
            byte[] v1_1 = mod.goggleview.GvRec.cvAu(v0_1, p7);
            if (v1_1 != null) {
                return v1_1;
            }
        }
        return p7;
    }

    private static byte[] csd0(byte[] p4, byte[] p5)
    {
        if ((!mod.goggleview.GvRec.hevc) || (p5 == null)) {
            return p4;
        } else {
            int v0_1 = p4.length;
            int v1 = p5.length;
            byte[] v2_1 = new byte[(v0_1 + v1)];
            System.arraycopy(p4, 0, v2_1, 0, v0_1);
            System.arraycopy(p5, 0, v2_1, v0_1, v1);
            return v2_1;
        }
    }

    public static android.content.Context ctxPub()
    {
        return mod.goggleview.GvRec.ctx;
    }

    private static byte[] cvAu(mod.goggleview.util.HevcFix p8, byte[] p9)
    {
        int v4 = 0;
        java.io.ByteArrayOutputStream v5_1 = new java.io.ByteArrayOutputStream((p9.length + 64));
        int v0_3 = 0;
        int v2_2 = 0;
        while ((v2_2 + 5) < p9.length) {
            int v3_0 = (v2_2 + 4);
            while (((v3_0 + 3) < p9.length) && ((p9[v3_0] != 0) || ((p9[(v3_0 + 1)] != 0) || ((p9[(v3_0 + 2)] != 0) || (p9[(v3_0 + 3)] != 1))))) {
                v3_0++;
            }
            if ((v3_0 + 3) >= p9.length) {
                v3_0 = p9.length;
            }
            int v6_12 = ((p9[(v2_2 + 4)] >> 1) & 63);
            int v2_0 = java.util.Arrays.copyOfRange(p9, v2_2, v3_0);
            if (v6_12 > 9) {
                v5_1.write(v2_0, 0, v2_0.length);
            } else {
                int v2_1 = p8.toCra(v2_0, v2_0.length);
                if (v2_1 != 0) {
                    v5_1.write(v2_1, 0, v2_1.length);
                    v0_3++;
                } else {
                    return v4;
                }
            }
            v2_2 = v3_0;
        }
        int v0_0;
        if (v0_3 <= 0) {
            v0_0 = 0;
        } else {
            v0_0 = v5_1.toByteArray();
        }
        v4 = v0_0;
        return v4;
    }

    public static void diag()
    {
        try {
            String v2_12;
            Throwable v0_1 = new StringBuilder();
            v0_1.append("rbl build=slice-join-4 hevc=");
            v0_1.append(mod.goggleview.GvRec.hevc);
            v0_1.append(" vis=");
            v0_1.append(mod.goggleview.GvRec.vw);
            v0_1.append("x");
            v0_1.append(mod.goggleview.GvRec.vh);
            v0_1.append(" AUs=");
            v0_1.append(mod.goggleview.GvRec.gvAu);
            v0_1.append(" multiSliceAUs=");
            v0_1.append(mod.goggleview.GvRec.gvMulti);
            v0_1.append(" maxSlicesPerAU=");
            v0_1.append(mod.goggleview.GvRec.gvMax);
            v0_1.append(" seq=");
            String v1_10 = mod.goggleview.GvRec.seq;
            v0_1.append(v1_10[0]);
            v0_1.append(",");
            v0_1.append(v1_10[1]);
            v0_1.append(" len=");
            v0_1.append(mod.goggleview.GvRec.segFile(mod.goggleview.GvRec.ctx, 0).length());
            v0_1.append(",");
            v0_1.append(mod.goggleview.GvRec.segFile(mod.goggleview.GvRec.ctx, 1).length());
            v0_1.append(" cutUs=");
            v0_1.append(mod.goggleview.GvRec.cutUs);
            v0_1.append(" pseudoKeys=");
            v0_1.append(mod.goggleview.GvRec.gvPk);
            v0_1.append(" spsLen=");
            String v1_21 = mod.goggleview.GvRec.sps;
        } catch (Throwable v0) {
            return;
        }
        if (v1_21 != null) {
            v2_12 = v1_21.length;
        } else {
            v2_12 = 0;
        }
        String v2_13;
        v0_1.append(v2_12);
        v0_1.append(" ppsLen=");
        String v1_23 = mod.goggleview.GvRec.pps;
        if (v1_23 != null) {
            v2_13 = v1_23.length;
        } else {
            v2_13 = 0;
        }
        v0_1.append(v2_13);
        android.util.Log.w("GVrec", v0_1.toString());
        return;
    }

    private static int[] dims(byte[] p4)
    {
        if (!mod.goggleview.GvRec.hevc) {
            return mod.goggleview.GvRec.parseSps(p4);
        } else {
            int v0_2 = mod.goggleview.GvRec.vw;
            int v1 = mod.goggleview.GvRec.vh;
            if ((v0_2 <= 0) || (v1 <= 0)) {
                return 0;
            } else {
                int[] v2_1 = new int[2];
                v2_1[0] = v0_2;
                v2_1[1] = v1;
                return v2_1;
            }
        }
    }

    private static java.io.File dir(android.content.Context p3)
    {
        java.io.File v0_1 = new java.io.File(p3.getFilesDir(), "gvrec");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return v0_1;
    }

    public static void discard()
    {
        android.content.Context v0 = mod.goggleview.GvRec.ctx;
        if (v0 != null) {
            mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRec$4(v0));
        }
        return;
    }

    private static void doSave(android.content.Context p26)
    {
        mod.goggleview.GvRec.diag();
        if (mod.goggleview.GvRec.out != null) {
            mod.goggleview.GvRec.out.flush();
        }
        int v5_8 = new java.util.ArrayList();
        int v2_73 = 0;
        while (v2_73 < 2) {
            if ((mod.goggleview.GvRec.seq[v2_73] > 0) && (mod.goggleview.GvRec.segFile(p26, v2_73).length() > 0)) {
                v5_8.add(Integer.valueOf(v2_73));
            }
            v2_73++;
        }
        if ((v5_8.size() == 2) && (mod.goggleview.GvRec.seq[((Integer) v5_8.get(0)).intValue()] > mod.goggleview.GvRec.seq[((Integer) v5_8.get(1)).intValue()])) {
            Throwable v3_32 = ((Integer) v5_8.get(0)).intValue();
            v5_8.set(0, ((Integer) v5_8.get(1)));
            v5_8.set(1, Integer.valueOf(v3_32));
        }
        if (!v5_8.isEmpty()) {
            java.io.RandomAccessFile[] v14 = new java.io.RandomAccessFile[2];
            try {
                java.util.ArrayList v15_1 = new java.util.ArrayList();
                int v4_33 = 0;
            } catch (int v2_70) {
                Throwable v3_41 = 0;
            }
            while (v4_33 < v5_8.size()) {
                long v6_7 = ((Integer) v5_8.get(v4_33)).intValue();
                v14[v6_7] = new java.io.RandomAccessFile(mod.goggleview.GvRec.segFile(p26, v6_7), "r");
                int v8_14 = v14[v6_7].length();
                int v2_67 = 0;
                while(true) {
                    int v10_0 = (13 + v2_67);
                    if (v10_0 > v8_14) {
                        break;
                    }
                    v14[v6_7].seek(v2_67);
                    long v7_9 = v14[v6_7].readUnsignedByte();
                    v10_0 = v14[v6_7].readLong();
                    int v12_2 = v14[v6_7].readInt();
                    if ((v12_2 <= 0) || (((13 + v2_67) + ((long) v12_2)) > v8_14)) {
                        break;
                    }
                    int v13_3 = new long[5];
                    v13_3[0] = ((long) v6_7);
                    v13_3[1] = (13 + v2_67);
                    v13_3[2] = ((long) v12_2);
                    v13_3[3] = v10_0;
                    v13_3[4] = ((long) v7_9);
                    v15_1.add(v13_3);
                    v2_67 += ((long) (v12_2 + 13));
                }
                v4_33++;
            }
            int v4_32 = -1;
            long v6_6 = 0;
            while (v6_6 < v15_1.size()) {
                int v2_58;
                int v2_55 = ((long[]) v15_1.get(v6_6))[4];
                if ((v2_55 != 0) && (v2_55 != 1)) {
                    v2_58 = v4_32;
                } else {
                    v2_58 = ((long[]) v15_1.get(v6_6))[3];
                }
                v6_6++;
                v4_32 = v2_58;
            }
            if (v4_32 >= 0) {
                int v2_80 = mod.goggleview.GvRec.cutUs;
                if ((v2_80 > 0) && (v2_80 < v4_32)) {
                    v4_32 = v2_80;
                }
                int v5_0 = -1;
                Throwable v3_33 = -1;
                int v4_31 = 0;
                while (v4_31 < v15_1.size()) {
                    int v2_50;
                    int v2_48 = ((long[]) v15_1.get(v4_31));
                    v10_0 = 1;
                    if (v2_48[4] == 1) {
                        if (v2_48[3] > (v4_32 - 28000000)) {
                            if (v3_33 >= null) {
                                v2_50 = v3_33;
                            } else {
                                v2_50 = v4_31;
                            }
                        } else {
                            v2_50 = v3_33;
                            v5_0 = v4_31;
                        }
                    } else {
                        v2_50 = v3_33;
                    }
                    v4_31++;
                    v3_33 = v2_50;
                }
                if ((v5_0 >= 0) || (v3_33 >= null)) {
                    if (v5_0 >= 0) {
                        if (v3_33 >= null) {
                            v15_1.get(v5_0);
                            v10_0 = ((long[]) v15_1.get(v3_33))[3];
                            if (1 >= 0) {
                                v5_0 = v3_33;
                            }
                        }
                    } else {
                        v5_0 = v3_33;
                    }
                    int v4_0 = 0;
                    Throwable v3_0 = 0;
                    long v6_0 = v5_0;
                    while ((v6_0 >= 0) && ((v4_0 == 0) || (v3_0 == null))) {
                        int v2_45;
                        int v2_42 = ((long[]) v15_1.get(v6_0));
                        v10_0 = 2;
                        if ((v2_42[4] != 2) || (v4_0 != 0)) {
                            v10_0 = 3;
                            if ((v2_42[4] != 3) || (v3_0 != null)) {
                                v2_45 = v3_0;
                            } else {
                                v2_45 = mod.goggleview.GvRec.readBytes(v14, v2_42);
                            }
                        } else {
                            v4_0 = mod.goggleview.GvRec.readBytes(v14, v2_42);
                            v2_45 = v3_0;
                        }
                        v6_0--;
                        v3_0 = v2_45;
                    }
                    if ((v4_0 != 0) && (v3_0 != null)) {
                        int v13_0;
                        long v6_1 = mod.goggleview.GvRec.dims(v4_0);
                        try {
                            if (v6_1 == 0) {
                                v13_0 = 1280;
                                int v12_0;
                                if (v6_1 == 0) {
                                    v12_0 = 720;
                                } else {
                                    v12_0 = v6_1[1];
                                }
                                int v2_10;
                                java.io.File v16_0 = new java.io.File;
                                v16_0(mod.goggleview.GvRec.dir(p26), "clip_tmp.mp4");
                                v16_0.delete();
                                if (!mod.goggleview.GvRec.hevc) {
                                    v2_10 = "video/avc";
                                } else {
                                    v2_10 = "video/hevc";
                                }
                                int v2_11 = android.media.MediaFormat.createVideoFormat(v2_10, v13_0, v12_0);
                                v2_11.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(mod.goggleview.GvRec.csd0(v4_0, v3_0)));
                                v2_11.setByteBuffer("csd-1", java.nio.ByteBuffer.wrap(v3_0));
                                android.media.MediaMuxer v17 = new android.media.MediaMuxer;
                                v17(v16_0.getAbsolutePath(), 0);
                                Throwable v3_5 = 0;
                                long v9 = 0;
                                try {
                                    int v18_0 = v17.addTrack(v2_11);
                                    v17.start();
                                    v10_0 = 1;
                                } catch (int v2_13) {
                                }
                                long v20 = ((long[]) v15_1.get(v5_0))[3];
                                long v6_4 = -1;
                                Throwable v3_8 = new android.media.MediaCodec$BufferInfo();
                                int v11 = v5_0;
                                while (v11 < v15_1.size()) {
                                    int v2_19 = ((long[]) v15_1.get(v11));
                                    boolean v22_0 = mod.goggleview.GvRec.cutUs;
                                    if ((v22_0 > 0) && (v2_19[3] >= v22_0)) {
                                        break;
                                    }
                                    if ((v2_19[4] == 0) || (v2_19[4] == 1)) {
                                        byte[] v19 = mod.goggleview.GvRec.readBytes(v14, v2_19);
                                        if ((v9 == 0) && (mod.goggleview.GvRec.hevc)) {
                                            v19 = mod.goggleview.GvRec.craFirst(v19);
                                        }
                                        int v4_18 = (v2_19[3] - v20);
                                        if (v4_18 > 27950000) {
                                            break;
                                        }
                                        if (v4_18 > v6_4) {
                                            v6_4 = v4_18;
                                        } else {
                                            v6_4++;
                                        }
                                        int v8_4;
                                        if (v2_19[4] != 1) {
                                            v8_4 = 0;
                                        } else {
                                            v8_4 = 1;
                                        }
                                        if ((v8_4 != 0) && ((mod.goggleview.GvRec.pseudoMode) && (v9 != 0))) {
                                            v8_4 = 0;
                                        }
                                        v3_8.set(0, v19.length, v6_4, v8_4);
                                        v17.writeSampleData(v18_0, java.nio.ByteBuffer.wrap(v19), v3_8);
                                        int v2_37 = (v9 + 1);
                                    } else {
                                        v2_37 = v9;
                                    }
                                    v11++;
                                    v9 = v2_37;
                                }
                                try {
                                    v17.stop();
                                    try {
                                        v17.release();
                                    } catch (int v2) {
                                    }
                                    if ((v9 <= 0) || (v16_0.length() <= 0)) {
                                        mod.goggleview.GvRec.gvtD();
                                        v16_0.delete();
                                    } else {
                                        int v2_28 = mod.goggleview.GvRec.clipFile(p26);
                                        v2_28.delete();
                                        v16_0.renameTo(v2_28);
                                        android.util.Log.w("GVrec", new StringBuilder().append("clip saved frames=").append(v9).append(" ").append(v13_0).append("x").append(v12_0).toString());
                                    }
                                    int v2_31 = 0;
                                    while (v2_31 < 2) {
                                        if (v14[v2_31] != null) {
                                            try {
                                                v14[v2_31].close();
                                            } catch (Throwable v3) {
                                            }
                                        }
                                        v2_31++;
                                    }
                                    return;
                                } catch (int v2_22) {
                                    android.util.Log.w("GVrec", new StringBuilder().append("mux stop: ").append(v2_22).toString());
                                }
                            } else {
                                v13_0 = v6_1[0];
                            }
                        } catch (int v2_13) {
                            v3_5 = v10_0;
                        }
                        if (v3_5 != null) {
                            v17.stop();
                        }
                        try {
                            v17.release();
                        } catch (Throwable v3) {
                        }
                        throw v2_13;
                    } else {
                        mod.goggleview.GvRec.gvtC();
                        int v2_40 = 0;
                        while (v2_40 < 2) {
                            if (v14[v2_40] != null) {
                                try {
                                    v14[v2_40].close();
                                } catch (Throwable v3) {
                                }
                            }
                            v2_40++;
                        }
                    }
                } else {
                    mod.goggleview.GvRec.gvtB();
                    int v2_46 = 0;
                    while (v2_46 < 2) {
                        if (v14[v2_46] != null) {
                            try {
                                v14[v2_46].close();
                            } catch (Throwable v3) {
                            }
                        }
                        v2_46++;
                    }
                }
            } else {
                mod.goggleview.GvRec.gvtA();
                int v2_52 = 0;
                while (v2_52 < 2) {
                    if (v14[v2_52] != null) {
                        try {
                            v14[v2_52].close();
                        } catch (Throwable v3) {
                        }
                    }
                    v2_52++;
                }
            }
        } else {
            mod.goggleview.GvRec.gvtE();
        }
        return;
    }

    private static int dp(android.content.Context p2, int p3)
    {
        return ((int) ((((float) p3) * p2.getResources().getDisplayMetrics().density) + 1056964608));
    }

    private static void entry(int p3, long p4, byte[] p6)
    {
        mod.goggleview.GvRec.out.writeByte(p3);
        mod.goggleview.GvRec.out.writeLong(p4);
        mod.goggleview.GvRec.out.writeInt(p6.length);
        mod.goggleview.GvRec.out.write(p6);
        return;
    }

    public static void exportLast(android.content.Context p8)
    {
        try {
            if (p8 != null) {
                java.io.File v0 = mod.goggleview.GvRec.clipFile(p8);
                if ((v0.exists()) && (v0.length() > 0)) {
                    long v2_0 = v0.lastModified();
                    android.content.SharedPreferences$Editor v1_0 = mod.goggleview.GvRec.rblPrefs(p8);
                    if (v1_0.getLong("rbl_exp", 0) != v2_0) {
                        mod.goggleview.RepPop.export(p8, v0, v2_0);
                        v1_0.edit().putLong("rbl_exp", v2_0).apply();
                    }
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void feed(byte[] p1)
    {
        mod.goggleview.GvRec.hevc = 0;
        mod.goggleview.GvRec.feed0(p1);
        return;
    }

    public static void feed0(byte[] p8)
    {
        if ((p8 != null) && (p8.length >= 5)) {
            android.content.Context v1_1 = mod.goggleview.GvRec.ctx;
            if (v1_1 != null) {
                long v2_9 = android.os.SystemClock.elapsedRealtime();
                mod.goggleview.GvRec.lastFeed = v2_9;
                if ((v2_9 - mod.goggleview.GvRec.lastCheck) > 500) {
                    mod.goggleview.GvRec.lastCheck = v2_9;
                    try {
                        long v2_1 = v1_1.getSharedPreferences("goggleview_prefs", 0);
                    } catch (long v2) {
                        if (1 != mod.goggleview.GvRec.active) {
                            mod.goggleview.GvRec.active = 1;
                            mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRec$1(v1_1));
                        }
                    }
                    if (v2_1.getBoolean("map_on", 0)) {
                    } else {
                        v2_1.getBoolean("rbl_on", 0);
                    }
                }
                if ((mod.goggleview.GvRec.active) && ((!mod.goggleview.GvScene.standby) && ((mod.goggleview.RblDl.allow()) && (mod.goggleview.GvRec.pending.get() <= 12582912)))) {
                    byte[] v0_9 = ((byte[]) p8.clone());
                    long v2_8 = (android.os.SystemClock.elapsedRealtimeNanos() / 1000);
                    mod.goggleview.GvRec.pending.addAndGet(v0_9.length);
                    mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRec$2(v0_9, v1_1, v2_8));
                }
            }
        }
        return;
    }

    private static void flushVcl(android.content.Context p8, java.io.ByteArrayOutputStream p9, boolean p10, long p11)
    {
        if (p9.size() != 0) {
            mod.goggleview.GvRec.gvAu = (mod.goggleview.GvRec.gvAu + 1);
            long v2_7 = mod.goggleview.GvRec.gvSlices;
            if (v2_7 > 1) {
                mod.goggleview.GvRec.gvMulti = (mod.goggleview.GvRec.gvMulti + 1);
                if (v2_7 > mod.goggleview.GvRec.gvMax) {
                    mod.goggleview.GvRec.gvMax = v2_7;
                }
            }
            mod.goggleview.GvRec.gvSlices = 0;
            if (p10 != 0) {
                mod.goggleview.GvRec.lastIdrUs = p11;
                mod.goggleview.GvRec.pseudoMode = 0;
            }
            int v0_10;
            byte[] v1 = p9.toByteArray();
            p9.reset();
            if (p10 == 0) {
                v0_10 = 1;
            } else {
                v0_10 = 5;
            }
            mod.goggleview.GvRec.onNal(p8, v0_10, v1, p11);
            return;
        } else {
            return;
        }
    }

    private static void gvtA()
    {
        android.util.Log.w("GVrec", "save: no frame timestamps in segments");
        return;
    }

    private static void gvtB()
    {
        android.util.Log.w("GVrec", "save: no key frame found in window");
        return;
    }

    private static void gvtC()
    {
        android.util.Log.w("GVrec", "save: no SPS/PPS before key frame");
        return;
    }

    private static void gvtD()
    {
        android.util.Log.w("GVrec", "save: wrote 0 frames, clip discarded");
        return;
    }

    private static void gvtE()
    {
        android.util.Log.w("GVrec", "save: no segment files");
        return;
    }

    private static void handle(android.content.Context p12, byte[] p13, long p14)
    {
        int v3_0 = p13.length;
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        int v0_1 = -1;
        int v1_0 = 0;
        while ((v1_0 + 2) < v3_0) {
            if ((p13[v1_0] != 0) || ((p13[(v1_0 + 1)] != 0) || (p13[(v1_0 + 2)] != 1))) {
                v1_0++;
            } else {
                if (v0_1 >= 0) {
                    int v5_3 = new int[2];
                    v5_3[0] = v0_1;
                    v5_3[1] = v1_0;
                    v4_1.add(v5_3);
                }
                v0_1 = (v1_0 + 3);
                v1_0 += 3;
            }
        }
        if (v0_1 < 0) {
            int v0_0 = new int[2];
            v0_0[0] = 0;
            v0_0[1] = v3_0;
            v4_1.add(v0_0);
        } else {
            int v1_1 = new int[2];
            v1_1[0] = v0_1;
            v1_1[1] = v3_0;
            v4_1.add(v1_1);
        }
        java.io.ByteArrayOutputStream v10_1 = new java.io.ByteArrayOutputStream();
        int v11 = 0;
        int v1_2 = 0;
        while (v1_2 < v4_1.size()) {
            int v3_1 = ((int[]) v4_1.get(v1_2))[0];
            int v0_7 = ((int[]) v4_1.get(v1_2))[1];
            while ((v0_7 > v3_1) && (p13[(v0_7 - 1)] == 0)) {
                v0_7--;
            }
            if ((v0_7 - v3_1) >= 2) {
                int v5_8 = (p13[v3_1] & 31);
                byte[] v6_2 = new byte[((v0_7 - v3_1) + 4)];
                v6_2[3] = 1;
                int v0_8 = (v0_7 - v3_1);
                System.arraycopy(p13, v3_1, v6_2, 4, v0_8);
                if (!mod.goggleview.GvRec.hevc) {
                    if ((v5_8 != 1) && (v5_8 != 5)) {
                        mod.goggleview.GvRec.onNal(p12, v5_8, v6_2, p14);
                        v1_2++;
                    }
                } else {
                    int v5_11 = ((p13[v3_1] >> 1) & 63);
                    if (v5_11 < 16) {
                        if (v5_11 <= 9) {
                            v5_8 = 1;
                            int v7_9;
                            if (!mod.goggleview.GvRec.hevc) {
                                v7_9 = 1;
                            } else {
                                v7_9 = 2;
                            }
                            if ((v7_9 < v0_8) && (((p13[(v7_9 + v3_1)] & 128) != 0) && (v10_1.size() != 0))) {
                                mod.goggleview.GvRec.flushVcl(p12, v10_1, v11, p14);
                                v11 = 0;
                            }
                            mod.goggleview.GvRec.gvSlices = (mod.goggleview.GvRec.gvSlices + 1);
                            if (v5_8 == 5) {
                                v11 = 1;
                            }
                            v10_1.write(v6_2, 0, v6_2.length);
                        }
                    } else {
                        if (v5_11 <= 21) {
                            v5_8 = 5;
                        }
                    }
                    mod.goggleview.GvRec.onHevcNal(p12, v5_11, v6_2, p14);
                }
            }
        }
        mod.goggleview.GvRec.flushVcl(p12, v10_1, v11, p14);
        return;
    }

    private static declared_synchronized android.os.Handler handler()
    {
        try {
            if (mod.goggleview.GvRec.wh == null) {
                mod.goggleview.GvRec.ht = new android.os.HandlerThread("gvrec");
                mod.goggleview.GvRec.ht.start();
                mod.goggleview.GvRec.wh = new android.os.Handler(mod.goggleview.GvRec.ht.getLooper());
            }
        } catch (android.os.Handler v0_2) {
            throw v0_2;
        }
        return mod.goggleview.GvRec.wh;
    }

    public static boolean has()
    {
        int v0 = 0;
        Throwable v1_0 = mod.goggleview.GvRec.ctx;
        try {
            if ((v1_0 != null) && (mod.goggleview.GvRec.clipFile(v1_0).length() > 0)) {
                v0 = 1;
            }
        } catch (Throwable v1) {
        }
        return v0;
    }

    public static void keep()
    {
        mod.goggleview.GvRec.kept = mod.goggleview.GvRec.has();
        return;
    }

    public static String labelRbl(android.content.Context p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("Replay Before Loss");
        if (mod.goggleview.GvRec.rblOn(p3)) {
            v0_1.append(32);
            v0_1.append(9745);
        }
        return v0_1.toString();
    }

    public static boolean live()
    {
        int v0 = 0;
        long v1_0 = mod.goggleview.GvRec.lastFeed;
        if ((v1_0 != 0) && ((!mod.goggleview.GvScene.standby) && ((android.os.SystemClock.elapsedRealtime() - v1_0) < 3000))) {
            v0 = 1;
        }
        return v0;
    }

    public static boolean liveFast()
    {
        int v0 = 0;
        long v1_0 = mod.goggleview.GvRec.lastFeed;
        if ((v1_0 != 0) && ((!mod.goggleview.GvScene.standby) && ((android.os.SystemClock.elapsedRealtime() - v1_0) < 1500))) {
            v0 = 1;
        }
        return v0;
    }

    private static void notifyJs()
    {
        android.webkit.WebView v0 = mod.goggleview.GvRec.web;
        if (v0 != null) {
            v0.post(new mod.goggleview.GvRec$3(v0));
        }
        return;
    }

    private static void onHevcNal(android.content.Context p5, int p6, byte[] p7, long p8)
    {
        if (p6 != 32) {
            if (p6 != 33) {
                if (p6 != 34) {
                    if (p6 < 16) {
                        if (p6 <= 9) {
                            mod.goggleview.GvRec.onNal(p5, 1, p7, p8);
                        }
                    } else {
                        if (p6 <= 21) {
                            mod.goggleview.GvRec.onNal(p5, 5, p7, p8);
                            return;
                        }
                    }
                    return;
                } else {
                    mod.goggleview.GvRec.onNal(p5, 8, p7, p8);
                    return;
                }
            } else {
                int v0_6 = mod.goggleview.GvRec.vpsNal;
                if (v0_6 != 0) {
                    int v1 = v0_6.length;
                    int v2 = p7.length;
                    byte[] v3_1 = new byte[(v1 + v2)];
                    System.arraycopy(v0_6, 0, v3_1, 0, v1);
                    System.arraycopy(p7, 0, v3_1, v1, v2);
                    p7 = v3_1;
                }
                mod.goggleview.GvRec.onNal(p5, 7, p7, p8);
                return;
            }
        } else {
            mod.goggleview.GvRec.vpsNal = p7;
            return;
        }
    }

    public static void onMap(String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            mod.goggleview.GvRec.pin = 0;
            if ((!mod.goggleview.GvRec.kept) || ((!mod.goggleview.GvRec.has()) || (mod.goggleview.GvRec.ctx == null))) {
                mod.goggleview.GvRec.kept = 0;
                mod.goggleview.GvRec.forceExp = 1;
                mod.goggleview.GvRec.save();
            } else {
                mod.goggleview.GvRec.kept = 0;
                mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRecExp(mod.goggleview.GvRec.ctx));
            }
            mod.goggleview.GvRec.pin = 1;
        } else {
            mod.goggleview.GvRec.forceExp = 0;
            mod.goggleview.GvRec.pin = 0;
            mod.goggleview.GvRec.discard();
        }
        return;
    }

    private static void onNal(android.content.Context p9, int p10, byte[] p11, long p12)
    {
        int v1 = 1;
        if (p10 != 7) {
            if (p10 != 8) {
                if ((p10 == 1) || (p10 == 5)) {
                    int v0_0;
                    if (p10 != 5) {
                        v0_0 = 0;
                    } else {
                        v0_0 = 1;
                    }
                    if (mod.goggleview.GvRec.out != null) {
                        if ((v0_0 != 0) && (((p12 - mod.goggleview.GvRec.segStartUs) >= 28000000) && ((mod.goggleview.GvRec.sps != null) && (mod.goggleview.GvRec.pps != null)))) {
                            mod.goggleview.GvRec.startSeg(p9, p12);
                        }
                    } else {
                        if ((v0_0 == 0) || ((mod.goggleview.GvRec.sps == null) || (mod.goggleview.GvRec.pps == null))) {
                            return;
                        } else {
                            mod.goggleview.GvRec.startSeg(p9, p12);
                        }
                    }
                    if (v0_0 == 0) {
                        v1 = 0;
                    }
                    mod.goggleview.GvRec.entry(v1, p12, p11);
                }
            } else {
                mod.goggleview.GvRec.pps = p11;
            }
        } else {
            long v4_2 = mod.goggleview.GvRec.sps;
            if ((v4_2 != 0) && (!java.util.Arrays.equals(v4_2, p11))) {
                mod.goggleview.GvRec.reset(p9);
            }
            mod.goggleview.GvRec.sps = p11;
        }
        return;
    }

    static int[] parseSps(byte[] p13)
    {
        try {
            mod.goggleview.GvRec$Bits v9_2 = new byte[(p13.length - 5)];
            int v7_2 = 5;
            int v8_0 = 0;
            int v2_1 = 0;
        } catch (int[] v0) {
            int[] v0_12 = 0;
            return v0_12;
        }
        while (v7_2 < p13.length) {
            int[] v0_14;
            int[] v0_13 = p13[v7_2];
            if ((v8_0 < 2) || (v0_13 != 3)) {
                int v3_7 = (v2_1 + 1);
                v9_2[v2_1] = v0_13;
                if (v0_13 != null) {
                    v0_14 = 0;
                } else {
                    v0_14 = (v8_0 + 1);
                }
                v2_1 = v3_7;
            } else {
                v0_14 = 0;
            }
            v7_2++;
            v8_0 = v0_14;
        }
        int v8_1;
        int[] v0_9 = new byte[v2_1];
        System.arraycopy(v9_2, 0, v0_9, 0, v2_1);
        mod.goggleview.GvRec$Bits v9_1 = new mod.goggleview.GvRec$Bits(v0_9);
        int[] v0_16 = v9_1.u(8);
        v9_1.u(8);
        v9_1.u(8);
        v9_1.ue();
        if ((v0_16 != 100) && ((v0_16 != 110) && ((v0_16 != 122) && ((v0_16 != 244) && ((v0_16 != 44) && ((v0_16 != 83) && ((v0_16 != 86) && ((v0_16 != 118) && ((v0_16 != 128) && ((v0_16 != 138) && ((v0_16 != 139) && ((v0_16 != 134) && (v0_16 != 135))))))))))))) {
            v8_1 = 1;
        } else {
            int v2_19 = v9_1.ue();
            if (v2_19 == 3) {
                v9_1.u1();
            }
            v9_1.ue();
            v9_1.ue();
            v9_1.u1();
            if (v9_1.u1() == 1) {
                int[] v0_20;
                if (v2_19 == 3) {
                    v0_20 = 12;
                } else {
                    v0_20 = 8;
                }
                int v4_6 = 0;
                while (v4_6 < v0_20) {
                    if (v9_1.u1() == 1) {
                        int v3_5;
                        if (v4_6 >= 6) {
                            v3_5 = 64;
                        } else {
                            v3_5 = 16;
                        }
                        mod.goggleview.GvRec.skipScaling(v9_1, v3_5);
                    }
                    v4_6++;
                }
            }
            v8_1 = v2_19;
        }
        v9_1.ue();
        int[] v0_21 = v9_1.ue();
        if (v0_21 != null) {
            if (v0_21 == 1) {
                v9_1.u1();
                v9_1.se();
                v9_1.se();
                int v2_20 = v9_1.ue();
                int[] v0_23 = 0;
                while (v0_23 < v2_20) {
                    v9_1.se();
                    v0_23++;
                }
            }
        } else {
            v9_1.ue();
        }
        v9_1.ue();
        v9_1.u1();
        int v10_1 = (v9_1.ue() + 1);
        int v11 = (v9_1.ue() + 1);
        int v12 = v9_1.u1();
        if (v12 == 0) {
            v9_1.u1();
        }
        int v7_0;
        int v4_1;
        int v3_0;
        int v2_0;
        v9_1.u1();
        if (v9_1.u1() != 1) {
            v2_0 = 0;
            v3_0 = 0;
            v4_1 = 0;
            v7_0 = 0;
        } else {
            v7_0 = v9_1.ue();
            v4_1 = v9_1.ue();
            v2_0 = v9_1.ue();
            v3_0 = v9_1.ue();
        }
        if ((v8_1 != 1) && (v8_1 != 2)) {
            int v1_1 = 1;
        } else {
            v1_1 = 2;
        }
        int[] v0_3;
        if (v8_1 != 1) {
            v0_3 = 1;
        } else {
            v0_3 = 2;
        }
        int v1_3 = ((v10_1 * 16) - (v1_1 * (v4_1 + v7_0)));
        int v2_3 = ((((2 - v12) * v11) * 16) - ((v0_3 * (2 - v12)) * (v2_0 + v3_0)));
        if ((v1_3 >= 16) && ((v2_3 >= 16) && ((v1_3 <= 8192) && (v2_3 <= 8192)))) {
            v0_12 = new int[2];
            v0_12[0] = v1_3;
            v0_12[1] = v2_3;
            return v0_12;
        } else {
            v0_12 = 0;
            return v0_12;
        }
    }

    public static void purgeOnExit(android.content.Context p8)
    {
        mod.goggleview.GvRec.ctx = 0;
        mod.goggleview.GvRec.web = 0;
        mod.goggleview.GvRec.kept = 0;
        try {
            java.io.File[] v1_9 = mod.goggleview.GvRec.out;
        } catch (java.io.File[] v1) {
            mod.goggleview.GvRec.out = 0;
            try {
                mod.goggleview.GvRec.handler().removeCallbacksAndMessages(0);
                mod.goggleview.GvRec.rblStarted = 0;
            } catch (java.io.File[] v1) {
            }
            int v2 = 0;
            try {
                java.io.File[] v1_4 = p8.getSharedPreferences("goggleview_prefs", 0).getString("saved_map", "");
            } catch (java.io.File[] v1) {
                return;
            }
            if ((v1_4 != null) && (v1_4.length() > 0)) {
                v2 = 1;
            }
            java.io.File[] v1_8 = new java.io.File(p8.getFilesDir(), "gvrec").listFiles();
            if (v1_8 == null) {
                return;
            } else {
                int v3_2 = v1_8.length;
                int v4_2 = 0;
                while (v4_2 < v3_2) {
                    java.io.File v5 = v1_8[v4_2];
                    if ((v2 == 0) || (!v5.getName().equals("clip.mp4"))) {
                        v5.delete();
                    }
                    v4_2++;
                }
                return;
            }
        }
        if (v1_9 == null) {
        } else {
            v1_9.close();
        }
    }

    public static void rbl()
    {
        mod.goggleview.RblDl.tick();
        try {
            long v0_0 = mod.goggleview.GvRec.ctx;
        } catch (long v0) {
            mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
            return;
        }
        if (v0_0 == 0) {
            mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
            return;
        } else {
            mod.goggleview.GvRec.rblOn(v0_0);
            if (1 != 0) {
                mod.goggleview.GvScene.sample();
                if (mod.goggleview.GvScene.standby) {
                    mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
                    return;
                } else {
                    long v2_0 = mod.goggleview.GvRec.lastFeed;
                    if ((v2_0 == 0) || ((v2_0 == mod.goggleview.GvRec.rblDone) || ((android.os.SystemClock.elapsedRealtime() - v2_0) <= 1500))) {
                        mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
                        return;
                    } else {
                        mod.goggleview.GvRec.rblDone = v2_0;
                        mod.goggleview.GvRec.save();
                        mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
                        return;
                    }
                }
            } else {
                mod.goggleview.GvScene.reset();
                mod.goggleview.GvRec.handler().postDelayed(new mod.goggleview.GvRbl(), 500);
                return;
            }
        }
    }

    public static boolean rblOn(android.content.Context p3)
    {
        return mod.goggleview.GvRec.rblPrefs(p3).getBoolean("rbl_on", 0);
    }

    private static android.content.SharedPreferences rblPrefs(android.content.Context p2)
    {
        return p2.getSharedPreferences("goggleview_prefs", 0);
    }

    private static byte[] readBytes(java.io.RandomAccessFile[] p4, long[] p5)
    {
        java.io.RandomAccessFile v0_3 = p4[((int) p5[0])];
        byte[] v1_2 = new byte[((int) p5[2])];
        v0_3.seek(p5[1]);
        v0_3.readFully(v1_2);
        return v1_2;
    }

    public static void replay()
    {
        android.content.Context v0 = mod.goggleview.GvRec.ctx;
        if ((v0 instanceof android.app.Activity)) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new mod.goggleview.GvRec$6(v0));
        }
        return;
    }

    private static void reset(android.content.Context p4)
    {
        try {
            if (mod.goggleview.GvRec.out != null) {
                mod.goggleview.GvRec.out.close();
            }
        } catch (Throwable v0) {
        }
        mod.goggleview.GvRec.out = 0;
        mod.goggleview.GvRec.cur = -1;
        mod.goggleview.GvRec.seq[0] = 0;
        mod.goggleview.GvRec.seq[1] = 0;
        mod.goggleview.GvRec.seqCounter = 0;
        mod.goggleview.GvRec.sps = 0;
        mod.goggleview.GvRec.pps = 0;
        try {
            mod.goggleview.GvRec.segFile(p4, 0).delete();
            mod.goggleview.GvRec.segFile(p4, 1).delete();
        } catch (Throwable v0) {
        }
        return;
    }

    public static void save()
    {
        if (!mod.goggleview.GvRec.pin) {
            android.content.Context v0_1 = mod.goggleview.GvRec.ctx;
            if (v0_1 != null) {
                mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRec$5(v0_1));
            }
            return;
        } else {
            mod.goggleview.GvRec.clearCut();
            return;
        }
    }

    private static java.io.File segFile(android.content.Context p4, int p5)
    {
        return new java.io.File(mod.goggleview.GvRec.dir(p4), new StringBuilder().append("seg").append(p5).append(".bin").toString());
    }

    private static void show(android.app.Activity p14)
    {
        int v12 = 8;
        int v9 = -2;
        java.io.File v0 = mod.goggleview.GvRec.clipFile(p14);
        if ((v0.exists()) && (v0.length() != 0)) {
            if (mod.goggleview.GvRec.dlg != null) {
                try {
                    mod.goggleview.GvRec.dlg.dismiss();
                } catch (int v1) {
                }
                mod.goggleview.GvRec.dlg = 0;
            }
            mod.goggleview.GvRec.dlg = mod.goggleview.RepPop.make(p14, v0);
        }
        return;
    }

    private static void skipScaling(mod.goggleview.GvRec$Bits p4, int p5)
    {
        int v2 = 0;
        int v1_1 = 8;
        int v0 = 8;
        while (v2 < p5) {
            if (v1_1 != 0) {
                v1_1 = (((p4.se() + v0) + 256) % 256);
            }
            if (v1_1 != 0) {
                v0 = v1_1;
            }
            v2++;
        }
        return;
    }

    private static void startSeg(android.content.Context p5, long p6)
    {
        if (mod.goggleview.GvRec.out != null) {
            mod.goggleview.GvRec.out.flush();
            mod.goggleview.GvRec.out.close();
            mod.goggleview.GvRec.out = 0;
        }
        int v0_2;
        if (mod.goggleview.GvRec.cur >= 0) {
            v0_2 = (1 - mod.goggleview.GvRec.cur);
        } else {
            v0_2 = 0;
        }
        mod.goggleview.GvRec.cur = v0_2;
        mod.goggleview.GvRec.out = new java.io.DataOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(mod.goggleview.GvRec.segFile(p5, mod.goggleview.GvRec.cur), 0), 65536));
        int v2_3 = (mod.goggleview.GvRec.seqCounter + 1);
        mod.goggleview.GvRec.seqCounter = v2_3;
        mod.goggleview.GvRec.seq[mod.goggleview.GvRec.cur] = v2_3;
        mod.goggleview.GvRec.segStartUs = p6;
        mod.goggleview.GvRec.entry(2, p6, mod.goggleview.GvRec.sps);
        mod.goggleview.GvRec.entry(3, p6, mod.goggleview.GvRec.pps);
        return;
    }

    public static void toggleRbl(android.content.Context p4)
    {
        boolean v0_0 = mod.goggleview.GvRec.rblPrefs(p4);
        android.os.Handler v1_2 = (mod.goggleview.GvRec.rblOn(p4) ^ 1);
        v0_0.edit().putBoolean("rbl_on", v1_2).apply();
        mod.goggleview.GvRec.rblDone = mod.goggleview.GvRec.lastFeed;
        // Both branches of the condition point to the same code.
        // if (v1_2 == null) {
            if (mod.goggleview.GvRec.rblOn(p4)) {
                mod.goggleview.GvRec.handler().post(new mod.goggleview.GvRecExp(p4));
                mod.goggleview.RblDl.showInfo(p4);
            }
            return;
        // }
    }

    public static void unpin()
    {
        mod.goggleview.GvRec.pin = 0;
        mod.goggleview.GvRec.forceExp = 0;
        return;
    }
}
