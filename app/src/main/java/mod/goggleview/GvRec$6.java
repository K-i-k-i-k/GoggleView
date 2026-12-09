package mod.goggleview;
 class GvRec$6 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;

    GvRec$6(android.content.Context p1)
    {
        this.val$c = p1;
        return;
    }

    public void run()
    {
        try {
            mod.goggleview.GvRec.access$600(((android.app.Activity) this.val$c));
        } catch (String v0_4) {
            android.util.Log.w("GVrec", new StringBuilder().append("replay: ").append(v0_4).toString());
        }
        return;
    }
}
