package mod.goggleview;
final class c {
    private boolean a;
    private long b;
    private long c;

    c()
    {
        return;
    }

    void a()
    {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        return;
    }

    mod.goggleview.c$a b(mod.goggleview.e p13, long p14)
    {
        double v4_3;
        long v0 = p13.b();
        if (!this.a) {
            v4_3 = -4616189618054758400;
        } else {
            double v2_4 = this.c;
            if (p14 <= v2_4) {
            } else {
                double v4_0;
                double v4_5 = this.b;
                if (v0 < v4_5) {
                    v4_0 = v0;
                } else {
                    v4_0 = (v0 - v4_5);
                }
                v4_3 = ((((double) v4_0) * 4652007308841189376) / ((double) (p14 - v2_4)));
            }
        }
        long v7 = v4_3;
        this.a = 1;
        this.b = v0;
        this.c = p14;
        return new mod.goggleview.c$a(v7, p13.a(), p13.c());
    }
}
