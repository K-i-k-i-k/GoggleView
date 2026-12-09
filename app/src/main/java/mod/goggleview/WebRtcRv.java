package mod.goggleview;
public final class WebRtcRv implements java.lang.Runnable {
    private final android.view.View v;

    WebRtcRv(android.view.View p1)
    {
        this.v = p1;
        return;
    }

    public void run()
    {
        android.view.View v0 = this.v;
        if (v0 != null) {
            v0.setAlpha(1065353216);
        }
        return;
    }
}
