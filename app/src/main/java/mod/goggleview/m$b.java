package mod.goggleview;
final enum class m$b extends java.lang.Enum {
    public static final enum mod.goggleview.m$b a;
    public static final enum mod.goggleview.m$b b;
    public static final enum mod.goggleview.m$b c;
    private static final synthetic mod.goggleview.m$b[] d;

    static m$b()
    {
        mod.goggleview.m$b.a = new mod.goggleview.m$b("CONSUMED", 0);
        mod.goggleview.m$b.b = new mod.goggleview.m$b("RETRY", 1);
        mod.goggleview.m$b.c = new mod.goggleview.m$b("DISCONTINUITY", 2);
        mod.goggleview.m$b.d = mod.goggleview.m$b.a();
        return;
    }

    private m$b(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic mod.goggleview.m$b[] a()
    {
        return new mod.goggleview.m$b[] {mod.goggleview.m$b.a, mod.goggleview.m$b.b, mod.goggleview.m$b.c});
    }

    public static mod.goggleview.m$b valueOf(String p1)
    {
        return ((mod.goggleview.m$b) Enum.valueOf(mod.goggleview.m$b, p1));
    }

    public static mod.goggleview.m$b[] values()
    {
        return ((mod.goggleview.m$b[]) mod.goggleview.m$b.d.clone());
    }
}
