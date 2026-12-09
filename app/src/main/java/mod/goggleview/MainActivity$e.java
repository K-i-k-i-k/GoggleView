package mod.goggleview;
 class MainActivity$e implements mod.goggleview.K$a {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$e(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void e(mod.goggleview.MainActivity$e p0, String p1)
    {
        p0.j(p1);
        return;
    }

    public static synthetic void f(mod.goggleview.MainActivity$e p0, long p1, double p3)
    {
        p0.i(p1, p3);
        return;
    }

    public static synthetic void g(mod.goggleview.MainActivity$e p0, String p1)
    {
        p0.h(p1);
        return;
    }

    private synthetic void h(String p3)
    {
        if (!mod.goggleview.MainActivity.C(this.a).isOpen()) {
            mod.goggleview.MainActivity.D(this.a).close();
            mod.goggleview.MainActivity.f0(this.a);
            long v0_2 = this.a;
            mod.goggleview.MainActivity.P(v0_2, mod.goggleview.MainActivity.L(v0_2, p3));
            mod.goggleview.MainActivity.c0(this.a, 3000);
            return;
        } else {
            return;
        }
    }

    private synthetic void i(long p3, double p5)
    {
        if ((mod.goggleview.MainActivity.D(this.a).isOpen()) && (!mod.goggleview.MainActivity.C(this.a).isOpen())) {
            if (p3 >= 1500) {
                mod.goggleview.MainActivity.P(this.a, "Waiting");
            } else {
                mod.goggleview.MainActivity.i0(this.a, p5);
                return;
            }
        }
        return;
    }

    private synthetic void j(String p2)
    {
        if ((mod.goggleview.MainActivity.D(this.a).isOpen()) && (!mod.goggleview.MainActivity.C(this.a).isOpen())) {
            mod.goggleview.MainActivity v0_2 = this.a;
            mod.goggleview.MainActivity.d0(v0_2, mod.goggleview.MainActivity.L(v0_2, p2));
        }
        return;
    }

    public void a(byte[] p3, int p4)
    {
        mod.goggleview.MainActivity v0_0 = mod.goggleview.DumlProbe.feed(p3, p4);
        if (v0_0 != null) {
            this.c(v0_0);
        }
        if ((!mod.goggleview.MainActivity.t(this.a)) && ((mod.goggleview.MainActivity.D(this.a).isOpen()) && (!mod.goggleview.MainActivity.C(this.a).isOpen()))) {
            mod.goggleview.MainActivity.T(this.a, p3, 0, p4);
        }
        return;
    }

    public void b(String p2, Throwable p3)
    {
        mod.goggleview.GvMap.log(p2);
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.B(this, p2));
        return;
    }

    public void c(String p3)
    {
        mod.goggleview.GvMap.log(p3);
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.C(this, p3));
        return;
    }

    public void d(double p8, long p10)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.D(this, p10, p8));
        return;
    }
}
