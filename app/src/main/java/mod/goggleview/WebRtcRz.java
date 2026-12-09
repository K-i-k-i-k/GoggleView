package mod.goggleview;
public final class WebRtcRz implements java.lang.Runnable {
    private final int px;
    private final android.webkit.WebView wv;

    WebRtcRz(android.webkit.WebView p1, int p2)
    {
        this.wv = p1;
        this.px = p2;
        return;
    }

    public void run()
    {
        android.webkit.WebView v0 = this.wv;
        if ((v0 != null) && (v0.getLayoutParams() != null)) {
            mod.goggleview.WebRtcRv v2_4 = v0.getResources().getDisplayMetrics().density;
            int v4 = this.px;
            long v3_0 = -2;
            if (v4 < 0) {
                v0.getContext().getSharedPreferences("gv_webrtc", 0).edit().putBoolean("lastOn", 1).apply();
                v0.setMinimumHeight(((int) (1135869952 * v2_4)));
            } else {
                v3_0 = ((int) (((float) v4) * v2_4));
                v0.setMinimumHeight(0);
                v0.getContext().getSharedPreferences("gv_webrtc", 0).edit().putInt("offh", v4).putBoolean("lastOn", 0).apply();
            }
            android.view.View v1_5 = v0.getLayoutParams();
            v1_5.height = v3_0;
            v0.setLayoutParams(v1_5);
            android.view.View v1_6 = v0.getRootView();
            v1_6.postDelayed(new mod.goggleview.WebRtcRv(v1_6), 80);
        }
        return;
    }
}
