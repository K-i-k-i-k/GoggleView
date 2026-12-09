package mod.goggleview;
public final synthetic class x implements java.lang.Runnable {
    public final synthetic mod.goggleview.MainActivity$c a;
    public final synthetic int b;
    public final synthetic int c;

    public synthetic x(mod.goggleview.MainActivity$c p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        mod.goggleview.MainActivity$c.i(this.a, this.b, this.c);
        return;
    }
}
