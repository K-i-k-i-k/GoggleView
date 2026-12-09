package mod.goggleview;
 class RepPop$9 implements android.media.MediaPlayer$OnErrorListener {
    final synthetic android.widget.TextView val$hint;
    final synthetic mod.goggleview.RepPop$Ico val$play;
    final synthetic mod.goggleview.RepPop$St val$s;

    RepPop$9(mod.goggleview.RepPop$St p1, android.widget.TextView p2, mod.goggleview.RepPop$Ico p3)
    {
        this.val$s = p1;
        this.val$hint = p2;
        this.val$play = p3;
        return;
    }

    public boolean onError(android.media.MediaPlayer p5, int p6, int p7)
    {
        this.val$s.err = 1;
        this.val$hint.setText("Cannot play clip");
        this.val$hint.setVisibility(0);
        this.val$play.setMode(0);
        return 1;
    }
}
