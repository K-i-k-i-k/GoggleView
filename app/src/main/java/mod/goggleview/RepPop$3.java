package mod.goggleview;
 class RepPop$3 implements java.lang.Runnable {
    final synthetic Object val$w;

    RepPop$3(Object p1)
    {
        this.val$w = p1;
        return;
    }

    public void run()
    {
        try {
            ((android.webkit.WebView) this.val$w).clearCache(1);
        } catch (Throwable v0) {
        }
        return;
    }
}
