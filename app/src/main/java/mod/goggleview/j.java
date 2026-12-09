package mod.goggleview;
final class J {
    private final long a;
    private String b;
    private String c;
    private long d;

    J(long p3)
    {
        this.a = Math.max(0, p3);
        return;
    }

    private long f(String p5, long p6)
    {
        if (java.util.Objects.equals(this.c, p5)) {
            long v2_1 = (this.d - Math.max(0, p6));
            if (v2_1 > 0) {
                return v2_1;
            } else {
                this.c = 0;
                this.d = 0;
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static long g(long p4, long p6)
    {
        if (p6 <= (9223372036854775807 - p4)) {
            return (p4 + p6);
        } else {
            return 9223372036854775807;
        }
    }

    declared_synchronized boolean a(String p4, long p5)
    {
        if ((p4 != 0) && (!p4.isEmpty())) {
            if (this.b == null) {
                if (this.f(p4, p5) <= 0) {
                    this.b = p4;
                    return 1;
                } else {
                    return 0;
                }
            } else {
            }
        }
        return 0;
    }

    declared_synchronized void b(String p3)
    {
        if (java.util.Objects.equals(this.b, p3)) {
            this.b = 0;
        }
        if (java.util.Objects.equals(this.c, p3)) {
            this.c = 0;
            this.d = 0;
        }
        return;
    }

    declared_synchronized boolean c(String p4, boolean p5, long p6)
    {
        if (java.util.Objects.equals(this.b, p4)) {
            this.b = 0;
            if (p5 == null) {
                this.c = p4;
                this.d = mod.goggleview.J.g(Math.max(0, p6), this.a);
            } else {
                if (java.util.Objects.equals(this.c, p4)) {
                    this.c = 0;
                    this.d = 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    declared_synchronized void d()
    {
        this.b = 0;
        this.c = 0;
        this.d = 0;
        return;
    }

    declared_synchronized long e(String p1, long p2)
    {
        return this.f(p1, p2);
    }
}
