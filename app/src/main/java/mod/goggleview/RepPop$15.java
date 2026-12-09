package mod.goggleview;
 class RepPop$15 implements java.lang.Runnable {
    final synthetic android.app.Dialog val$d;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.SeekBar val$sb;
    final synthetic android.widget.VideoView val$vv;

    RepPop$15(android.app.Dialog p1, mod.goggleview.RepPop$St p2, android.widget.VideoView p3, android.widget.SeekBar p4)
    {
        this.val$d = p1;
        this.val$s = p2;
        this.val$vv = p3;
        this.val$sb = p4;
        return;
    }

    public void run()
    {
        if (this.val$d.isShowing()) {
            if ((!this.val$s.seeking) && (!this.val$s.err)) {
                try {
                    int v0_2 = this.val$vv.getCurrentPosition();
                } catch (int v0) {
                }
                if (v0_2 > this.val$sb.getMax()) {
                    v0_2 = this.val$sb.getMax();
                }
                this.val$sb.setProgress(v0_2);
            }
            this.val$s.h.postDelayed(this, 200);
        }
        return;
    }
}
