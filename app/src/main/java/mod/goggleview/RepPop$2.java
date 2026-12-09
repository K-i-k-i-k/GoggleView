package mod.goggleview;
 class RepPop$2 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;
    final synthetic String val$m;

    RepPop$2(android.content.Context p1, String p2)
    {
        this.val$c = p1;
        this.val$m = p2;
        return;
    }

    public void run()
    {
        try {
            android.widget.Toast.makeText(this.val$c.getApplicationContext(), this.val$m, 1).show();
        } catch (Throwable v0) {
        }
        return;
    }
}
