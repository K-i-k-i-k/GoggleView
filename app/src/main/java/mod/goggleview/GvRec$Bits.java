package mod.goggleview;
final class GvRec$Bits {
    final byte[] d;
    int p;

    GvRec$Bits(byte[] p1)
    {
        this.d = p1;
        return;
    }

    int se()
    {
        int v1_0 = this.ue();
        int v0_1 = ((v1_0 + 1) >> 1);
        if ((v1_0 & 1) != 1) {
            v0_1 = (- v0_1);
        }
        return v0_1;
    }

    int u(int p4)
    {
        int v0 = 0;
        int v2_0 = 0;
        while (v0 < p4) {
            v0++;
            v2_0 = ((v2_0 << 1) | this.u1());
        }
        return v2_0;
    }

    int u1()
    {
        int v0_1 = (this.p >> 3);
        if (v0_1 < this.d.length) {
            int v0_3 = ((this.d[v0_1] >> (7 - (this.p & 7))) & 1);
            this.p = (this.p + 1);
            return v0_3;
        } else {
            throw new RuntimeException("eof");
        }
    }

    int ue()
    {
        int v1_0 = 0;
        long v0_3 = 0;
        while (this.u1() == 0) {
            v0_3++;
            if (v0_3 > 31) {
                throw new RuntimeException("ue");
            }
        }
        if (v0_3 != 0) {
            v1_0 = ((int) (((long) this.u(v0_3)) + ((1 << v0_3) - 1)));
        }
        return v1_0;
    }
}
