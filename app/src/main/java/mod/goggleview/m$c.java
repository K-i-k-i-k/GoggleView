package mod.goggleview;
final class m$c {
    private final byte[] a;
    private final int b;
    private final long c;
    private final long d;

    private m$c(byte[] p1, int p2, long p3, long p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p5;
        return;
    }

    synthetic m$c(byte[] p1, int p2, long p3, long p5, a.k p7)
    {
        this(p1, p2, p3, p5);
        return;
    }

    static bridge synthetic byte[] a(mod.goggleview.m$c p0)
    {
        return p0.a;
    }

    static bridge synthetic long b(mod.goggleview.m$c p2)
    {
        return p2.c;
    }

    static bridge synthetic long c(mod.goggleview.m$c p2)
    {
        return p2.d;
    }

    static bridge synthetic int d(mod.goggleview.m$c p0)
    {
        return p0.b;
    }
}
