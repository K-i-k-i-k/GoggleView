package mod.goggleview;
 class RtmpIn$3 implements java.lang.Runnable {
    final synthetic mod.goggleview.MainActivity val$a;

    RtmpIn$3(mod.goggleview.MainActivity p1)
    {
        this.val$a = p1;
        return;
    }

    public void run()
    {
        try {
            Throwable v0_1 = new android.content.Intent(this.val$a, mod.goggleview.MainActivity);
            v0_1.addFlags(805437440);
            this.val$a.startActivity(v0_1);
        } catch (Throwable v0) {
        }
        return;
    }
}
