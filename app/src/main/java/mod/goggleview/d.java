package mod.goggleview;
public final synthetic class D implements java.lang.Runnable {
    public final synthetic mod.goggleview.MainActivity$e a;
    public final synthetic long b;
    public final synthetic double c;

    public synthetic D(mod.goggleview.MainActivity$e p1, long p2, double p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        return;
    }

    public final void run()
    {
        mod.goggleview.MainActivity$e.f(this.a, this.b, this.c);
        return;
    }
}
