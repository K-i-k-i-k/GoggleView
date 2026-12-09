package mod.goggleview;
 class g$b implements mod.goggleview.g$d$b {
    final synthetic mod.goggleview.g a;

    g$b(mod.goggleview.g p1)
    {
        this.a = p1;
        return;
    }

    public void a(mod.goggleview.g$d p2, android.view.Surface p3, String p4)
    {
        if ((!mod.goggleview.g.e(this.a)) && (mod.goggleview.g.g(this.a) == p2)) {
            mod.goggleview.g.i(this.a, p3, p4);
            mod.goggleview.g.h(this.a, "HDMI On");
        }
        return;
    }

    public void b(mod.goggleview.g$d p2, String p3)
    {
        if ((!mod.goggleview.g.e(this.a)) && (mod.goggleview.g.g(this.a) == p2)) {
            String v3_2;
            mod.goggleview.g.i(this.a, 0, p3);
            mod.goggleview.g v2_1 = this.a;
            if (!mod.goggleview.g.f(v2_1)) {
                v3_2 = "No HDMI";
            } else {
                v3_2 = "HDMI Ready";
            }
            mod.goggleview.g.h(v2_1, v3_2);
        }
        return;
    }
}
