package mod.goggleview;
final class GvMapFs implements java.lang.Runnable {
    private final boolean z;

    GvMapFs(boolean p1)
    {
        this.z = p1;
        return;
    }

    public void run()
    {
        mod.goggleview.GvMap.doFs(this.z);
        return;
    }
}
