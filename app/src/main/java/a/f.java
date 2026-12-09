package a;
public final enum class F extends java.lang.Enum {
    public static final enum a.F c;
    public static final enum a.F d;
    private static final synthetic a.F[] e;
    private final String a;
    private final int b;

    static F()
    {
        a.F.c = new a.F("OSD", 0, "OSD", 0);
        a.F.d = new a.F("CLEAN", 1, "Clean", 1);
        a.F.e = a.F.a();
        return;
    }

    private F(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static synthetic a.F[] a()
    {
        return new a.F[] {a.F.c, a.F.d});
    }

    public static a.F valueOf(String p1)
    {
        return ((a.F) Enum.valueOf(a.F, p1));
    }

    public static a.F[] values()
    {
        return ((a.F[]) a.F.e.clone());
    }

    public int b()
    {
        return this.b;
    }

    public String c()
    {
        return this.a;
    }
}
