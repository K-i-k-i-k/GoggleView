package mod.goggleview;
 class RtmpIn$2 implements java.lang.Runnable {
    final synthetic android.app.Activity val$a;
    final synthetic String val$msg;

    RtmpIn$2(android.app.Activity p1, String p2)
    {
        this.val$a = p1;
        this.val$msg = p2;
        return;
    }

    public void run()
    {
        try {
            android.widget.Toast.makeText(this.val$a, this.val$msg, 1).show();
        } catch (Throwable v0) {
        }
        return;
    }
}
