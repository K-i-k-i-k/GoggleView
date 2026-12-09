package mod.goggleview;
 class SeiDump$1 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;
    final synthetic int val$n;

    SeiDump$1(android.content.Context p1, int p2)
    {
        this.val$c = p1;
        this.val$n = p2;
        return;
    }

    public void run()
    {
        try {
            android.widget.Toast.makeText(this.val$c, new StringBuilder().append("SEI MARK ").append(this.val$n).toString(), 0).show();
        } catch (Throwable v0) {
        }
        return;
    }
}
