package mod.goggleview;
public final class a {
    private byte[] a;
    private int b;
    private int c;
    private long d;

    public a()
    {
        byte[] v0_1 = new byte[65536];
        this.a = v0_1;
        return;
    }

    private void b(int p4)
    {
        if (p4 > 0) {
            int v0_1 = (this.b - p4);
            if (v0_1 > 0) {
                System.arraycopy(this.a, p4, this.a, 0, v0_1);
            }
            this.b = Math.max(0, v0_1);
            return;
        } else {
            return;
        }
    }

    private void c(int p3)
    {
        int v0_0 = this.a;
        if (p3 > v0_0.length) {
            int v0_2 = v0_0.length;
            while ((v0_2 < p3) && (v0_2 < 4194304)) {
                v0_2 = Math.min(4194304, (v0_2 * 2));
            }
            this.a = java.util.Arrays.copyOf(this.a, Math.max(p3, v0_2));
            return;
        } else {
            return;
        }
    }

    private static int d(byte[] p3, int p4, int p5)
    {
        int v4_1 = Math.max(0, p4);
        while (v4_1 <= (p5 - 3)) {
            if ((p3[v4_1] == 0) && (p3[(v4_1 + 1)] == 0)) {
                int v0_3 = p3[(v4_1 + 2)];
                if ((v0_3 == 1) || ((v4_1 <= (p5 - 4)) && ((v0_3 == 0) && (p3[(v4_1 + 3)] == 1)))) {
                    return v4_1;
                }
            }
            v4_1++;
        }
        return -1;
    }

    private void e()
    {
        int v0_1 = Math.min(this.b, 3);
        if (v0_1 > 0) {
            System.arraycopy(this.a, (this.b - v0_1), this.a, 0, v0_1);
        }
        this.b = v0_1;
        this.c = 0;
        return;
    }

    private static int g(byte[] p2, int p3, int p4)
    {
        if ((p3 > (p4 - 4)) || ((p2[p3] != 0) || ((p2[(p3 + 1)] != 0) || ((p2[(p3 + 2)] != 0) || (p2[(p3 + 3)] != 1))))) {
            return 3;
        } else {
            return 4;
        }
    }

    public void a(byte[] p7, int p8, int p9, mod.goggleview.a$a p10)
    {
        if ((p7 != 0) && ((p9 > 0) && (p10 != null))) {
            int v0 = 0;
            byte[] v8_6 = Math.max(0, p8);
            long v9_4 = Math.min(p9, (p7.length - v8_6));
            if (v9_4 > 0) {
                java.util.ArrayList v1_1 = new java.util.ArrayList();
                long v2 = this.d;
                this.c((this.b + v9_4));
                System.arraycopy(p7, v8_6, this.a, this.b, v9_4);
                int v7_2 = (this.b + v9_4);
                this.b = v7_2;
                int v7_3 = mod.goggleview.a.d(this.a, 0, v7_2);
                if (v7_3 >= 0) {
                    if (v7_3 > 0) {
                        this.b(v7_3);
                        this.c = 0;
                    }
                    while(true) {
                        int v7_4 = this.b;
                        if (v7_4 > 0) {
                            int v7_5 = mod.goggleview.a.g(this.a, 0, v7_4);
                            byte[] v8_4 = mod.goggleview.a.d(this.a, Math.max(v7_5, this.c), this.b);
                            if (v8_4 < null) {
                                break;
                            }
                            v1_1.add(java.util.Arrays.copyOfRange(this.a, 0, v8_4));
                            this.b(v8_4);
                            this.c = 0;
                        }
                        if (this.b > 4194304) {
                            this.e();
                        }
                        int v7_10 = v1_1.size();
                        while (v0 < v7_10) {
                            byte[] v8_9 = v1_1.get(v0);
                            v0++;
                            if (v2 == this.d) {
                                p10.a(((byte[]) v8_9));
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    this.c = Math.max(v7_5, (this.b - 3));
                } else {
                    this.e();
                    return;
                }
            }
        }
        return;
    }

    public declared_synchronized void f()
    {
        this.d = (this.d + 1);
        this.b = 0;
        this.c = 0;
        return;
    }
}
