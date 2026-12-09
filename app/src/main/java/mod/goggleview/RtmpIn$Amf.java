package mod.goggleview;
final class RtmpIn$Amf {
    final byte[] d;
    int p;

    RtmpIn$Amf(byte[] p1, int p2)
    {
        this.d = p1;
        this.p = p2;
        return;
    }

    boolean more()
    {
        int v0_1;
        if (this.p >= this.d.length) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    Object read()
    {
        int v0_2;
        int v0_3 = 0;
        long v2_1 = this.u8();
        switch (v2_1) {
            case 0:
                long v2_2 = 0;
                while (v0_3 < 8) {
                    v2_2 = ((v2_2 << 8) | ((long) this.u8()));
                    v0_3++;
                }
                v0_2 = Double.valueOf(Double.longBitsToDouble(v2_2));
                break;
            case 1:
                if (this.u8() != 0) {
                    v0_3 = 1;
                }
                v0_2 = Boolean.valueOf(v0_3);
                break;
            case 2:
                v0_2 = this.str(this.u16());
                break;
            case 3:
                v0_2 = this.readObject();
                break;
            case 4:
            case 7:
            case 9:
            default:
                throw new IllegalStateException(new StringBuilder().append("amf type ").append(v2_1).toString());
                break;
            case 5:
            case 6:
            case 13:
                v0_2 = 0;
                break;
            case 8:
                this.u32();
                v0_2 = this.readObject();
                break;
            case 10:
                long v2_0 = this.u32();
                int v1_2 = new java.util.ArrayList();
                while (v0_3 < v2_0) {
                    v1_2.add(this.read());
                    v0_3++;
                }
                v0_2 = v1_2;
                break;
            case 11:
                this.p = (this.p + 10);
                v0_2 = 0;
                break;
            case 12:
                v0_2 = this.str(this.u32());
                break;
        }
        return v0_2;
    }

    java.util.Map readObject()
    {
        IllegalStateException v0_1 = new java.util.LinkedHashMap();
        while(true) {
            String v1_2 = this.u16();
            if (v1_2 == null) {
                break;
            }
            v0_1.put(this.str(v1_2), this.read());
        }
        if (this.u8() != 9) {
            throw new IllegalStateException("bad amf object");
        } else {
            return v0_1;
        }
    }

    String str(int p5)
    {
        String v0_1 = new String(this.d, this.p, p5, java.nio.charset.Charset.forName("UTF-8"));
        this.p = (this.p + p5);
        return v0_1;
    }

    int u16()
    {
        int v0_1 = (((this.d[this.p] & 255) << 8) | (this.d[(this.p + 1)] & 255));
        this.p = (this.p + 2);
        return v0_1;
    }

    int u32()
    {
        int v0_4 = (((((this.d[this.p] & 255) << 24) | ((this.d[(this.p + 1)] & 255) << 16)) | ((this.d[(this.p + 2)] & 255) << 8)) | (this.d[(this.p + 3)] & 255));
        this.p = (this.p + 4);
        return v0_4;
    }

    int u8()
    {
        int v0_0 = this.d;
        int v1 = this.p;
        this.p = (v1 + 1);
        return (v0_0[v1] & 255);
    }
}
