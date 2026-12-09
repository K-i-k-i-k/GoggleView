package mod.goggleview;
 class RepPop$7 implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic android.widget.TextView val$hint;
    final synthetic mod.goggleview.RepPop$Ico val$play;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.SeekBar val$sb;
    final synthetic android.widget.VideoView val$vv;

    RepPop$7(mod.goggleview.RepPop$St p1, android.widget.VideoView p2, android.widget.SeekBar p3, android.widget.TextView p4, mod.goggleview.RepPop$Ico p5)
    {
        this.val$s = p1;
        this.val$vv = p2;
        this.val$sb = p3;
        this.val$hint = p4;
        this.val$play = p5;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p5)
    {
        this.val$s.mp = p5;
        this.val$s.done = 0;
        this.val$s.err = 0;
        int v0_0 = this.val$vv.getDuration();
        if (v0_0 <= 0) {
            v0_0 = 0;
        }
        this.val$s.dur = v0_0;
        this.val$sb.setMax(Math.max(1, this.val$s.dur));
        this.val$hint.setVisibility(8);
        this.val$vv.start();
        this.val$play.setMode(1);
        return;
    }
}
