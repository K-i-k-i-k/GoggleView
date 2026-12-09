package mod.goggleview;
 class RepPop$Sk implements android.view.View$OnTouchListener, android.view.View$OnLayoutChangeListener {

    RepPop$Sk()
    {
        return;
    }

    public void onLayoutChange(android.view.View p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13)
    {
        try {
            p5.setSystemGestureExclusionRects(java.util.Collections.singletonList(new android.graphics.Rect(0, 0, (p8 - p6), (p9 - p7))));
        } catch (Throwable v0) {
        }
        return;
    }

    public boolean onTouch(android.view.View p3, android.view.MotionEvent p4)
    {
        if (p4.getActionMasked() == 0) {
            int v0_1 = p3.getParent();
            if (v0_1 != 0) {
                v0_1.requestDisallowInterceptTouchEvent(1);
            }
        }
        return 0;
    }
}
