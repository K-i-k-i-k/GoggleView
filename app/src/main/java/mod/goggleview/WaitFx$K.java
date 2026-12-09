package mod.goggleview;
final class WaitFx$K implements android.view.View$OnClickListener {
    final android.app.Activity a;
    final android.widget.Button b1;
    final android.widget.Button b2;
    final int w;

    WaitFx$K(android.app.Activity p1, int p2, android.widget.Button p3, android.widget.Button p4)
    {
        this.a = p1;
        this.w = p2;
        this.b1 = p3;
        this.b2 = p4;
        return;
    }

    public void onClick(android.view.View p6)
    {
        try {
            android.app.Activity v4 = this.a;
            int v1 = this.w;
        } catch (Throwable) {
            return;
        }
        if (mod.goggleview.WaitFx.fx(v4) == v1) {
            v1 = 0;
        }
        android.widget.Button v2_0 = v4.getSharedPreferences("goggleview_prefs", 0).edit();
        v2_0.putInt("wait_fx", v1);
        v2_0.apply();
        int v3_1 = 0;
        if (v1 == 1) {
            v3_1 = 1;
        }
        mod.goggleview.WaitFx.style(this.b1, v3_1);
        int v3_2 = 0;
        if (v1 == 2) {
            v3_2 = 1;
        }
        mod.goggleview.WaitFx.style(this.b2, v3_2);
        mod.goggleview.WaitFx.reapply();
        return;
    }
}
