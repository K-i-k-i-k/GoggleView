package io.basco.djiaoa;
public final class H264Sps {
    public static final io.basco.djiaoa.H264Sps INSTANCE;

    static H264Sps()
    {
        io.basco.djiaoa.H264Sps.INSTANCE = new io.basco.djiaoa.H264Sps();
        return;
    }

    private H264Sps()
    {
        return;
    }

    private final void skipScalingList(io.basco.djiaoa.H264Sps$BitReader p4, int p5)
    {
        int v0_0 = 8;
        int v2 = 0;
        int v1_1 = 8;
        while (v2 < p5) {
            if (v0_0 != 0) {
                v0_0 = (((p4.se() + v1_1) + 256) % 256);
            }
            if (v0_0 != 0) {
                v1_1 = v0_0;
            }
            v2++;
        }
        return;
    }

    private final byte[] unescape(byte[] p6, int p7)
    {
        java.util.Collection v0_1 = new java.util.ArrayList((p6.length - p7));
        while(true) {
            int v2 = 0;
            if (p7 >= p6.length) {
                break;
            }
            byte v3_0 = p6[p7];
            if ((v2 < 2) || (v3_0 != 3)) {
                v0_1.add(Byte.valueOf(v3_0));
                if (v3_0 != 0) {
                    v2 = 0;
                } else {
                    v2++;
                }
                p7++;
                while (p7 < p6.length) {
                }
            } else {
                p7++;
            }
        }
        return kotlin.collections.CollectionsKt.toByteArray(((java.util.Collection) v0_1));
    }

    public final io.basco.djiaoa.H264Sps$Dim parse(byte[] p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "sps");
        if (p9.length >= 4) {
            int v1_0 = new io.basco.djiaoa.H264Sps$BitReader(this.unescape(p9, 1));
            int v9_1 = 8;
            try {
                int v3_1 = v1_0.u(8);
                v1_0.u(8);
                v1_0.u(8);
                v1_0.ue();
                int v4_1 = new int[13];
                v4_1 = {100, 110, 122, 244, 44, 83, 86, 118, 128, 138, 139, 134, 135};
                int v5_0 = 0;
            } catch (Throwable) {
                return 0;
            }
            if (kotlin.collections.ArraysKt.contains(v4_1, v3_1)) {
                int v3_3 = v1_0.ue();
                if (v3_3 == 3) {
                    v1_0.u(1);
                }
                v1_0.ue();
                v1_0.ue();
                v1_0.u(1);
                if (v1_0.u(1) == 1) {
                    if (v3_3 == 3) {
                        v9_1 = 12;
                    } else {
                    }
                    int v3_0 = 0;
                    while (v3_0 < v9_1) {
                        if (v1_0.u(1) == 1) {
                            int v6_1;
                            if (v3_0 >= 6) {
                                v6_1 = 64;
                            } else {
                                v6_1 = 16;
                            }
                            this.skipScalingList(v1_0, v6_1);
                        }
                        v3_0++;
                    }
                }
            }
            v1_0.ue();
            int v9_2 = v1_0.ue();
            if (v9_2 == 0) {
                v1_0.ue();
            } else {
                if (v9_2 == 1) {
                    v1_0.u(1);
                    v1_0.se();
                    v1_0.se();
                    int v9_3 = v1_0.ue();
                    int v3_4 = 0;
                    while (v3_4 < v9_3) {
                        v1_0.se();
                        v3_4++;
                    }
                } else {
                }
            }
            v1_0.ue();
            v1_0.u(1);
            int v9_5 = (v1_0.ue() + 1);
            int v3_6 = (v1_0.ue() + 1);
            int v6_3 = v1_0.u(1);
            if (v6_3 == 0) {
                v1_0.u(1);
            }
            int v7_2;
            int v1_2;
            io.basco.djiaoa.H264Sps$Dim v0_3;
            v1_0.u(1);
            if (v1_0.u(1) != 1) {
                v0_3 = 0;
                v1_2 = 0;
                v7_2 = 0;
            } else {
                v5_0 = v1_0.ue();
                v0_3 = v1_0.ue();
                v7_2 = v1_0.ue();
                v1_2 = v1_0.ue();
            }
            int v4_3 = (2 - v6_3);
            int v9_8 = ((v9_5 * 16) - ((v5_0 + v0_3) * 2));
            int v3_9 = (((v3_6 * 16) * v4_3) - ((v7_2 + v1_2) * (v4_3 * 2)));
            if (v9_8 <= 0) {
                return 0;
            } else {
                if (v3_9 > 0) {
                    return new io.basco.djiaoa.H264Sps$Dim(v9_8, v3_9);
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }
}
