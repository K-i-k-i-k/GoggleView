package mod.goggleview;
abstract class l {

    private static boolean a(int p1)
    {
        if ((p1 == 44) || ((p1 == 83) || ((p1 == 86) || ((p1 == 100) || ((p1 == 110) || ((p1 == 118) || ((p1 == 122) || ((p1 == 128) || ((p1 == 244) || ((p1 == 134) || ((p1 == 135) || ((p1 == 138) || (p1 == 139))))))))))))) {
            return 1;
        } else {
            return 0;
        }
    }

    static mod.goggleview.l$b b(byte[] p20)
    {
        try {
            if ((p20 != 0) && (p20.length != 0)) {
                int v2_4 = mod.goggleview.l.d(p20);
                mod.goggleview.l$b v3_0 = 0;
                if (v2_4 < 0) {
                    v2_4 = 0;
                }
                if ((v2_4 < p20.length) && ((p20[v2_4] & 31) == 7)) {
                    int v7;
                    long v5_9;
                    long v4_2 = 1;
                    int v2_2 = new mod.goggleview.l$a(mod.goggleview.l.e(p20, (v2_4 + 1)));
                    int v0_3 = 8;
                    long v5_7 = v2_2.b(8);
                    v2_2.e(8);
                    v2_2.e(8);
                    v2_2.d();
                    if (!mod.goggleview.l.a(v5_7)) {
                        v7 = 0;
                        v5_9 = 1;
                    } else {
                        v5_9 = v2_2.d();
                        if (v5_9 >= 0) {
                            if (v5_9 <= 3) {
                                if (v5_9 != 3) {
                                    v7 = 0;
                                } else {
                                    v7 = v2_2.a();
                                }
                                v2_2.d();
                                v2_2.d();
                                v2_2.e(1);
                                if (!v2_2.a()) {
                                    v2_2.d();
                                    int v0_4 = v2_2.d();
                                    int v8_0 = 2;
                                    if (v0_4 != 0) {
                                        if (v0_4 != 1) {
                                            if (v0_4 != 2) {
                                                return 0;
                                            }
                                        } else {
                                            v2_2.e(1);
                                            v2_2.c();
                                            v2_2.c();
                                            int v0_5 = v2_2.d();
                                            if (v0_5 <= 256) {
                                                int v9_4 = 0;
                                                while (v9_4 < v0_5) {
                                                    v2_2.c();
                                                    v9_4++;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        }
                                    } else {
                                        v2_2.d();
                                    }
                                    v2_2.d();
                                    v2_2.e(1);
                                    int v0_6 = v2_2.d();
                                    int v9_5 = v2_2.d();
                                    boolean v10 = v2_2.a();
                                    if (!v10) {
                                        v2_2.e(1);
                                    }
                                    int v2_5;
                                    int v11_2;
                                    int v13_1;
                                    int v12;
                                    v2_2.e(1);
                                    if (!v2_2.a()) {
                                        v2_5 = 0;
                                        v11_2 = 0;
                                        v12 = 0;
                                        v13_1 = 0;
                                    } else {
                                        v11_2 = v2_2.d();
                                        v12 = v2_2.d();
                                        v13_1 = v2_2.d();
                                        v2_5 = v2_2.d();
                                    }
                                    long v16 = 1;
                                    int v0_1 = 0;
                                    if (!v10) {
                                        v16 = 2;
                                    }
                                    if (v7 == 0) {
                                        v3_0 = v5_9;
                                    }
                                    if (v3_0 != null) {
                                        long v5_0;
                                        if (v3_0 != 3) {
                                            v5_0 = 2;
                                        } else {
                                            v5_0 = 1;
                                        }
                                        mod.goggleview.l$b v3_1;
                                        if (v3_0 != 1) {
                                            v3_1 = 1;
                                        } else {
                                            v3_1 = 2;
                                        }
                                        if (!v10) {
                                            v4_2 = 2;
                                        }
                                        v8_0 = (v3_1 * v4_2);
                                        v4_2 = v5_0;
                                    } else {
                                        if (v10) {
                                            v8_0 = 1;
                                        }
                                    }
                                    long v14_2 = (((((long) v0_6) + 1) * 16) - (((long) (v11_2 + v12)) * ((long) v4_2)));
                                    int v1_5 = ((((((long) v9_5) + 1) * v16) * 16) - (((long) (v13_1 + v2_5)) * ((long) v8_0)));
                                    if ((v14_2 > 0) && ((v1_5 > 0) && ((v14_2 <= 16384) && (v1_5 <= 16384)))) {
                                        return new mod.goggleview.l$b(((int) v14_2), ((int) v1_5));
                                    }
                                } else {
                                    if (v5_9 == 3) {
                                        v0_3 = 12;
                                    }
                                    int v8_1 = 0;
                                    while (v8_1 < v0_3) {
                                        if (v2_2.a()) {
                                            int v9_2;
                                            if (v8_1 >= 6) {
                                                v9_2 = 64;
                                            } else {
                                                v9_2 = 16;
                                            }
                                            mod.goggleview.l.c(v2_2, v9_2);
                                        }
                                        v8_1++;
                                    }
                                }
                            } else {
                            }
                        }
                        return 0;
                    }
                } else {
                    v0_1 = 0;
                }
            } else {
                v0_1 = 0;
            }
        } catch (IllegalArgumentException) {
        }
        return v0_1;
    }

    private static void c(mod.goggleview.l$a p3, int p4)
    {
        int v0_0 = 8;
        int v2 = 0;
        int v1_1 = 8;
        while (v2 < p4) {
            if (v0_0 != 0) {
                v0_0 = (((p3.c() + v1_1) + 256) & 255);
            }
            if (v0_0 != 0) {
                v1_1 = v0_0;
            }
            v2++;
        }
        return;
    }

    private static int d(byte[] p6)
    {
        if ((p6.length < 4) || ((p6[0] != 0) || ((p6[1] != 0) || ((p6[2] != 0) || (p6[3] != 1))))) {
            if ((p6.length < 3) || ((p6[0] != 0) || ((p6[1] != 0) || (p6[2] != 1)))) {
                return -1;
            } else {
                return 3;
            }
        } else {
            return 4;
        }
    }

    private static byte[] e(byte[] p8, int p9)
    {
        if ((p9 < 0) || (p9 > p8.length)) {
            throw new IllegalArgumentException("Invalid SPS offset");
        } else {
            byte[] v0_3 = new byte[(p8.length - p9)];
            int v2_0 = 0;
            int v3_0 = 0;
            while (p9 < p8.length) {
                IllegalArgumentException v4_1 = p8[p9];
                int v5 = (v4_1 & 255);
                if ((v3_0 != 2) || (v5 != 3)) {
                    int v2_1;
                    int v7_1 = (v2_0 + 1);
                    v0_3[v2_0] = v4_1;
                    if (v5 != 0) {
                        v2_1 = 0;
                    } else {
                        v2_1 = Math.min((v3_0 + 1), 2);
                    }
                    v3_0 = v2_1;
                    v2_0 = v7_1;
                } else {
                    v3_0 = 0;
                }
                p9++;
            }
            return java.util.Arrays.copyOf(v0_3, v2_0);
        }
    }
}
