package mod.goggleview;
final enum class d$a extends java.lang.Enum {
    public static final enum mod.goggleview.d$a a;
    public static final enum mod.goggleview.d$a b;
    private static final synthetic mod.goggleview.d$a[] c;

    static d$a()
    {
        mod.goggleview.d$a.a = new mod.goggleview.d$a("PHONE_LOW_LATENCY", 0);
        mod.goggleview.d$a.b = new mod.goggleview.d$a("HDMI_SMOOTH", 1);
        mod.goggleview.d$a.c = mod.goggleview.d$a.a();
        return;
    }

    private d$a(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic mod.goggleview.d$a[] a()
    {
        return new mod.goggleview.d$a[] {mod.goggleview.d$a.a, mod.goggleview.d$a.b});
    }

    public static mod.goggleview.d$a valueOf(String p1)
    {
        return ((mod.goggleview.d$a) Enum.valueOf(mod.goggleview.d$a, p1));
    }

    public static mod.goggleview.d$a[] values()
    {
        return ((mod.goggleview.d$a[]) mod.goggleview.d$a.c.clone());
    }
}
