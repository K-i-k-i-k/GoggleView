package mod.goggleview;
 class GvRec$4 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;

    GvRec$4(android.content.Context p1)
    {
        this.val$c = p1;
        return;
    }

    public void run()
    {
        try {
            Throwable v0 = this.val$c;
            mod.goggleview.GvRec.access$000(v0);
            mod.goggleview.GvRec.access$300(v0).delete();
            mod.goggleview.RepPop.cleanup(v0);
            mod.goggleview.RepPop.wipe(v0);
        } catch (Throwable v0) {
        }
        mod.goggleview.GvRec.access$400();
        return;
    }
}
