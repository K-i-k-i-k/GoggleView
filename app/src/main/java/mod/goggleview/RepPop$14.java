package mod.goggleview;
 class RepPop$14 implements android.content.DialogInterface$OnDismissListener {
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.VideoView val$vv;

    RepPop$14(android.widget.VideoView p1, mod.goggleview.RepPop$St p2)
    {
        this.val$vv = p1;
        this.val$s = p2;
        return;
    }

    public void onDismiss(android.content.DialogInterface p3)
    {
        try {
            this.val$vv.stopPlayback();
        } catch (android.os.Handler v0) {
        }
        if (this.val$s.tick != null) {
            this.val$s.h.removeCallbacks(this.val$s.tick);
        }
        return;
    }
}
