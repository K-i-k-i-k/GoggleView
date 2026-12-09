package mod.goggleview;
final class WaitFeed$C implements android.view.View$OnClickListener {
    final android.app.Activity a;
    final android.app.Dialog d;
    final int w;

    WaitFeed$C(android.app.Activity p1, android.app.Dialog p2, int p3)
    {
        this.a = p1;
        this.d = p2;
        this.w = p3;
        return;
    }

    public void onClick(android.view.View p5)
    {
        try {
            this.d.dismiss();
            Throwable v0_1 = this.w;
            android.app.Activity v1 = this.a;
        } catch (Throwable v0) {
            return;
        }
        if (v0_1 != null) {
            android.content.Intent v2_1 = new android.content.Intent(v1, mod.goggleview.WaitPick);
            v2_1.putExtra("kind", v0_1);
            v1.startActivity(v2_1);
            return;
        } else {
            mod.goggleview.WaitFeed.set(v1, v0_1);
            mod.goggleview.WaitFeed.show(v1);
            return;
        }
    }
}
