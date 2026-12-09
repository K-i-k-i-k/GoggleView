package mod.goggleview;
 class MainActivity$g implements mod.goggleview.g$c {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$g(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(mod.goggleview.MainActivity$g p0)
    {
        p0.e();
        return;
    }

    public static synthetic void d(mod.goggleview.MainActivity$g p0, android.view.Surface p1)
    {
        p0.f(p1);
        return;
    }

    private synthetic void e()
    {
        int v2_4;
        mod.goggleview.MainActivity v0_1 = mod.goggleview.MainActivity.s(this.a);
        boolean v1_2 = mod.goggleview.MainActivity.u(this.a).m();
        if ((mod.goggleview.MainActivity.v(this.a) == null) || (!mod.goggleview.MainActivity.v(this.a).isValid())) {
            v2_4 = 0;
        } else {
            v2_4 = 1;
        }
        v0_1.b(v1_2, v2_4);
        mod.goggleview.MainActivity.g0(this.a);
        mod.goggleview.MainActivity.h0(this.a);
        return;
    }

    private synthetic void f(android.view.Surface p3)
    {
        mod.goggleview.MainActivity v3_2;
        mod.goggleview.MainActivity.F(this.a, p3);
        mod.goggleview.b v0_2 = mod.goggleview.MainActivity.s(this.a);
        boolean vtmp3 = mod.goggleview.MainActivity.u(this.a).m();
        if ((p3 == null) || (!p3.isValid())) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        v0_2.b(vtmp3, v3_2);
        mod.goggleview.MainActivity.g0(this.a);
        mod.goggleview.MainActivity.h0(this.a);
        return;
    }

    public void a(String p2)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.H(this));
        return;
    }

    public void b(android.view.Surface p2, String p3)
    {
        mod.goggleview.MainActivity.b0(this.a, new mod.goggleview.G(this, p2));
        return;
    }
}
