package mod.goggleview;
 class RepPop$1 implements java.lang.Runnable {

    RepPop$1()
    {
        return;
    }

    public void run()
    {
        Throwable v0 = mod.goggleview.RepPop.access$000();
        mod.goggleview.RepPop.access$002(0);
        try {
            if ((v0 != null) && (v0.isShowing())) {
                v0.dismiss();
            }
        } catch (Throwable v0) {
        }
        return;
    }
}
