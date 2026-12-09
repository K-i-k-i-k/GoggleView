package mod.goggleview;
public final class RblDl implements android.view.View$OnClickListener {
    private static android.view.View btn;
    private static long gateSince;
    private static boolean lastLive;
    private static boolean lastOn;
    private static boolean lastStandby;
    private static volatile boolean saved;
    private static volatile boolean shown;
    private static volatile android.content.Context shownCtx;
    private static android.os.Handler ui;
    private static volatile long wifiAt;

    public RblDl()
    {
        return;
    }

    static synthetic android.view.View access$000()
    {
        return mod.goggleview.RblDl.btn;
    }

    static synthetic android.view.View access$002(android.view.View p0)
    {
        mod.goggleview.RblDl.btn = p0;
        return p0;
    }

    static synthetic boolean access$102(boolean p0)
    {
        mod.goggleview.RblDl.shown = p0;
        return p0;
    }

    static synthetic android.content.Context access$202(android.content.Context p0)
    {
        mod.goggleview.RblDl.shownCtx = p0;
        return p0;
    }

    static synthetic boolean access$300()
    {
        return mod.goggleview.RblDl.saved;
    }

    static synthetic android.view.View access$400(android.content.Context p1)
    {
        return mod.goggleview.RblDl.build(p1);
    }

    static synthetic int access$500(android.content.Context p1, int p2)
    {
        return mod.goggleview.RblDl.dp(p1, p2);
    }

    public static boolean allow()
    {
        int v0 = 1;
        if (!mod.goggleview.GvScene.recOk) {
            long v2_3 = android.os.SystemClock.elapsedRealtime();
            if (mod.goggleview.RblDl.gateSince != 0) {
                if ((v2_3 - mod.goggleview.RblDl.gateSince) <= 8000) {
                    v0 = 0;
                } else {
                    mod.goggleview.GvScene.recOk = 1;
                    mod.goggleview.RblDl.gateSince = 0;
                }
            } else {
                mod.goggleview.RblDl.gateSince = v2_3;
                v0 = 0;
            }
        } else {
            mod.goggleview.RblDl.gateSince = 0;
        }
        return v0;
    }

    private static void bg(android.widget.LinearLayout p6, android.graphics.drawable.GradientDrawable p7)
    {
        android.content.Context v0 = p6.getContext();
        android.graphics.drawable.GradientDrawable v1_1 = new android.graphics.drawable.GradientDrawable();
        v1_1.setColor(-426733424);
        v1_1.setCornerRadius(((float) mod.goggleview.RblDl.dp(v0, 24)));
        v1_1.setStroke(mod.goggleview.RblDl.dp(v0, 1), 1728053247);
        android.graphics.drawable.StateListDrawable v2_3 = new android.graphics.drawable.StateListDrawable();
        int[] v3_2 = new int[1];
        v3_2[0] = 16842919;
        v2_3.addState(v3_2, v1_1);
        int[] v3_4 = new int[0];
        v2_3.addState(v3_4, p7);
        p6.setBackground(v2_3);
        return;
    }

    private static android.view.View build(android.content.Context p9)
    {
        android.widget.LinearLayout v0_1 = new android.widget.LinearLayout(p9);
        v0_1.setOrientation(0);
        v0_1.setGravity(16);
        v0_1.setPadding(mod.goggleview.RblDl.dp(p9, 14), mod.goggleview.RblDl.dp(p9, 8), mod.goggleview.RblDl.dp(p9, 18), mod.goggleview.RblDl.dp(p9, 8));
        mod.goggleview.RblDl v1_3 = new android.graphics.drawable.GradientDrawable();
        v1_3.setColor(-434102240);
        v1_3.setCornerRadius(((float) mod.goggleview.RblDl.dp(p9, 24)));
        v1_3.setStroke(mod.goggleview.RblDl.dp(p9, 1), 1728053247);
        mod.goggleview.RblDl.bg(v0_1, v1_3);
        v0_1.setElevation(((float) mod.goggleview.RblDl.dp(p9, 8)));
        v0_1.addView(new mod.goggleview.RblDl$Ico(p9), new android.widget.LinearLayout$LayoutParams(mod.goggleview.RblDl.dp(p9, 26), mod.goggleview.RblDl.dp(p9, 26)));
        mod.goggleview.RblDl v1_9 = new android.widget.TextView(p9);
        v1_9.setText("REPLAY BEFORE LOSS");
        v1_9.setTextColor(-1);
        v1_9.setTextSize(2, 1095761920);
        v1_9.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        v1_9.setLetterSpacing(1025758986);
        v1_9.setSingleLine(1);
        android.widget.LinearLayout$LayoutParams v2_14 = new android.widget.LinearLayout$LayoutParams(-2, -2);
        v2_14.leftMargin = mod.goggleview.RblDl.dp(p9, 8);
        v0_1.addView(v1_9, v2_14);
        v0_1.setClickable(1);
        v0_1.setOnClickListener(new mod.goggleview.RblDl());
        return v0_1;
    }

