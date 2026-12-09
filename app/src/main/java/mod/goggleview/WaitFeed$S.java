package mod.goggleview;
final class WaitFeed$S implements android.widget.SeekBar$OnSeekBarChangeListener {
    final android.content.Context c;
    final android.app.Dialog d;
    float dm;
    final android.view.View r;
    final android.widget.TextView t;

    WaitFeed$S(android.content.Context p1, android.widget.TextView p2, android.app.Dialog p3, android.view.View p4)
    {
        this.c = p1;
        this.t = p2;
        this.d = p3;
        this.r = p4;
        return;
    }

    private void fade(boolean p9)
    {
        try {
            int v2;
            int v1;
            android.app.Dialog v0 = this.d;
        } catch (Throwable) {
            return;
        }
        if (!p9) {
            v1 = 1065353216;
            v2 = 255;
        } else {
            v1 = 1053609165;
            v2 = 102;
        }
        android.view.Window v3_2 = this.r;
        if (v3_2 != null) {
            v3_2.setAlpha(v1);
        }
        android.view.Window v3_0 = this.c.getResources();
        float v4_1 = v3_0.getIdentifier("topPanel", "id", "android");
        if (v4_1 != 0) {
            float v4_2 = v0.findViewById(v4_1);
            if (v4_2 != 0) {
                v4_2.setAlpha(v1);
            }
        }
        float v4_4 = v3_0.getIdentifier("buttonPanel", "id", "android");
        if (v4_4 != 0) {
            float v4_5 = v0.findViewById(v4_4);
            if (v4_5 != 0) {
                v4_5.setAlpha(v1);
            }
        }
        android.view.Window v3_1 = v0.getWindow();
        float v4_7 = v3_1.getDecorView().getBackground();
        if (v4_7 != 0) {
            v4_7.mutate().setAlpha(v2);
        }
        if (!p9) {
            v3_1.setDimAmount(this.dm);
            return;
        } else {
            this.dm = v3_1.getAttributes().dimAmount;
            v3_1.setDimAmount(0);
            return;
        }
    }

    public void onProgressChanged(android.widget.SeekBar p5, int p6, boolean p7)
    {
        int v0 = (p6 + 10);
        android.content.SharedPreferences$Editor v1_0 = this.t;
        if (v1_0 != null) {
            v1_0.setText(mod.goggleview.WaitFeed.sizeLabel(v0));
        }
        if (p7) {
            android.content.SharedPreferences$Editor v1_2 = this.c.getSharedPreferences("goggleview_prefs", 0).edit();
            v1_2.putInt("wait_logo_pct", v0);
            v1_2.apply();
            mod.goggleview.WaitFeed.applyScale(v0);
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p2)
    {
        this.fade(1);
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p2)
    {
        this.fade(0);
        return;
    }
}
