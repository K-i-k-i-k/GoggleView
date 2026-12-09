package mod.goggleview;
 class RepPop$13 implements android.view.View$OnClickListener {
    final synthetic android.app.Dialog val$d;
    final synthetic android.widget.VideoView val$vv;

    RepPop$13(android.widget.VideoView p1, android.app.Dialog p2)
    {
        this.val$vv = p1;
        this.val$d = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        try {
            this.val$vv.stopPlayback();
        } catch (android.app.Dialog v0) {
        }
        this.val$d.dismiss();
        return;
    }
}
