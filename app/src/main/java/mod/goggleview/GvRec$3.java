package mod.goggleview;
 class GvRec$3 implements java.lang.Runnable {
    final synthetic android.webkit.WebView val$w;

    GvRec$3(android.webkit.WebView p1)
    {
        this.val$w = p1;
        return;
    }

    public void run()
    {
        try {
            this.val$w.evaluateJavascript("window.gvClip&&window.gvClip()", 0);
        } catch (Throwable v0) {
        }
        return;
    }
}
