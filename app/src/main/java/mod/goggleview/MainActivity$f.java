package mod.goggleview;
 class MainActivity$f implements mod.goggleview.I$a {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$f(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void d(mod.goggleview.MainActivity$f p0, String p1)
    {
        p0.f(p1);
        return;
    }

    public static synthetic void e(mod.goggleview.MainActivity$f p0, String p1)
    {
        p0.g(p1);
        return;
    }

    private synthetic void f(String p3)
    {
        if ((!mod.goggleview.MainActivity.D(this.a).isOpen()) || (mod.goggleview.MainActivity.r(this.a))) {
            mod.goggleview.MainActivity.E(this.a, 0);
            mod.goggleview.MainActivity.e0(this.a);
            mod.goggleview.MainActivity.q(this.a).o();
            mod.goggleview.MainActivity.f0(this.a);
            mod.goggleview.MainActivity.C(this.a).close();
            mod.goggleview.MainActivity.a0(this.a);
            long v0_10 = this.a;
            mod.goggleview.MainActivity.P(v0_10, mod.goggleview.MainActivity.L(v0_10, p3));
            mod.goggleview.MainActivity.c0(this.a, 3000);
            return;
        } else {
            return;
        }
    }

    private synthetic void g(String p2)
    {
        if (mod.goggleview.MainActivity.C(this.a).isOpen()) {
            mod.goggleview.MainActivity v0_3 = this.a;
            mod.goggleview.MainActivity.d0(v0_3, mod.goggleview.MainActivity.L(v0_3, p2));
        }
        return;
    }

    public void a(String p3)
    {
        mod.goggleview.GvMap.log(p3);
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.E(this, p3));
        return;
    }

    public void b(byte[] p3, int p4)
    {
        if ((!mod.goggleview.MainActivity.t(this.a)) && (mod.goggleview.MainActivity.C(this.a).isOpen())) {
            mod.goggleview.MainActivity.q(this.a).a(p3, p4, mod.goggleview.MainActivity.p(this.a));
        }
        return;
    }

    public void c(String p2, Throwable p3)
    {
        mod.goggleview.GvMap.log(p2);
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.F(this, p2));
        return;
    }
}
