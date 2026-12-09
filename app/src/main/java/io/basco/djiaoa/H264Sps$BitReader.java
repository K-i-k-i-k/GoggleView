package io.basco.djiaoa;
final class H264Sps$BitReader {
    private int bitPos;
    private int bytePos;
    private final byte[] data;

    public H264Sps$BitReader(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.data = p2;
        return;
    }

    private final int bit()
    {
        int v0_0 = this.bytePos;
        String v1_0 = this.data;
        if (v0_0 >= v1_0.length) {
            throw new IndexOutOfBoundsException("SPS bit overrun");
        } else {
            int v2_3 = this.bitPos;
            String v1_2 = ((v1_0[v0_0] >> (7 - v2_3)) & 1);
            int v2_0 = (v2_3 + 1);
            this.bitPos = v2_0;
            if (v2_0 == 8) {
                this.bitPos = 0;
                this.bytePos = (v0_0 + 1);
            }
            return v1_2;
        }
    }

    public final int se()
    {
        int v1_1;
        int v0_0 = this.ue();
        if ((v0_0 % 2) != 0) {
            v1_1 = 1;
        } else {
            v1_1 = -1;
        }
        return (v1_1 * ((v0_0 + 1) / 2));
    }

    public final int u(int p4)
    {
        int v0 = 0;
        int v1_0 = 0;
        while (v0 < p4) {
            v1_0 = ((v1_0 << 1) | this.bit());
            v0++;
        }
        return v1_0;
    }

    public final int ue()
    {
        int v0 = 0;
        int v1 = 0;
        while (this.bit() == 0) {
            v1++;
        }
        if (v1 != 0) {
            int v3_1 = 1;
            while (v0 < v1) {
                v3_1 = ((v3_1 << 1) | this.bit());
                v0++;
            }
            return (v3_1 - 1);
        } else {
            return 0;
        }
    }
}
