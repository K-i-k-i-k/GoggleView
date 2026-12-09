package mod.goggleview;
public class WebRtcPanel {
    private android.content.Context ctx;
    private android.webkit.WebView wv;

    public WebRtcPanel(android.content.Context p4)
    {
        this.ctx = p4;
        android.content.SharedPreferences v0_1 = p4.getSharedPreferences("gv_webrtc", 0);
        mod.goggleview.WebRtcGlue.mn = v0_1.getInt("mn", mod.goggleview.WebRtcGlue.mn);
        mod.goggleview.WebRtcGlue.mx = v0_1.getInt("mx", mod.goggleview.WebRtcGlue.mx);
        return;
    }

    public static void addHotspotBtn(android.app.AlertDialog p8, android.app.Activity p9)
    {
        try {
            android.content.res.Resources v0 = p9.getResources();
            float v1_1 = v0.getDisplayMetrics().density;
            android.widget.ImageButton v2_1 = new android.widget.ImageButton(p9);
            v2_1.setImageDrawable(new android.graphics.drawable.BitmapDrawable(v0, android.graphics.BitmapFactory.decodeStream(p9.getAssets().open("hotspot.png"))));
            v2_1.setBackground(mod.goggleview.WebRtcPanel.pressBg());
            v2_1.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
            v2_1.setPadding(((int) (1086324736 * v1_1)), ((int) (1086324736 * v1_1)), ((int) (1086324736 * v1_1)), ((int) (1086324736 * v1_1)));
            v2_1.setContentDescription("Hotspot settings");
            v2_1.setOnClickListener(new mod.goggleview.WebRtcHotspotBtn(p9, v2_1));
            android.widget.FrameLayout$LayoutParams v4_3 = new android.widget.FrameLayout$LayoutParams(((int) (1110441984 * v1_1)), ((int) (1110441984 * v1_1)), 8388661);
            v4_3.setMargins(0, ((int) (1073741824 * v1_1)), ((int) (1082130432 * v1_1)), 0);
            v2_1.setElevation(1120403456);
            ((android.view.ViewGroup) p8.getWindow().getDecorView()).addView(v2_1, v4_3);
            new mod.goggleview.WebRtcHotspotBtn(p9, v2_1).run();
        } catch (Throwable) {
        }
        return;
    }

    public static void liftTitle(android.app.AlertDialog p7)
    {
        int v1_3 = p7.getContext().getResources();
        int v2_1 = v1_3.getIdentifier("alertTitle", "id", "android");
        if (v2_1 != 0) {
            android.view.ViewGroup v3_0 = p7.findViewById(v2_1);
            if (v3_0 != null) {
                v3_0.setTranslationY((v1_3.getDisplayMetrics().density * -1056964608));
                int v6 = 0;
                do {
                    android.view.ViewGroup v3_1 = v3_0.getParent();
                    if (!(v3_1 instanceof android.view.ViewGroup)) {
                        break;
                    }
                    v3_0 = ((android.view.ViewGroup) v3_1);
                    v3_0.setClipChildren(0);
                    v3_0.setClipToPadding(0);
                    v6++;
                } while(v6 < 3);
            }
        }
        return;
    }

    public static void pinWidth(android.app.AlertDialog p6, android.app.Activity p7)
    {
        try {
            android.view.Window v0_2 = p7.getResources().getDisplayMetrics();
            float v3 = ((float) v0_2.widthPixels);
            int v4_0 = ((int) (1059481190 * v3));
            int v5_2 = ((int) (1137180672 * v0_2.density));
        } catch (Throwable) {
            return;
        }
        if (v4_0 < v5_2) {
            v4_0 = v5_2;
        }
        int v5_5 = ((int) (1064514355 * v3));
        if (v4_0 > v5_5) {
            v4_0 = v5_5;
        }
        p6.getWindow().setLayout(v4_0, -2);
        return;
    }

