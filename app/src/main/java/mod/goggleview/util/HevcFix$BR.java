package mod.goggleview.util;
final class HevcFix$BR {
    final int bits;
    final byte[] d;
    int pos;

    HevcFix$BR(byte[] p2, int p3)
    {
        this.d = p2;
        this.bits = (p3 * 8);
        return;
    }

    int se()
    {
        int v0_2;
        int v0_0 = this.ue();
        if ((v0_0 & 1) != 1) {
            v0_2 = (- (v0_0 >> 1));
        } else {
            v0_2 = ((v0_0 + 1) >> 1);
        }
        return v0_2;
    }

    void skip(int p2)
    {
        int v0 = 0;
        while (v0 < p2) {
            this.u1();
            v0++;
        }
        return;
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
        if (this.pos < this.bits) {
            int v0_2 = ((this.d[(this.pos >> 3)] >> (7 - (this.pos & 7))) & 1);
            this.pos = (this.pos + 1);
            return v0_2;
        } else {
            throw new IllegalStateException("eof");
        }
    }

    int ue()
    {
        int v1_0 = 0;
        long v0_3 = 0;
        while (this.u1() == 0) {
            v0_3++;
            if (v0_3 > 31) {
                throw new IllegalStateException("ue");
            }
        }
        if (v0_3 != 0) {
            v1_0 = ((int) (((long) this.u(v0_3)) + ((1 << v0_3) - 1)));
        }
        return v1_0;
    }
}
