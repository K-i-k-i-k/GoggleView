package mod.goggleview;
 class RepPop$10 implements android.widget.SeekBar$OnSeekBarChangeListener {
    final synthetic android.widget.TextView val$hint;
    final synthetic mod.goggleview.RepPop$Ico val$play;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.TextView val$tm;
    final synthetic android.widget.VideoView val$vv;

    RepPop$10(mod.goggleview.RepPop$St p1, android.widget.VideoView p2, android.widget.TextView p3, android.widget.TextView p4, mod.goggleview.RepPop$Ico p5)
    {
        this.val$s = p1;
        this.val$vv = p2;
        this.val$tm = p3;
        this.val$hint = p4;
        this.val$play = p5;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p4, int p5, boolean p6)
    {
        if ((p6) && (!this.val$s.err)) {
            mod.goggleview.RepPop$St.seek(this.val$s, this.val$vv, p5);
        }
        this.val$tm.setText(new StringBuilder().append(mod.goggleview.RepPop.access$300(p5)).append(" / ").append(mod.goggleview.RepPop.access$300(this.val$s.dur)).toString());
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p3)
    {
        this.val$s.seeking = 1;
        this.val$s.was = 0;
        try {
            this.val$s.was = this.val$vv.isPlaying();
        } catch (android.widget.VideoView v0) {
            return;
        }
        if (!this.val$s.was) {
            return;
        } else {
            this.val$vv.pause();
            return;
        }
    }

    public void onStopTrackingTouch(android.widget.SeekBar p4)
    {
        this.val$s.seeking = 0;
        if (!this.val$s.err) {
            this.val$s.done = 0;
            this.val$hint.setVisibility(8);
            mod.goggleview.RepPop$St.seek(this.val$s, this.val$vv, p4.getProgress());
            if (!this.val$s.was) {
                this.val$play.setMode(0);
            } else {
                this.val$vv.start();
                this.val$play.setMode(1);
            }
        }
        return;
    }
}
