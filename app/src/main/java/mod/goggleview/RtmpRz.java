package mod.goggleview;
public final class RtmpRz implements java.lang.Runnable {
    private final int px;
    private final android.webkit.WebView wv;

    RtmpRz(android.webkit.WebView p1, int p2)
    {
        this.wv = p1;
        this.px = p2;
        return;
    }

    public void run()
    {
        android.webkit.WebView v0 = this.wv;
        if (v0 != null) {
            android.view.ViewGroup$LayoutParams v1 = v0.getLayoutParams();
            if (v1 != null) {
                float v2_1 = v0.getResources().getDisplayMetrics();
                float v4_0 = this.px;
                int v3 = -2;
                if (v4_0 >= 0) {
                    v3 = ((int) (((float) v4_0) * v2_1.density));
                }
                v1.height = v3;
                v0.setLayoutParams(v1);
            }
        }
        return;
    }
}
