package a;
final enum class g$a extends java.lang.Enum {
    public static final enum a.g$a d;
    public static final enum a.g$a e;
    public static final enum a.g$a f;
    public static final enum a.g$a g;
    public static final enum a.g$a h;
    public static final enum a.g$a i;
    private static final synthetic a.g$a[] j;
    final int a;
    final int b;
    final int c;

    static g$a()
    {
        a.g$a.d = new a.g$a("FHD_16_9", 0, 10, 1920, 1080);
        a.g$a.e = new a.g$a("K27_16_9", 1, 45, 2688, 1512);
        a.g$a.f = new a.g$a("K4_16_9", 2, 16, 3840, 2160);
        a.g$a.g = new a.g$a("FHD_4_3", 3, 98, 1440, 1080);
        a.g$a.h = new a.g$a("K27_4_3", 4, 95, 2688, 2016);
        a.g$a.i = new a.g$a("K4_4_3", 5, 103, 3840, 2880);
        a.g$a.j = a.g$a.a();
        return;
    }

    private g$a(String p1, int p2, int p3, int p4, int p5)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        return;
    }

    private static synthetic a.g$a[] a()
    {
        a.g$a v2 = a.g$a.f;
        a.g$a v4 = a.g$a.h;
        return new a.g$a[] {a.g$a.d, a.g$a.i});
    }

    static a.g$a b(Integer p7)
    {
        if (p7 != null) {
            a.g$a[] v1 = a.g$a.values();
            int v3 = 0;
            while (v3 < v1.length) {
                a.g$a v4 = v1[v3];
                if (v4.a != p7.intValue()) {
                    v3++;
                } else {
                    return v4;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static a.g$a valueOf(String p1)
    {
        return ((a.g$a) Enum.valueOf(a.g$a, p1));
    }

    public static a.g$a[] values()
    {
        return ((a.g$a[]) a.g$a.j.clone());
    }
}
