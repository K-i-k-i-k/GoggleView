package mod.goggleview;
public final class GvScene {
    private static int banCnt;
    private static android.graphics.Bitmap bmp;
    private static volatile boolean busy;
    private static reflect.Field fld;
    private static int lastErr;
    public static volatile long lastLive;
    private static int liveCnt;
    private static int[] pix;
    public static volatile boolean recOk;
    private static byte[] ref;
    public static volatile boolean sawLive;
    public static volatile boolean standby;
    private static boolean wasLive;

    private GvScene()
    {
        return;
    }

    private static boolean banner(int[] p8)
    {
        int v0_0 = 0;
        String v1_0 = 1900;
        while (v1_0 < 1915) {
            int v3_0 = p8[v1_0];
            int v4_1 = ((v3_0 >> 16) & 255);
            if ((v4_1 > 140) && (((v4_1 - ((v3_0 >> 8) & 255)) > 70) && ((v4_1 - (v3_0 & 255)) > 60))) {
                v0_0++;
            }
            v1_0++;
        }
        if (v0_0 < 11) {
            mod.goggleview.GvScene.banCnt = 0;
        } else {
            if (mod.goggleview.GvScene.wasLive) {
                String v1_2 = (mod.goggleview.GvScene.banCnt + 1);
                mod.goggleview.GvScene.banCnt = v1_2;
                if (v1_2 < 2) {
                    return 0;
                }
            }
            mod.goggleview.GvMap.log("RBL no-signal banner detected");
            return 1;
        }
        return 0;
    }

    private static double corr(int[] p10, int p11)
    {
        long v0_0 = ((double) p10[p11]);
        double v4_3 = ((((double) p10[(p11 + 3)]) * v0_0) - (((double) p10[(p11 + 1)]) * ((double) p10[(p11 + 1)])));
        double v6_5 = ((((double) p10[(p11 + 4)]) * v0_0) - (((double) p10[(p11 + 2)]) * ((double) p10[(p11 + 2)])));
        if ((v4_3 <= 4607182418800017408) || (v6_5 <= 4607182418800017408)) {
            return -4616189618054758400;
        } else {
            return (((((double) p10[(p11 + 5)]) * v0_0) - (((double) p10[(p11 + 1)]) * ((double) p10[(p11 + 2)]))) / Math.sqrt((v4_3 * v6_5)));
        }
    }

    private static void loadRef(android.content.Context p5)
    {
        try {
            Throwable v0_1 = p5.getAssets().open("rbl_ref.bin");
            byte[] v1_2 = new byte[4608];
            int v2 = 0;
        } catch (Throwable v0) {
            return;
        }
        while(true) {
            int v3_2 = (v1_2.length - v2);
            if (v3_2 <= 0) {
                break;
            }
            int v4 = v0_1.read(v1_2, v2, v3_2);
            if (v4 < 0) {
                break;
            }
            v2 += v4;
        }
        v0_1.close();
        if (v2 != 4608) {
            return;
        } else {
            mod.goggleview.GvScene.ref = v1_2;
            return;
        }
    }

