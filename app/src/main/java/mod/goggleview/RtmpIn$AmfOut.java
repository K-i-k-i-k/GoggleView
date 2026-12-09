package mod.goggleview;
final class RtmpIn$AmfOut {
    final java.io.ByteArrayOutputStream o;

    private RtmpIn$AmfOut()
    {
        this.o = new java.io.ByteArrayOutputStream();
        return;
    }

    synthetic RtmpIn$AmfOut(mod.goggleview.RtmpIn$1 p1)
    {
        return;
    }

    byte[] bytes()
    {
        return this.o.toByteArray();
    }

    mod.goggleview.RtmpIn$AmfOut nul()
    {
        this.o.write(5);
        return this;
    }

    mod.goggleview.RtmpIn$AmfOut num(double p8)
    {
        this.o.write(0);
        long vtmp1 = Double.doubleToLongBits(p8);
        int v0_1 = 56;
        while (v0_1 >= 0) {
            this.o.write(((int) (vtmp1 >> v0_1)));
            v0_1 -= 8;
        }
        return this;
    }

    varargs mod.goggleview.RtmpIn$AmfOut obj(Object[] p7)
    {
        this.o.write(3);
        int v1_2 = 0;
        while (v1_2 < p7.length) {
            int v0_4 = ((String) p7[v1_2]).getBytes(java.nio.charset.Charset.forName("UTF-8"));
            this.o.write((v0_4.length >> 8));
            this.o.write(v0_4.length);
            this.o.write(v0_4, 0, v0_4.length);
            int v0_6 = p7[(v1_2 + 1)];
            if (!(v0_6 instanceof String)) {
                this.num(((Number) v0_6).doubleValue());
            } else {
                this.str(((String) v0_6));
            }
            v1_2 += 2;
        }
        this.o.write(0);
        this.o.write(0);
        this.o.write(9);
        return this;
    }

    mod.goggleview.RtmpIn$AmfOut str(String p5)
    {
        byte[] v0_2 = p5.getBytes(java.nio.charset.Charset.forName("UTF-8"));
        this.o.write(2);
        this.o.write((v0_2.length >> 8));
        this.o.write(v0_2.length);
        this.o.write(v0_2, 0, v0_2.length);
        return this;
    }
}
