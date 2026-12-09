package mod.goggleview;
final class l$a {
    private final byte[] a;
    private int b;

    l$a(byte[] p1)
    {
        this.a = p1;
        return;
    }

    boolean a()
    {
        if (this.b(1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    int b(int p7)
    {
        if ((p7 < null) || ((p7 > 31) || ((this.b + p7) > (this.a.length * 8)))) {
            throw new IllegalArgumentException("Truncated SPS");
        } else {
            int v0_2 = 0;
            int v1_0 = 0;
            while (v0_2 < p7) {
                int v2_0 = this.b;
                v1_0 = ((v1_0 << 1) | ((this.a[(v2_0 >> 3)] >> (7 - (v2_0 & 7))) & 1));
                this.b = (v2_0 + 1);
                v0_2++;
            }
            return v1_0;
        }
    }

    int c()
    {
        int v0_0 = this.d();
        if ((v0_0 & 1) != 0) {
            return ((v0_0 + 1) / 2);
        } else {
            return (- (v0_0 / 2));
        }
    }

    int d()
    {
        IllegalArgumentException v0_0 = 0;
        while (!this.a()) {
            v0_0++;
            if (v0_0 > 30) {
                throw new IllegalArgumentException("Invalid Exp-Golomb value");
            }
        }
        String v1_5;
        if (v0_0 != null) {
            v1_5 = ((long) this.b(v0_0));
        } else {
            v1_5 = 0;
        }
        long v5_2 = (((1 << v0_0) - 1) + v1_5);
        if (v5_2 > 2147483647) {
            throw new IllegalArgumentException("Exp-Golomb value too large");
        } else {
            return ((int) v5_2);
        }
    }

    void e(int p1)
    {
        this.b(p1);
        return;
    }
}
