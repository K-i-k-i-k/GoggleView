package mod.goggleview;
 class RepPop$8 implements android.media.MediaPlayer$OnCompletionListener {
    final synthetic android.widget.TextView val$hint;
    final synthetic mod.goggleview.RepPop$Ico val$play;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic android.widget.SeekBar val$sb;

    RepPop$8(mod.goggleview.RepPop$St p1, android.widget.TextView p2, mod.goggleview.RepPop$Ico p3, android.widget.SeekBar p4)
    {
        this.val$s = p1;
        this.val$hint = p2;
        this.val$play = p3;
        this.val$sb = p4;
        return;
    }

    public void onCompletion(android.media.MediaPlayer p4)
    {
        this.val$s.done = 1;
        this.val$hint.setText("Tap to replay");
        this.val$hint.setVisibility(0);
        this.val$play.setMode(0);
        this.val$sb.setProgress(this.val$sb.getMax());
        return;
    }
}
