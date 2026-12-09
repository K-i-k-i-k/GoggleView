package mod.goggleview;
public final class RepPop {
    private static final int MATCH = 255;
    private static final int ORANGE = 42240;
    private static final int WRAP = 254;
    private static volatile android.app.Dialog cur;
    private static int lastH;
    private static int lastW;
    private static int lastX;
    private static int lastY;

    static RepPop()
    {
        mod.goggleview.RepPop.lastX = -2147483648;
        mod.goggleview.RepPop.lastY = -2147483648;
        mod.goggleview.RepPop.lastW = -1;
        mod.goggleview.RepPop.lastH = -1;
        return;
    }

    private RepPop()
    {
        return;
    }

    static synthetic android.app.Dialog access$000()
    {
        return mod.goggleview.RepPop.cur;
    }

    static synthetic android.app.Dialog access$002(android.app.Dialog p0)
    {
        mod.goggleview.RepPop.cur = p0;
        return p0;
    }

    static synthetic void access$100(java.io.File p0, boolean p1)
    {
        mod.goggleview.RepPop.delDeep(p0, p1);
        return;
    }

    static synthetic int access$1002(int p0)
    {
        mod.goggleview.RepPop.lastW = p0;
        return p0;
    }

    static synthetic int access$1102(int p0)
    {
        mod.goggleview.RepPop.lastH = p0;
        return p0;
    }

    static synthetic void access$200(java.io.File p0)
    {
        mod.goggleview.RepPop.trunc(p0);
        return;
    }

    static synthetic String access$300(int p1)
    {
        return mod.goggleview.RepPop.fmt(p1);
    }

    static synthetic int access$400(android.app.Activity p1, int p2)
    {
        return mod.goggleview.RepPop.dp(p1, p2);
    }

    static synthetic int access$500(android.app.Activity p1)
    {
        return mod.goggleview.RepPop.scrW(p1);
    }

    static synthetic int access$600(int p1, int p2, int p3)
    {
        return mod.goggleview.RepPop.clamp(p1, p2, p3);
    }

    static synthetic int access$700(android.app.Activity p1)
    {
        return mod.goggleview.RepPop.scrH(p1);
    }

    static synthetic int access$802(int p0)
    {
        mod.goggleview.RepPop.lastX = p0;
        return p0;
    }

    static synthetic int access$902(int p0)
    {
        mod.goggleview.RepPop.lastY = p0;
        return p0;
    }

    private static int clamp(int p1, int p2, int p3)
    {
        int v0;
        if (p3 >= p2) {
            v0 = p3;
        } else {
            v0 = p2;
        }
        if (p1 >= p2) {
            if (p1 <= v0) {
                p2 = p1;
            } else {
                p2 = v0;
            }
        }
        return p2;
    }

    public static void cleanup(android.content.Context p7)
    {
        android.webkit.WebView v1_0 = 0;
        try {
            Object v2_10 = new java.io.File(p7.getFilesDir(), "gvrec").listFiles();
        } catch (android.webkit.WebView v1) {
            try {
                mod.goggleview.RepPop.delDeep(p7.getCacheDir(), 0);
                try {
                    android.webkit.WebView v1_2 = p7.getExternalCacheDir();
                } catch (android.webkit.WebView v1) {
                    mod.goggleview.RepPop.trunc(new java.io.File(p7.getFilesDir(), "gv_probe.log"));
                    mod.goggleview.RepPop.trunc(new java.io.File(p7.getFilesDir(), "gv_session.log"));
                    try {
                        android.webkit.WebView v1_9 = Class.forName("mod.goggleview.GvMap").getDeclaredField("v");
                        v1_9.setAccessible(1);
                        Object v2_9 = v1_9.get(0);
                    } catch (android.webkit.WebView v1) {
                        mod.goggleview.RepPop.closeAll();
                        return;
                    }
                    if (!(v2_9 instanceof android.webkit.WebView)) {
                        mod.goggleview.RepPop.closeAll();
                        return;
                    } else {
                        ((android.webkit.WebView) v2_9).post(new mod.goggleview.RepPop$3(v2_9));
                        mod.goggleview.RepPop.closeAll();
                        return;
                    }
                }
                if (v1_2 == null) {
                } else {
                    mod.goggleview.RepPop.delDeep(v1_2, 0);
                }
            } catch (android.webkit.WebView v1) {
            }
        }
        if (v2_10 == null) {
        } else {
            mod.goggleview.RepPop$3 v3_5 = v2_10.length;
            while (v1_0 < v3_5) {
                int v4_0 = v2_10[v1_0];
                if (!v4_0.getName().startsWith("seg")) {
                    mod.goggleview.RepPop.delDeep(v4_0, 1);
                }
                v1_0++;
            }
        }
    }

