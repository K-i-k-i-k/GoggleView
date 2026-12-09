package mod.goggleview.util;
final class HevcFix$BW {
    byte[] b;
    int pos;

    private HevcFix$BW()
    {
        byte[] v0_1 = new byte[65536];
        this.b = v0_1;
        return;
    }

    synthetic HevcFix$BW(mod.goggleview.util.HevcFix$1 p1)
    {
        return;
    }

    void align()
    {
        while ((this.pos & 7) != 0) {
            this.put(0);
        }
        return;
    }

    void bytes(byte[] p5, int p6, int p7)
    {
        this.align();
        int v0_2 = (this.pos >> 3);
        if ((v0_2 + p7) > this.b.length) {
            this.b = java.util.Arrays.copyOf(this.b, Math.max((this.b.length * 2), (v0_2 + p7)));
        }
        System.arraycopy(p5, p6, this.b, v0_2, p7);
        this.pos = (this.pos + (p7 * 8));
        return;
    }

    void put(int p6)
    {
        if ((this.pos >> 3) >= this.b.length) {
            this.b = java.util.Arrays.copyOf(this.b, (this.b.length * 2));
        }
        if (p6 != 0) {
            int v0_3 = this.b;
            int v1_1 = (this.pos >> 3);
            v0_3[v1_1] = ((byte) (v0_3[v1_1] | ((byte) (128 >> (this.pos & 7)))));
        }
        this.pos = (this.pos + 1);
        return;
    }
}
