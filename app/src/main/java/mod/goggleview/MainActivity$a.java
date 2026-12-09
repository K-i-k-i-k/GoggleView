package mod.goggleview;
 class MainActivity$a implements mod.goggleview.h$a {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$a(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void f(mod.goggleview.MainActivity$a p0, a.g p1)
    {
        p0.l(p1);
        return;
    }

    public static synthetic void g(mod.goggleview.MainActivity$a p0, long p1, double p3)
    {
        p0.m(p1, p3);
        return;
    }

    public static synthetic void h(mod.goggleview.MainActivity$a p0, String p1)
    {
        p0.j(p1);
        return;
    }

    public static synthetic void i(mod.goggleview.MainActivity$a p0, String p1)
    {
        p0.k(p1);
        return;
    }

    private synthetic void j(String p2)
    {
        if (mod.goggleview.MainActivity.C(this.a).isOpen()) {
            mod.goggleview.MainActivity v0_3 = this.a;
            mod.goggleview.MainActivity.d0(v0_3, mod.goggleview.MainActivity.L(v0_3, p2));
        }
        return;
    }

    private synthetic void k(String p3)
    {
        if (mod.goggleview.MainActivity.C(this.a).isOpen()) {
            mod.goggleview.MainActivity v0_3 = this.a;
            mod.goggleview.MainActivity.G(v0_3, mod.goggleview.i.e(mod.goggleview.MainActivity.x(v0_3), p3));
            mod.goggleview.MainActivity.h0(this.a);
        }
        return;
    }

    private synthetic void l(a.g p2)
    {
        if (mod.goggleview.MainActivity.C(this.a).isOpen()) {
            mod.goggleview.MainActivity.J(this.a, p2);
            mod.goggleview.MainActivity.h0(this.a);
        }
        return;
    }

    private synthetic void m(long p3, double p5)
    {
        if (mod.goggleview.MainActivity.C(this.a).isOpen()) {
            if (p3 >= 1500) {
                mod.goggleview.MainActivity.P(this.a, "Waiting");
                return;
            } else {
                mod.goggleview.MainActivity.i0(this.a, p5);
                return;
            }
        } else {
            return;
        }
    }

    public void a(String p3)
    {
        mod.goggleview.GvMap.log(p3);
        if (mod.goggleview.MainActivity.k0(p3)) {
            mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.p(this, p3));
        }
        return;
    }

    public void b(a.g p3)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.r(this, p3));
        return;
    }

    public void c(String p3)
    {
        mod.goggleview.GvMap.log(p3);
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.s(this, p3));
        return;
    }

    public void d(long p7, double p9, long p11)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.q(this, p11, p9));
        return;
    }

    public void e(byte[] p2, int p3, int p4)
    {
        if ((!mod.goggleview.MainActivity.t(this.a)) && ((mod.goggleview.MainActivity.C(this.a) != null) && (mod.goggleview.MainActivity.C(this.a).isOpen()))) {
            mod.goggleview.MainActivity.T(this.a, p2, p3, p4);
        }
        return;
    }
}
