package a;
public final class e {
    private int a;

    public e()
    {
        this.a = 1;
        return;
    }

    private byte[] d(int p10, int p11, byte[] p12, int p13)
    {
        if (p12 == 0) {
            p12 = new byte[0];
        }
        int v1_6 = (p12.length + 13);
        if (v1_6 > 1023) {
            byte v11_9 = new StringBuilder();
            v11_9.append("DUML length too large: ");
            v11_9.append(v1_6);
            throw new IllegalArgumentException(v11_9.toString());
        } else {
            int v2_0 = this.a;
            this.a = (v2_0 + 1);
            int v3_2 = (65535 & v2_0);
            byte[] v4 = new byte[v1_6];
            v4[0] = 85;
            v4[1] = ((byte) (v1_6 & 255));
            v4[2] = ((byte) (((v1_6 >> 8) & 3) | 4));
            v4[3] = ((byte) a.e.f(v4, 0, int v6_1));
            v4[4] = 2;
            v4[5] = ((byte) (p13 & 255));
            v4[6] = ((byte) ((v3_2 >> 8) & 255));
            v4[7] = ((byte) (v2_0 & 255));
            v4[8] = 64;
            v4[9] = ((byte) (p10 & 255));
            v4[10] = ((byte) (p11 & 255));
            if (p12.length > 0) {
                System.arraycopy(p12, 0, v4, 11, p12.length);
            }
            int v10_9 = p12.length;
            byte v11_4 = (v10_9 + 11);
            int v12_2 = a.e.e(v4, 0, v11_4);
            v4[v11_4] = ((byte) (v12_2 & 255));
            v4[(v10_9 + 12)] = ((byte) ((v12_2 >> 8) & 255));
            return v4;
        }
    }

    private static int e(byte[] p5, int p6, int p7)
    {
        int v0 = 13970;
        int v2 = 0;
        while (v2 < p7) {
            v0 ^= (p5[(p6 + v2)] & 255);
            int v3_0 = 0;
            while (v3_0 < 8) {
                int v4_1 = (v0 & 1);
                v0 >>= 1;
                if (v4_1 != 0) {
                    v0 ^= 33800;
                }
                v3_0++;
            }
            v2++;
        }
        return (65535 & v0);
    }

    private static int f(byte[] p5, int p6, int p7)
    {
        int v0 = 119;
        int v2 = 0;
        while (v2 < p7) {
            v0 ^= (p5[(p6 + v2)] & 255);
            int v3_0 = 0;
            while (v3_0 < 8) {
                int v4_1 = (v0 & 1);
                v0 >>= 1;
                if (v4_1 != 0) {
                    v0 ^= 140;
                }
                v3_0++;
            }
            v2++;
        }
        return (v0 & 255);
    }

    private static byte[] g(byte[] p5)
    {
        byte[] v0_2 = new byte[(p5.length + 8)];
        v0_2[0] = 85;
        v0_2[1] = -52;
        v0_2[2] = 73;
        v0_2[3] = 87;
        v0_2[4] = ((byte) (p5.length & 255));
        v0_2[5] = ((byte) ((p5.length >> 8) & 255));
        v0_2[6] = 0;
        v0_2[7] = 0;
        System.arraycopy(p5, 0, v0_2, 8, p5.length);
        return v0_2;
    }

    public declared_synchronized byte[] a(int p2, byte[] p3)
    {
        return this.b(2, p2, p3);
    }

    public declared_synchronized byte[] b(int p2, int p3, byte[] p4)
    {
        return this.c(p2, p3, p4, 1);
    }

    public declared_synchronized byte[] c(int p1, int p2, byte[] p3, int p4)
    {
        return a.e.g(this.d(p1, p2, p3, p4));
    }
}
