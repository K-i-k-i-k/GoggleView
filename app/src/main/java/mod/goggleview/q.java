package mod.goggleview;
public final synthetic class q implements java.lang.Runnable {
    public final synthetic mod.goggleview.MainActivity$a a;
    public final synthetic long b;
    public final synthetic double c;

    public synthetic q(mod.goggleview.MainActivity$a p1, long p2, double p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        return;
    }

    public final void run()
    {
        mod.goggleview.MainActivity$a.g(this.a, this.b, this.c);
        return;
    }
}
