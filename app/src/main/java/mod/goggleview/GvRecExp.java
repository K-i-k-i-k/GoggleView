package mod.goggleview;
final class GvRecExp implements java.lang.Runnable {
    private final android.content.Context c;

    GvRecExp(android.content.Context p1)
    {
        this.c = p1;
        return;
    }

    public void run()
    {
        mod.goggleview.GvRec.exportLast(this.c);
        return;
    }
}
