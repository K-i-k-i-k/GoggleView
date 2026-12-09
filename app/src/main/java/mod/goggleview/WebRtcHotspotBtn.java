package mod.goggleview;
public class WebRtcHotspotBtn implements android.view.View$OnClickListener, java.lang.Runnable {
    private android.app.Activity act;
    private android.widget.ImageView btn;
    private boolean seen;

    public WebRtcHotspotBtn(android.app.Activity p1, android.widget.ImageView p2)
    {
        this.act = p1;
        this.btn = p2;
        return;
    }

    static boolean isOn(android.content.Context p6)
    {
        int v0_2 = p6.getSystemService("wifi");
        Object[] v4_1 = new Class[0];
        Object[] v4_0 = new Object[0];
    }

    public void onClick(android.view.View p5)
    {
        try {
            Throwable v0_1 = new android.content.Intent();
            v0_1.setClassName("com.android.settings", "com.android.settings.Settings$WifiTetherSettingsActivity");
            this.act.startActivity(v0_1);
            return;
        } catch (Throwable v0) {
            android.widget.Toast.makeText(this.act, "Hotspot settings not available", 1).show();
            return;
        }
    }

    public void run()
    {
        android.widget.ImageView v0 = this.btn;
        try {
            if (!mod.goggleview.WebRtcHotspotBtn.isOn(this.act)) {
                v0.setColorFilter(-1, android.graphics.PorterDuff$Mode.SRC_IN);
                if (!v0.isAttachedToWindow()) {
                    if (this.seen) {
                    }
                } else {
                    this.seen = 1;
                }
                v0.postDelayed(this, 1500);
            } else {
                v0.clearColorFilter();
            }
        } catch (Throwable) {
        }
        return;
    }
}
