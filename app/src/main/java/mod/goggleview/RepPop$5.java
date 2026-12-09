package mod.goggleview;
 class RepPop$5 implements java.lang.Runnable {
    final synthetic android.widget.TextView val$hint;
    final synthetic mod.goggleview.RepPop$Ico val$play;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.VideoView val$vv;

    RepPop$5(mod.goggleview.RepPop$St p1, android.widget.TextView p2, android.widget.VideoView p3, mod.goggleview.RepPop$Ico p4)
    {
        this.val$s = p1;
        this.val$hint = p2;
        this.val$vv = p3;
        this.val$play = p4;
        return;
    }

    public void run()
    {
        if (!this.val$s.err) {
            if ((!this.val$s.done) && (this.val$hint.getVisibility() != 0)) {
                if (!this.val$vv.isPlaying()) {
                    this.val$vv.start();
                    this.val$play.setMode(1);
                } else {
                    this.val$vv.pause();
                    this.val$play.setMode(0);
                }
            } else {
                this.val$s.done = 0;
                this.val$hint.setVisibility(8);
                this.val$vv.seekTo(0);
                this.val$vv.start();
                this.val$play.setMode(1);
            }
        }
        return;
    }
}
