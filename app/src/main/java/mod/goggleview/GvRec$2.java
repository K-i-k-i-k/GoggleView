package mod.goggleview;
 class GvRec$2 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;
    final synthetic byte[] val$copy;
    final synthetic long val$us;

    GvRec$2(byte[] p2, android.content.Context p3, long p4)
    {
        this.val$copy = p2;
        this.val$c = p3;
        this.val$us = p4;
        return;
    }

    public void run()
    {
        mod.goggleview.GvRec.access$100().addAndGet((- this.val$copy.length));
        try {
            mod.goggleview.GvRec.access$200(this.val$c, this.val$copy, this.val$us);
        } catch (String v0_1) {
            android.util.Log.w("GVrec", new StringBuilder().append("handle: ").append(v0_1).toString());
        }
        return;
    }
}