    public static void closeAll()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new mod.goggleview.RepPop$1());
        return;
    }

    private static void delDeep(java.io.File p5, boolean p6)
    {
        try {
            java.io.File[] v1 = p5.listFiles();
        } catch (int v0) {
            return;
        }
        if (v1 != null) {
            int v2 = v1.length;
            v0 = 0;
            while (v0 < v2) {
                mod.goggleview.RepPop.delDeep(v1[v0], 1);
                v0++;
            }
        }
        if (!p6) {
            return;
        } else {
            p5.delete();
            return;
        }
    }

    private static int dp(android.app.Activity p2, int p3)
    {
        return ((int) ((((float) p3) * p2.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public static void exitClean(android.content.Context p2)
    {
        if (p2.getApplicationContext() != null) {
            p2 = p2.getApplicationContext();
        }
        mod.goggleview.GvRec.purgeOnExit(p2);
        mod.goggleview.WaitFeed.pruneOnExit(p2);
        new Thread(new mod.goggleview.RepPop$4(p2)).start();
        return;
    }

    public static void exitCleanNow(android.content.Context p2)
    {
        try {
            android.content.Context v0 = p2.getApplicationContext();
        } catch (Throwable) {
            return;
        }
        if (v0 == null) {
            v0 = p2;
        }
        mod.goggleview.GvRec.purgeOnExit(v0);
        mod.goggleview.WaitFeed.pruneOnExit(v0);
        new mod.goggleview.RepPop$4(v0).run();
        return;
    }

    public static void export(android.content.Context p8, java.io.File p9, long p10)
    {
        try {
            if ((p9 != null) && ((p9.exists()) && ((p9.length() > 0) && (p9.lastModified() >= (p10 - 2000))))) {
                java.io.OutputStream v2_1;
                Throwable v3_6 = new StringBuilder().append("GoggleView_replay_").append(new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.US).format(new java.util.Date())).append(".mp4").toString();
                if (android.os.Build$VERSION.SDK_INT < 29) {
                    Throwable v0_12 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS);
                    v0_12.mkdirs();
                    v2_1 = new java.io.FileOutputStream(new java.io.File(v0_12, v3_6));
                } else {
                    Throwable v0_14 = new android.content.ContentValues();
                    v0_14.put("_display_name", v3_6);
                    v0_14.put("mime_type", "video/mp4");
                    v0_14.put("relative_path", android.os.Environment.DIRECTORY_DOWNLOADS);
                    Throwable v0_15 = p8.getContentResolver().insert(android.net.Uri.parse("content://media/external/downloads"), v0_14);
                    if (v0_15 != null) {
                        v2_1 = p8.getContentResolver().openOutputStream(v0_15);
                    } else {
                        throw new java.io.IOException("insert failed");
                    }
                }
                try {
                    Throwable v0_4 = new java.io.FileInputStream(p9);
                    try {
                        String v1_4 = new byte[1048576];
                    } catch (String v1) {
                        mod.goggleview.RepPop.toast(p8, "Could not save replay to Downloads");
                        if (v0_4 != null) {
                            try {
                                v0_4.close();
                            } catch (Throwable v0) {
                            }
                        }
                        if (v2_1 != null) {
                            try {
                                v2_1.close();
                            } catch (Throwable v0) {
                            }
                        }
                    }
                    while(true) {
                        String v4_10 = v0_4.read(v1_4);
                        if (v4_10 <= null) {
                            break;
                        }
                        v2_1.write(v1_4, 0, v4_10);
                    }
                    v2_1.flush();
                    mod.goggleview.RepPop.toast(p8, new StringBuilder().append("Replay saved to Downloads: ").append(v3_6).toString());
                    mod.goggleview.RblDl.saved(p8);
                    if (v0_4 != null) {
                        try {
                            v0_4.close();
                        } catch (Throwable v0) {
                        }
                    }
                    if (v2_1 != null) {
                        try {
                            v2_1.close();
                        } catch (Throwable v0) {
                        }
                    }
                } catch (Throwable v0) {
                    v0_4 = 1048576;
                } catch (Throwable v0_17) {
                    Throwable v3_1 = v0_17;
                    String v4_0 = 1048576;
                    if (v4_0 != null) {
                        try {
                            v4_0.close();
                        } catch (Throwable v0) {
                        }
                    }
                    if (v2_1 != null) {
                        try {
                            v2_1.close();
                        } catch (Throwable v0) {
                        }
                    }
                    throw v3_1;
                }
            } else {
                if (0 != 0) {
                    try {
                        0.close();
                    } catch (java.io.OutputStream v2) {
                    }
                }
                if (0 != 0) {
                    try {
                        0.close();
                    } catch (Throwable v0) {
                    }
                }
            }
        } catch (Throwable v0) {
            v0_4 = 0;
            v2_1 = 0;
        } catch (Throwable v0_3) {
            v3_1 = v0_3;
            v4_0 = 0;
            v2_1 = 0;
        } catch (String v1_2) {
            v3_1 = v1_2;
            v4_0 = v0_4;
        }
        return;
    }

    private static String fmt(int p4)
    {
        if (p4 < 0) {
            p4 = 0;
        }
        String v0_1;
        int v1_1 = (p4 / 1000);
        StringBuilder vtmp2 = new StringBuilder().append((v1_1 / 60)).append(":");
        if ((v1_1 % 60) >= 10) {
            v0_1 = "";
        } else {
            v0_1 = "0";
        }
        return vtmp2.append(v0_1).append((v1_1 % 60)).toString();
    }

    public static android.app.Dialog make(android.app.Activity p22, java.io.File p23)
    {
        android.app.Dialog v14_1 = new android.app.Dialog(p22);
        v14_1.requestWindowFeature(1);
        Runnable v3_2 = new mod.goggleview.RepPop$St();
        int v15 = android.view.ViewConfiguration.get(p22).getScaledTouchSlop();
        android.widget.FrameLayout v16 = new android.widget.FrameLayout;
        v16(p22);
        int v2_1 = new android.graphics.drawable.GradientDrawable();
        v2_1.setColor(-16777216);
        v2_1.setStroke(mod.goggleview.RepPop.dp(p22, 2), -23296);
        v2_1.setCornerRadius(((float) mod.goggleview.RepPop.dp(p22, 4)));
        v16.setBackgroundDrawable(v2_1);
        v16.setPadding(mod.goggleview.RepPop.dp(p22, 2), mod.goggleview.RepPop.dp(p22, 2), mod.goggleview.RepPop.dp(p22, 2), mod.goggleview.RepPop.dp(p22, 2));
        int v2_47 = new android.widget.LinearLayout(p22);
        v2_47.setOrientation(1);
        v16.addView(v2_47, new android.widget.FrameLayout$LayoutParams(-1, -1));
        android.widget.LinearLayout v17 = new android.widget.LinearLayout;
        v17(p22);
        v17.setOrientation(0);
        v17.setGravity(16);
        v17.setBackgroundColor(-14803426);
        int v4_41 = new android.widget.TextView(p22);
        v4_41.setText("REPLAY BEFORE LOSS");
        v4_41.setTextColor(-23296);
        v4_41.setTextSize(1096810496);
        v4_41.setTypeface(v4_41.getTypeface(), 1);
        v4_41.setSingleLine(1);
        v4_41.setPadding(mod.goggleview.RepPop.dp(p22, 8), 0, 0, 0);
        v4_41.setGravity(16);
        v17.addView(v4_41, new android.widget.LinearLayout$LayoutParams(0, -1, 1065353216));
        android.widget.TextView v18 = new android.widget.TextView;
        v18(p22);
        v18.setText("\u2715");
        v18.setTextColor(-1);
        v18.setTextSize(1099956224);
        v18.setGravity(17);
        v17.addView(v18, new android.widget.LinearLayout$LayoutParams(mod.goggleview.RepPop.dp(p22, 44), -1));
        v2_47.addView(v17, new android.widget.LinearLayout$LayoutParams(-1, mod.goggleview.RepPop.dp(p22, 32)));
        android.widget.FrameLayout v19 = new android.widget.FrameLayout;
        v19(p22);
        int v4_9 = new android.widget.VideoView(p22);
        v19.addView(v4_9, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
        android.view.WindowManager$LayoutParams v6_6 = new android.widget.TextView(p22);
        v6_6.setText("Tap to replay");
        v6_6.setTextColor(-1);
        v6_6.setTextSize(1095761920);
        v6_6.setPadding(mod.goggleview.RepPop.dp(p22, 10), mod.goggleview.RepPop.dp(p22, 4), mod.goggleview.RepPop.dp(p22, 10), mod.goggleview.RepPop.dp(p22, 4));
        v6_6.setBackgroundColor(-1728053248);
        v6_6.setVisibility(8);
        v19.addView(v6_6, new android.widget.FrameLayout$LayoutParams(-2, -2, 17));
        v2_47.addView(v19, new android.widget.LinearLayout$LayoutParams(-1, 0, 1065353216));
        int v8_7 = new android.widget.LinearLayout(p22);
        v8_7.setOrientation(0);
        v8_7.setGravity(16);
        v8_7.setBackgroundColor(-14803426);
        v8_7.setPadding(mod.goggleview.RepPop.dp(p22, 2), 0, mod.goggleview.RepPop.dp(p22, 26), 0);
        int v7_8 = new mod.goggleview.RepPop$Ico(p22, 0);
        v8_7.addView(v7_8, new android.widget.LinearLayout$LayoutParams(mod.goggleview.RepPop.dp(p22, 36), mod.goggleview.RepPop.dp(p22, 36)));
        android.view.Window v5_28 = new android.widget.SeekBar(p22);
        v5_28.setMax(1);
        try {
            v5_28.setProgressTintList(android.content.res.ColorStateList.valueOf(-23296));
            v5_28.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(-8947849));
            v5_28.setThumbTintList(android.content.res.ColorStateList.valueOf(-23296));
        } catch (int v9) {
        }
        v8_7.addView(v5_28, new android.widget.LinearLayout$LayoutParams(0, -1, 1065353216));
        int v11_2 = new android.widget.TextView(p22);
        v11_2.setText("0:00 / 0:00");
        v11_2.setTextColor(-1);
        v11_2.setTextSize(1093664768);
        v11_2.setSingleLine(1);
        v11_2.setPadding(mod.goggleview.RepPop.dp(p22, 4), 0, mod.goggleview.RepPop.dp(p22, 2), 0);
        v8_7.addView(v11_2, new android.widget.LinearLayout$LayoutParams(-2, -1));
        v2_47.addView(v8_7, new android.widget.LinearLayout$LayoutParams(-1, mod.goggleview.RepPop.dp(p22, 40)));
        v11_2.setGravity(16);
        mod.goggleview.RepPop$Ico v20 = new mod.goggleview.RepPop$Ico;
        v20(p22, 3);
        v16.addView(v20, new android.widget.FrameLayout$LayoutParams(mod.goggleview.RepPop.dp(p22, 32), mod.goggleview.RepPop.dp(p22, 32), 85));
        mod.goggleview.RepPop$5 v21 = new mod.goggleview.RepPop$5;
        v21(v3_2, v6_6, v4_9, v7_8);
        v7_8.setOnClickListener(new mod.goggleview.RepPop$6(v21));
        v4_9.setOnPreparedListener(new mod.goggleview.RepPop$7(v3_2, v4_9, v5_28, v6_6, v7_8));
        v4_9.setOnCompletionListener(new mod.goggleview.RepPop$8(v3_2, v6_6, v7_8, v5_28));
        v4_9.setOnErrorListener(new mod.goggleview.RepPop$9(v3_2, v6_6, v7_8));
        v5_28.setOnSeekBarChangeListener(new mod.goggleview.RepPop$10(v3_2, v4_9, v11_2, v6_6, v7_8));
        int v8_13 = new mod.goggleview.RepPop$Sk();
        v5_28.setOnTouchListener(v8_13);
        v5_28.addOnLayoutChangeListener(v8_13);
        android.view.WindowManager$LayoutParams v6_8 = new mod.goggleview.RepPop$11(v14_1, v3_2, v15, p22, v19, v21);
        v17.setOnTouchListener(v6_8);
        v19.setOnTouchListener(v6_8);
        v20.setOnTouchListener(new mod.goggleview.RepPop$12(v14_1, v3_2, p22));
        v18.setOnClickListener(new mod.goggleview.RepPop$13(v4_9, v14_1));
        v14_1.setOnDismissListener(new mod.goggleview.RepPop$14(v4_9, v3_2));
        v3_2.tick = new mod.goggleview.RepPop$15(v14_1, v3_2, v4_9, v5_28);
        v14_1.setContentView(v16);
        v14_1.setCanceledOnTouchOutside(0);
        android.view.Window v5_29 = v14_1.getWindow();
        if (v5_29 != null) {
            v5_29.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            v5_29.clearFlags(2);
            v5_29.setFlags(40, 40);
        }
        v4_9.setVideoPath(p23.getAbsolutePath());
        v14_1.show();
        if (v5_29 != null) {
            int v2_36;
            android.view.WindowManager$LayoutParams v6_11 = mod.goggleview.RepPop.scrW(p22);
            int v7_10 = mod.goggleview.RepPop.scrH(p22);
            int v8_15 = mod.goggleview.RepPop.dp(p22, 230);
            int v9_31 = mod.goggleview.RepPop.dp(p22, 150);
            if (mod.goggleview.RepPop.lastW <= 0) {
                v2_36 = Math.min(mod.goggleview.RepPop.dp(p22, 420), (v6_11 - mod.goggleview.RepPop.dp(p22, 24)));
            } else {
                v2_36 = mod.goggleview.RepPop.lastW;
            }
            int v4_24;
            if (mod.goggleview.RepPop.lastH <= 0) {
                v4_24 = Math.min(mod.goggleview.RepPop.dp(p22, 300), (v7_10 - mod.goggleview.RepPop.dp(p22, 24)));
            } else {
                v4_24 = mod.goggleview.RepPop.lastH;
            }
            int v2_40;
            int v8_16 = mod.goggleview.RepPop.clamp(v2_36, v8_15, Math.max(v8_15, v6_11));
            int v9_32 = mod.goggleview.RepPop.clamp(v4_24, v9_31, Math.max(v9_31, v7_10));
            if (mod.goggleview.RepPop.lastX == -2147483648) {
                v2_40 = ((v6_11 - v8_16) / 2);
            } else {
                v2_40 = mod.goggleview.RepPop.lastX;
            }
            int v4_28;
            if (mod.goggleview.RepPop.lastY == -2147483648) {
                v4_28 = ((v7_10 - v9_32) / 2);
            } else {
                v4_28 = mod.goggleview.RepPop.lastY;
            }
            int v10_16 = mod.goggleview.RepPop.dp(p22, 56);
            int v2_41 = mod.goggleview.RepPop.clamp(v2_40, (v10_16 - v8_16), (v6_11 - v10_16));
            int v4_29 = mod.goggleview.RepPop.clamp(v4_28, 0, (v7_10 - mod.goggleview.RepPop.dp(p22, 32)));
            android.view.WindowManager$LayoutParams v6_15 = v5_29.getAttributes();
            v6_15.gravity = 51;
            v6_15.x = v2_41;
            v6_15.y = v4_29;
            v6_15.width = v8_16;
            v6_15.height = v9_32;
            v6_15.dimAmount = 0;
            v5_29.setAttributes(v6_15);
            try {
                v5_29.getDecorView().setSystemUiVisibility(p22.getWindow().getDecorView().getSystemUiVisibility());
            } catch (int v2) {
            }
            v5_29.clearFlags(8);
        }
        v3_2.h.postDelayed(v3_2.tick, 200);
        mod.goggleview.RepPop.cur = v14_1;
        return v14_1;
    }

    private static int scrH(android.app.Activity p2)
    {
        try {
            int v0_2 = p2.getWindow().getDecorView().getHeight();
        } catch (Throwable v1) {
        }
        if (v0_2 <= 0) {
            v0_2 = p2.getResources().getDisplayMetrics().heightPixels;
        }
        return v0_2;
    }

    private static int scrW(android.app.Activity p2)
    {
        try {
            int v0_2 = p2.getWindow().getDecorView().getWidth();
        } catch (Throwable v1) {
        }
        if (v0_2 <= 0) {
            v0_2 = p2.getResources().getDisplayMetrics().widthPixels;
        }
        return v0_2;
    }

    private static void toast(android.content.Context p2, String p3)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new mod.goggleview.RepPop$2(p2, p3));
        return;
    }

    private static void trunc(java.io.File p4)
    {
        try {
            if ((p4.exists()) && (p4.length() > 0)) {
                new java.io.FileOutputStream(p4, 0).close();
            }
        } catch (java.io.FileOutputStream v0) {
        }
        return;
    }

    public static void wipe(android.content.Context p3)
    {
        mod.goggleview.RepPop.delDeep(new java.io.File(p3.getFilesDir(), "gvrec"), 0);
        try {
            mod.goggleview.RepPop.delDeep(p3.getCodeCacheDir(), 0);
        } catch (Throwable) {
        }
        return;
    }
}
