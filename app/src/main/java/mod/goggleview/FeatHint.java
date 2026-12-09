package mod.goggleview;
public class FeatHint implements java.lang.Runnable {
    private static mod.goggleview.FeatHint cur;
    public static boolean locked;
    public static long until;
    private mod.goggleview.MainActivity act;
    private mod.goggleview.FeatAdp adp;
    private int dir;
    private android.widget.ListView lv;
    private mod.goggleview.FeatMenu menu;
    private int orig;
    private android.widget.ListPopupWindow pop;
    private int pos;
    private boolean stopped;
    private int ticks;

    public FeatHint(mod.goggleview.MainActivity p2, android.widget.ListPopupWindow p3, mod.goggleview.FeatAdp p4, android.widget.ListView p5, mod.goggleview.FeatMenu p6)
    {
        this.act = p2;
        this.pop = p3;
        this.adp = p4;
        this.lv = p5;
        this.menu = p6;
        this.dir = -1;
        return;
    }

    public static boolean blocked()
    {
        if (android.os.SystemClock.elapsedRealtime() >= mod.goggleview.FeatHint.until) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void start(mod.goggleview.MainActivity p8, android.widget.ListPopupWindow p9, mod.goggleview.FeatAdp p10, android.widget.ListView p11, mod.goggleview.FeatMenu p12)
    {
        if (!p8.getSharedPreferences("gv_hint", 0).getBoolean("feat_drag", 0)) {
            mod.goggleview.FeatHint v0_0 = new mod.goggleview.FeatHint(p8, p9, p10, p11, p12);
            mod.goggleview.FeatHint.cur = v0_0;
            p11.postDelayed(v0_0, 300);
            mod.goggleview.FeatHint.locked = 1;
            mod.goggleview.FeatHint.until = (android.os.SystemClock.elapsedRealtime() + 2000);
            p11.getRootView().setOnTouchListener(new mod.goggleview.FeatLock());
            return;
        } else {
            return;
        }
    }

    public static boolean stopNow()
    {
        mod.goggleview.FeatHint v0 = mod.goggleview.FeatHint.cur;
        if (v0 != null) {
            v0.markSeen();
            v0.cleanup();
            return 1;
        } else {
            return 0;
        }
    }

    private void tick()
    {
        if (!this.stopped) {
            if (this.pop.isShowing()) {
                android.widget.ListView v0_8 = this.ticks;
                if (v0_8 < 2147483647) {
                    if (v0_8 != null) {
                        if ((v0_8 % 5) == 0) {
                            android.widget.ListView v0_1 = this.pos;
                            long v1_1 = this.dir;
                            int v2 = (v0_1 + v1_1);
                            int v3 = this.orig;
                            if ((v2 < 1) || (v2 > v3)) {
                                long v1_2 = (- v1_1);
                                this.dir = v1_2;
                                v2 = (v0_1 + v1_2);
                                if ((v2 < 1) || (v2 > v3)) {
                                    android.widget.ListView v0_3 = this.adp;
                                    v0_3.grey = (v0_3.grey ^ 1);
                                    v0_3.hl = this.pos;
                                    v0_3.notifyDataSetChanged();
                                    this.ticks = (this.ticks + 1);
                                    this.lv.postDelayed(this, 300);
                                    return;
                                }
                            }
                            this.menu.hintSwap(v0_1, v2);
                            this.pos = v2;
                        }
                    } else {
                        long v1_5 = (this.adp.getCount() - 1);
                        if (v1_5 > 0) {
                            this.orig = v1_5;
                            this.pos = v1_5;
                        } else {
                            this.cleanup();
                            return;
                        }
                    }
                    v0_3 = this.adp;
                    v0_3.grey = (v0_3.grey ^ 1);
                    v0_3.hl = this.pos;
                    v0_3.notifyDataSetChanged();
                    this.ticks = (this.ticks + 1);
                    this.lv.postDelayed(this, 300);
                    return;
                } else {
                    this.markSeen();
                    this.cleanup();
                    return;
                }
            } else {
                this.cleanup();
                return;
            }
        } else {
            return;
        }
    }

    public void cleanup()
    {
        this.stopped = 1;
        mod.goggleview.FeatHint.locked = 0;
        if (mod.goggleview.FeatHint.cur == this) {
            mod.goggleview.FeatHint.cur = 0;
        }
        while(true) {
            mod.goggleview.FeatAdp v0_5 = this.pos;
            int v1_0 = this.orig;
            if (v0_5 == v1_0) {
                break;
            }
            int v2;
            if (v0_5 >= v1_0) {
                v2 = (v0_5 - 1);
            } else {
                v2 = (v0_5 + 1);
            }
            this.menu.hintSwap(v0_5, v2);
            this.pos = v2;
        }
        mod.goggleview.FeatAdp v0_1 = this.adp;
        v0_1.hl = -1;
        v0_1.grey = 0;
        v0_1.notifyDataSetChanged();
        return;
    }

    public void markSeen()
    {
        this.act.getSharedPreferences("gv_hint", 0).edit().putBoolean("feat_drag", 1).apply();
        return;
    }

    public void run()
    {
        try {
            this.tick();
            return;
        } catch (Throwable v0) {
            this.cleanup();
            return;
        }
    }
}
