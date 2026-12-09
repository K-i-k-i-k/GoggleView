package mod.goggleview;
 class MainActivity$c implements mod.goggleview.m$a {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$c(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void f(mod.goggleview.MainActivity$c p0)
    {
        p0.k();
        return;
    }

    public static synthetic void g(mod.goggleview.MainActivity$c p0, String p1)
    {
        p0.l(p1);
        return;
    }

    public static synthetic void h(mod.goggleview.MainActivity$c p0, long p1)
    {
        p0.m(p1);
        return;
    }

    public static synthetic void i(mod.goggleview.MainActivity$c p0, int p1, int p2)
    {
        p0.o(p1, p2);
        return;
    }

    public static synthetic void j(mod.goggleview.MainActivity$c p0, long p1)
    {
        p0.n(p1);
        return;
    }

    private synthetic void k()
    {
        if (mod.goggleview.MainActivity.Q(this.a)) {
            mod.goggleview.MainActivity.P(this.a, "Video Error");
        }
        return;
    }

    private synthetic void l(String p2)
    {
        if (mod.goggleview.MainActivity.Q(this.a)) {
            mod.goggleview.MainActivity v2_4 = mod.goggleview.MainActivity.K(this.a, p2);
            if (!"Video Error".equals(v2_4)) {
                if (mod.goggleview.MainActivity.B(this.a)) {
                    mod.goggleview.MainActivity.d0(this.a, "Receiving");
                }
            } else {
                mod.goggleview.MainActivity.P(this.a, v2_4);
                return;
            }
        }
        return;
    }

    private synthetic void m(long p2)
    {
        mod.goggleview.MainActivity.X(this.a, p2);
        return;
    }

    private synthetic void n(long p2)
    {
        if ((mod.goggleview.MainActivity.y(this.a) != null) && (mod.goggleview.MainActivity.y(this.a).l(p2))) {
            mod.goggleview.MainActivity.S(this.a);
        }
        return;
    }

    private synthetic void o(int p2, int p3)
    {
        if ((mod.goggleview.MainActivity.Q(this.a)) || ((p2 > 0) && (p3 > 0))) {
            mod.goggleview.MainActivity.j0(this.a, p2, p3);
        }
        return;
    }

    public void a(long p3)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.v(this, p3));
        return;
    }

    public void b(String p3)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.u(this, p3));
        return;
    }

    public void c(String p1, Throwable p2)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.t(this));
        return;
    }

    public void d(long p3)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.w(this, p3));
        return;
    }

    public void e(int p3, int p4)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.x(this, p3, p4));
        return;
    }
}
