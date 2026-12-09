package mod.goggleview;
final class WaitFeed$R implements java.lang.Runnable {
    android.content.Context ctx;
    int kind;
    boolean ok;
    int op;
    android.net.Uri uri;

    WaitFeed$R(int p1, android.content.Context p2, android.net.Uri p3, int p4)
    {
        this.op = p1;
        this.ctx = p2;
        this.uri = p3;
        this.kind = p4;
        return;
    }

    public void run()
    {
        android.widget.Toast v0_0 = this.op;
        if (v0_0 != null) {
            if (v0_0 != 1) {
                int v3_2 = mod.goggleview.WaitPick.cur;
                if (v3_2 != 0) {
                    v3_2.finish();
                    mod.goggleview.WaitPick.cur = 0;
                }
                android.content.Context v1_0 = this.ctx;
                if (!this.ok) {
                    android.widget.Toast.makeText(v1_0, "Could not load that file", 1).show();
                    return;
                } else {
                    android.widget.Toast v0_3 = this.kind;
                    mod.goggleview.WaitFeed.set(v1_0, v0_3);
                    if (v0_3 == 1) {
                        mod.goggleview.MainActivity v2_2 = mod.goggleview.WaitFeed.act;
                        if (v2_2 != null) {
                            mod.goggleview.WaitFeed.show(v2_2);
                        }
                    }
                    return;
                }
            } else {
                int v3_1;
                android.widget.Toast v0_4 = this.kind;
                android.content.Context v1_2 = this.ctx;
                mod.goggleview.MainActivity v2_3 = this.uri;
                if (v0_4 != 1) {
                    v3_1 = mod.goggleview.WaitFeed.importVideo(v1_2, v2_3);
                } else {
                    v3_1 = mod.goggleview.WaitFeed.importLogo(v1_2, v2_3);
                }
                mod.goggleview.WaitFeed$R v4_1 = new mod.goggleview.WaitFeed$R(2, v1_2, v2_3, v0_4);
                v4_1.ok = v3_1;
                new android.os.Handler(android.os.Looper.getMainLooper()).post(v4_1);
                return;
            }
        } else {
            android.widget.Toast v0_5 = mod.goggleview.WaitFeed.tv;
            if (v0_5 != null) {
                mod.goggleview.WaitFeed.sync(v0_5, v0_5.getVisibility());
            }
            return;
        }
    }
}
