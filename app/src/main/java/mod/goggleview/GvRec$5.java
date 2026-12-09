package mod.goggleview;
 class GvRec$5 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;

    GvRec$5(android.content.Context p1)
    {
        this.val$c = p1;
        return;
    }

    public void run()
    {
        try {
            String v0_0 = this.val$c;
            System.currentTimeMillis();
            mod.goggleview.GvRec.access$500(v0_0);
        } catch (String v0_1) {
            android.util.Log.w("GVrec", new StringBuilder().append("save failed: ").append(v0_1).toString());
            mod.goggleview.GvRec.forceExp = 0;
            mod.goggleview.GvRec.clearCut();
            mod.goggleview.GvRec.access$400();
            return;
        }
        if ((!mod.goggleview.GvRec.rblOn(v0_0)) && (!mod.goggleview.GvRec.forceExp)) {
            mod.goggleview.GvRec.forceExp = 0;
            mod.goggleview.GvRec.clearCut();
            mod.goggleview.GvRec.access$400();
            return;
        } else {
            mod.goggleview.GvRec.exportLast(v0_0);
            mod.goggleview.GvRec.forceExp = 0;
            mod.goggleview.GvRec.clearCut();
            mod.goggleview.GvRec.access$400();
            return;
        }
    }
}