    private static int dp(android.content.Context p2, int p3)
    {
        return ((int) ((((float) p3) * p2.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public static void reset()
    {
        mod.goggleview.RblDl.saved = 0;
        mod.goggleview.RblDl.lastOn = 0;
        mod.goggleview.RblDl.lastStandby = 0;
        try {
            if (mod.goggleview.RblDl.ui != null) {
                mod.goggleview.RblDl.ui.post(new mod.goggleview.RblDl$Sync());
            } else {
                mod.goggleview.RblDl.ui = new android.os.Handler(android.os.Looper.getMainLooper());
            }
        } catch (android.os.Handler v0) {
        }
        return;
    }

    public static void saved(android.content.Context p1)
    {
        if ((!mod.goggleview.GvRec.live()) || (!mod.goggleview.RblDl.wifi())) {
            mod.goggleview.RblDl.saved = 1;
        }
        return;
    }

    public static void showInfo(android.content.Context p5)
    {
        try {
            if ((p5 instanceof android.app.Activity)) {
                android.app.AlertDialog v0_3 = new android.app.AlertDialog$Builder(p5).setTitle("ATTENTION").setMessage("Replay Before Loss only saves the clip when the app no longer gets a live feed from the aircraft").setPositiveButton("OKAY", 0).setCancelable(0).show();
                int v2_2 = v0_3.getContext().getResources().getIdentifier("alertTitle", "id", "android");
                if (v2_2 != 0) {
                    int v2_3 = v0_3.findViewById(v2_2);
                    if ((v2_3 instanceof android.widget.TextView)) {
                        int v2_4 = ((android.widget.TextView) v2_3);
                        v2_4.setTextColor(-47872);
                        v2_4.setTextAlignment(4);
                        v2_4.setGravity(17);
                    }
                }
                android.widget.Button v1_6 = v0_3.getButton(-1);
                if (v1_6 != null) {
                    v1_6.setTextColor(-23552);
                }
                mod.goggleview.Sb.bold(v0_3);
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void tick()
    {
        int v0_0 = 0;
        try {
            mod.goggleview.RblDl$Sync v1_3 = mod.goggleview.GvRec.ctxPub();
        } catch (int v0) {
            return;
        }
        if (v1_3 != null) {
            boolean v2_10 = mod.goggleview.GvRec.rblOn(v1_3);
            if ((v2_10) && ((!mod.goggleview.RblDl.lastOn) && (!mod.goggleview.GvRec.liveFast()))) {
                mod.goggleview.RblDl.saved = 1;
            }
            mod.goggleview.RblDl.lastOn = v2_10;
        }
        mod.goggleview.RblDl$Sync v1_2 = mod.goggleview.GvRec.live();
        if ((v1_2 != null) && (!mod.goggleview.RblDl.lastLive)) {
            mod.goggleview.RblDl.saved = 0;
        }
        mod.goggleview.RblDl.lastLive = v1_2;
        mod.goggleview.RblDl$Sync v1_4 = mod.goggleview.GvScene.standby;
        if ((mod.goggleview.RblDl.lastStandby) && (v1_4 == null)) {
            mod.goggleview.RblDl.saved = 0;
        }
        mod.goggleview.RblDl.lastStandby = v1_4;
        mod.goggleview.RblDl$Sync v1_5 = mod.goggleview.GvRec.ctxPub();
        if ((mod.goggleview.RblDl.saved) && (((v1_5 instanceof android.app.Activity)) && ((mod.goggleview.GvRec.rblOn(v1_5)) && (!mod.goggleview.GvRec.liveFast())))) {
            v0_0 = 1;
            if (mod.goggleview.GvMap.isFsOn()) {
                v0_0 = 0;
            }
        }
        if ((v0_0 == mod.goggleview.RblDl.shown) && ((v0_0 == 0) || (mod.goggleview.RblDl.shownCtx == v1_5))) {
            return;
        } else {
            if (mod.goggleview.RblDl.ui == null) {
                mod.goggleview.RblDl.ui = new android.os.Handler(android.os.Looper.getMainLooper());
            }
            mod.goggleview.RblDl.ui.post(new mod.goggleview.RblDl$Sync());
            return;
        }
    }

    private static boolean wifi()
    {
        int v0_0 = mod.goggleview.RblDl.wifiAt;
        if ((v0_0 == 0) || ((android.os.SystemClock.elapsedRealtime() - v0_0) >= 3000)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void wifiNow()
    {
        mod.goggleview.RblDl.wifiAt = android.os.SystemClock.elapsedRealtime();
        return;
    }

    public void onClick(android.view.View p5)
    {
        try {
            if (!mod.goggleview.GvRec.has()) {
                Throwable v0_2 = p5.getContext();
                try {
                    String v1_4 = new android.content.Intent("android.intent.action.VIEW_DOWNLOADS");
                    v1_4.addFlags(268435456);
                    v0_2.startActivity(v1_4);
                } catch (String v1) {
                    try {
                        String v1_1 = new android.content.Intent("android.intent.action.VIEW");
                        v1_1.setDataAndType(android.net.Uri.parse("content://com.android.externalstorage.documents/document/primary%3ADownload"), "vnd.android.document/directory");
                        v1_1.addFlags(268435456);
                        v0_2.startActivity(v1_1);
                    } catch (String v1) {
                        try {
                            android.widget.Toast.makeText(v0_2, "Cannot open Downloads folder", 0).show();
                        } catch (Throwable v0) {
                        }
                    }
                }
                return;
            } else {
                mod.goggleview.GvRec.replay();
                return;
            }
        } catch (Throwable) {
        }
    }
}
