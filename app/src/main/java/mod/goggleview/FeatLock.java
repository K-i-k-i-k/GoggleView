package mod.goggleview;
public final class FeatLock implements android.view.View$OnTouchListener {

    public FeatLock()
    {
        return;
    }

    public boolean onTouch(android.view.View p2, android.view.MotionEvent p3)
    {
        return mod.goggleview.FeatHint.blocked();
    }
}