    private static boolean match(int[] p16, byte[] p17, int p18)
    {
        int v0_0 = 0;
        int v1 = 0;
        long v2_0 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        while (v0_0 < 2304) {
            int v12_2 = p16[v0_0];
            int[] v13_7 = ((((((v12_2 >> 16) & 255) * 77) + (((v12_2 >> 8) & 255) * 150)) + ((v12_2 & 255) * 29)) >> 8);
            int v12_7 = (p17[(p18 + v0_0)] & 255);
            v1 += v13_7;
            v2_0 += v12_7;
            v3 += (v13_7 * v13_7);
            v4 += (v12_7 * v12_7);
            v5 += (v13_7 * v12_7);
            int v14_23 = ((v0_0 >> 6) - 23);
            if ((v14_23 >= 0) && ((v14_23 - 8) < 0)) {
                int v15_1 = ((v0_0 & 63) - 43);
                if ((v15_1 >= 0) && ((v15_1 - 17) < 0)) {
                    v6++;
                    v7 += v13_7;
                    v8 += v12_7;
                    v9 += (v13_7 * v13_7);
                    v10 += (v12_7 * v12_7);
                    v11 += (v13_7 * v12_7);
                }
            }
            v0_0++;
        }
        int[] v13_1 = new int[12];
        v13_1[0] = 2304;
        v13_1[1] = v1;
        v13_1[2] = v2_0;
        v13_1[3] = v3;
        v13_1[4] = v4;
        v13_1[5] = v5;
        v13_1[6] = v6;
        v13_1[7] = v7;
        v13_1[8] = v8;
        v13_1[9] = v9;
        v13_1[10] = v10;
        v13_1[11] = v11;
        if ((mod.goggleview.GvScene.corr(v13_1, 0) < 4606551914852185539) || (mod.goggleview.GvScene.corr(v13_1, 6) < 4605831338911806259)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void onCopy(int p8)
    {
        mod.goggleview.GvScene.busy = 0;
        if (p8 == 0) {
            try {
                boolean v0_2 = mod.goggleview.GvScene.bmp;
            } catch (boolean v0) {
            }
            if ((v0_2) && (mod.goggleview.GvScene.ref != null)) {
                int[] v1_0 = mod.goggleview.GvScene.pix;
                if (v1_0 == null) {
                    v1_0 = new int[2304];
                    mod.goggleview.GvScene.pix = v1_0;
                }
                v0_2.getPixels(v1_0, 0, 64, 0, 0, 64, 36);
                byte[] v6_1 = mod.goggleview.GvScene.ref;
                boolean v0_1 = mod.goggleview.GvScene.match(v1_0, v6_1, 0);
                if (!v0_1) {
                    v0_1 = mod.goggleview.GvScene.match(v1_0, v6_1, 2304);
                    if (!v0_1) {
                        v0_1 = mod.goggleview.GvScene.banner(v1_0);
                    }
                }
                mod.goggleview.GvScene.update(v0_1);
            }
        } else {
            if (mod.goggleview.GvScene.lastErr != p8) {
                mod.goggleview.GvScene.lastErr = p8;
                boolean v0_5 = new StringBuilder();
                v0_5.append("RBL pixelcopy err=");
                v0_5.append(p8);
                mod.goggleview.GvMap.log(v0_5.toString());
            }
        }
        return;
    }

    public static void reset()
    {
        mod.goggleview.GvScene.liveCnt = 0;
        mod.goggleview.GvScene.wasLive = 0;
        mod.goggleview.GvScene.recOk = 1;
        mod.goggleview.GvScene.standby = 0;
        mod.goggleview.GvScene.sawLive = 0;
        return;
    }

    public static void sample()
    {
        try {
            if (!mod.goggleview.GvScene.busy) {
                android.content.Context v0_1 = mod.goggleview.GvRec.ctxPub();
                if ((v0_1 instanceof android.app.Activity)) {
                    if (mod.goggleview.GvScene.ref == null) {
                        mod.goggleview.GvScene.loadRef(v0_1);
                        if (mod.goggleview.GvScene.ref == null) {
                        }
                    }
                    android.view.SurfaceView v1_0 = mod.goggleview.GvScene.fld;
                    if (v1_0 == null) {
                        v1_0 = v0_1.getClass().getDeclaredField("q");
                        v1_0.setAccessible(1);
                        mod.goggleview.GvScene.fld = v1_0;
                    }
                    android.view.SurfaceView v1_3 = ((android.view.SurfaceView) v1_0.get(v0_1));
                    if ((v1_3 != null) && (v1_3.getHolder().getSurface().isValid())) {
                        android.graphics.Bitmap v2_5 = mod.goggleview.GvScene.bmp;
                        if (v2_5 == null) {
                            v2_5 = android.graphics.Bitmap.createBitmap(64, 36, android.graphics.Bitmap$Config.ARGB_8888);
                            mod.goggleview.GvScene.bmp = v2_5;
                        }
                        mod.goggleview.GvScene.busy = 1;
                        android.view.PixelCopy.request(v1_3, v2_5, new mod.goggleview.GvScene$L(), new android.os.Handler(android.os.Looper.getMainLooper()));
                    }
                }
            }
        } catch (android.content.Context v0) {
            mod.goggleview.GvScene.busy = 0;
        }
        return;
    }

    public static void update(boolean p4)
    {
        if (!p4) {
            long v0_3 = (mod.goggleview.GvScene.liveCnt + 1);
            mod.goggleview.GvScene.liveCnt = v0_3;
            if (v0_3 < 2) {
                if (mod.goggleview.GvScene.wasLive) {
                    mod.goggleview.GvScene.recOk = 1;
                }
            } else {
                mod.goggleview.GvScene.wasLive = 1;
                mod.goggleview.GvScene.recOk = 1;
            }
        } else {
            mod.goggleview.GvScene.liveCnt = 0;
            mod.goggleview.GvScene.recOk = 0;
        }
        if (!p4) {
            mod.goggleview.GvScene.standby = 0;
            mod.goggleview.GvScene.lastLive = (android.os.SystemClock.elapsedRealtimeNanos() / 1000);
            mod.goggleview.GvScene.sawLive = 1;
        } else {
            if (!mod.goggleview.GvScene.standby) {
                mod.goggleview.GvScene.standby = 1;
                mod.goggleview.GvMap.log("RBL standby picture detected");
                if (mod.goggleview.GvScene.sawLive) {
                    mod.goggleview.GvScene.sawLive = 0;
                    mod.goggleview.GvRec.cutUs = (mod.goggleview.GvScene.lastLive - 300000);
                    mod.goggleview.GvRec.save();
                }
            }
        }
        return;
    }
}