    public static android.graphics.drawable.Drawable pressBg()
    {
        android.graphics.drawable.GradientDrawable v0_1 = new android.graphics.drawable.GradientDrawable();
        v0_1.setShape(1);
        v0_1.setColor(956301311);
        android.graphics.drawable.StateListDrawable v2_2 = new android.graphics.drawable.StateListDrawable();
        int[] v3 = new int[1];
        v3[0] = 16842919;
        v2_2.addState(v3, v0_1);
        return v2_2;
    }

    public static void show(android.app.Activity p6)
    {
        android.webkit.WebView v0_1 = new android.webkit.WebView(p6);
        v0_1.getSettings().setJavaScriptEnabled(1);
        android.app.AlertDialog v1_12 = new mod.goggleview.WebRtcPanel(p6);
        v1_12.bind(v0_1);
        v0_1.addJavascriptInterface(v1_12, "G");
        v0_1.setBackgroundColor(-16777216);
        android.app.AlertDialog v1_3 = p6.getResources().getDisplayMetrics().density;
        mod.goggleview.WebRtcRv v3_1 = p6.getSharedPreferences("gv_webrtc", 0);
        android.view.View v2_1 = v3_1.getInt("offh", 190);
        if (v3_1.getBoolean("lastOn", 0)) {
            v2_1 = 360;
        }
        android.app.AlertDialog v1_6 = ((int) (v1_3 * ((float) v2_1)));
        v0_1.setMinimumHeight(v1_6);
        android.widget.FrameLayout v5_2 = new android.widget.FrameLayout(p6);
        v5_2.addView(v0_1, new android.widget.FrameLayout$LayoutParams(-1, v1_6));
        v0_1.loadUrl("file:///android_asset/webrtc-panel.html");
        android.app.AlertDialog v1_9 = new android.app.AlertDialog$Builder(p6);
        v1_9.setTitle("WebRTC");
        v1_9.setView(v5_2);
        v1_9.setPositiveButton("Close", 0);
        android.app.AlertDialog v1_10 = v1_9.create();
        v1_10.getWindow().setWindowAnimations(0);
        v1_10.show();
        mod.goggleview.WebRtcPanel.pinWidth(v1_10, p6);
        mod.goggleview.Sb.dlg(p6, v1_10);
        mod.goggleview.WebRtcPanel.liftTitle(v1_10);
        mod.goggleview.WebRtcPanel.addHotspotBtn(v1_10, p6);
        mod.goggleview.Sb.bold(v1_10);
        android.view.View v2_7 = v1_10.getWindow();
        v2_7.clearFlags(131080);
        v2_7.setSoftInputMode(20);
        v1_10.getButton(-1).setTextColor(-23552);
        android.view.View v2_11 = v1_10.getWindow().getDecorView();
        v2_11.setAlpha(0);
        v2_11.postDelayed(new mod.goggleview.WebRtcRv(v2_11), 400);
        return;
    }

    public void bind(android.webkit.WebView p1)
    {
        this.wv = p1;
        return;
    }

    public int getMax()
    {
        return mod.goggleview.WebRtcGlue.mx;
    }

    public int getMin()
    {
        return mod.goggleview.WebRtcGlue.mn;
    }

    public void ready()
    {
        android.webkit.WebView v0 = this.wv;
        if (v0 != null) {
            v0.postDelayed(new mod.goggleview.WebRtcRv(v0.getRootView()), 30);
            return;
        } else {
            return;
        }
    }

    public void setBitrate(int p4, int p5)
    {
        mod.goggleview.WebRtcGlue.mn = p4;
        mod.goggleview.WebRtcGlue.mx = p5;
        this.ctx.getSharedPreferences("gv_webrtc", 0).edit().putInt("mn", p4).putInt("mx", p5).apply();
        return;
    }

    public void size(int p3)
    {
        android.webkit.WebView v0 = this.wv;
        if (v0 != null) {
            v0.post(new mod.goggleview.WebRtcRz(v0, p3));
            return;
        } else {
            return;
        }
    }

    public String state()
    {
        return mod.goggleview.WebRtcGlue.status();
    }

    public void toggle()
    {
        mod.goggleview.WebRtcGlue.toggle(this.ctx);
        return;
    }
}
