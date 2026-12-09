package mod.goggleview;
final class RblDl$Sync implements java.lang.Runnable {

    RblDl$Sync()
    {
        return;
    }

    public void run()
    {
        try {
            android.content.Context v2 = mod.goggleview.GvRec.ctxPub();
        } catch (int v1) {
            return;
        }
        if (mod.goggleview.RblDl.access$000() != null) {
            int v1_0 = mod.goggleview.RblDl.access$000().getParent();
            if ((v1_0 instanceof android.view.ViewGroup)) {
                ((android.view.ViewGroup) v1_0).removeView(mod.goggleview.RblDl.access$000());
            }
            mod.goggleview.RblDl.access$002(0);
        }
        int v1_9;
        mod.goggleview.RblDl.access$102(0);
        mod.goggleview.RblDl.access$202(0);
        if ((!mod.goggleview.RblDl.access$300()) || ((!(v2 instanceof android.app.Activity)) || ((!mod.goggleview.GvRec.rblOn(v2)) || (mod.goggleview.GvMap.isFsOn())))) {
            v1_9 = 0;
        } else {
            v1_9 = 1;
        }
        if (v1_9 != 0) {
            int v1_10 = ((android.app.Activity) v2);
            if (v1_10.isFinishing()) {
                return;
            } else {
                android.view.View v3_3 = v1_10.findViewById(16908290);
                if (!(v3_3 instanceof android.widget.FrameLayout)) {
                    return;
                } else {
                    android.view.View v4_2 = mod.goggleview.RblDl.access$400(v1_10);
                    android.widget.FrameLayout$LayoutParams v5_3 = new android.widget.FrameLayout$LayoutParams(-2, -2, 81);
                    v5_3.bottomMargin = mod.goggleview.RblDl.access$500(v1_10, 28);
                    ((android.widget.FrameLayout) v3_3).addView(v4_2, v5_3);
                    v4_2.bringToFront();
                    mod.goggleview.RblDl.access$002(v4_2);
                    mod.goggleview.RblDl.access$102(1);
                    mod.goggleview.RblDl.access$202(v2);
                    return;
                }
            }
        } else {
            return;
        }
    }
}
