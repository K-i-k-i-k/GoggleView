package mod.goggleview;
 class MainActivity$Br implements java.lang.Runnable {
    final mod.goggleview.MainActivity act;

    MainActivity$Br(mod.goggleview.MainActivity p1)
    {
        this.act = p1;
        return;
    }

    public void run()
    {
        this.act.rtmpBrUi();
        return;
    }
}
