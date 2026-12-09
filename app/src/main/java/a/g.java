package a;
public final class g {
    private static final a.g i;
    private final Integer a;
    private final Integer b;
    private final Integer c;
    private final Integer d;
    private final Integer e;
    private final Integer f;
    private final Integer g;
    private final Integer h;

    static g()
    {
        a.g.i = new a.g(0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    private g(Integer p1, Integer p2, Integer p3, Integer p4, Integer p5, Integer p6, Integer p7, Integer p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    private a.g a(a.g p2)
    {
        if (!this.equals(p2)) {
            return p2;
        } else {
            return this;
        }
    }

    public static a.g b()
    {
        return a.g.i;
    }

    private static Integer c(byte[] p4, int p5, int p6)
    {
        int v6_2 = ((p6 + p5) - 1);
        Integer v1 = 0;
        while (v6_2 >= p5) {
            int v2 = a.g.q(p4, v6_2);
            if (v2 != 4) {
                if ((v2 == 0) || (v2 == 1)) {
                    v1 = Integer.valueOf(v2);
                }
                v6_2--;
            } else {
                return Integer.valueOf(4);
            }
        }
        return v1;
    }

    private static Integer d(int p1)
    {
        if ((p1 != 0) && ((p1 != 1) && (p1 != 4))) {
            return 0;
        } else {
            return Integer.valueOf(p1);
        }
    }

    private static Integer e(Integer p0, Integer p1)
    {
        if (p0 == null) {
            return p1;
        } else {
            return p0;
        }
    }

    private static Integer f(int p0, int p1, Integer p2)
    {
        if (p0 <= null) {
            if (p1 <= 0) {
                return p2;
            } else {
                return Integer.valueOf(p1);
            }
        } else {
            return Integer.valueOf(p0);
        }
    }

    private static Integer g(Integer p2)
    {
        if (p2 != null) {
            Integer v2_7 = p2.intValue();
            if (v2_7 == 3) {
                return Integer.valueOf(30);
            } else {
                if (v2_7 == 10) {
                    return Integer.valueOf(100);
                } else {
                    if (v2_7 == 5) {
                        return Integer.valueOf(50);
                    } else {
                        if (v2_7 == 6) {
                            return Integer.valueOf(60);
                        } else {
                            if (v2_7 == 7) {
                                return Integer.valueOf(120);
                            } else {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            return 0;
        }
    }

    private static boolean h(byte[] p0, int p1, int p2, int p3)
    {
        if ((p0 == 0) || ((p1 < 0) || ((p2 < p3) || ((p1 > p0.length) || ((p1 + p2) > p0.length))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean i()
    {
        return a.g.j(this.e);
    }

    private static boolean j(Integer p2)
    {
        if ((p2 == 0) || ((p2.intValue() != 0) && (p2.intValue() != 1))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static boolean k(int p0, int p1)
    {
        if ((a.g$a.b(Integer.valueOf(p0)) == null) || (a.g.g(Integer.valueOf(p1)) == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static Integer l(int p0)
    {
        switch (p0) {
            case 1:
                return Integer.valueOf(25);
            case 2:
                return Integer.valueOf(50);
            case 3:
                return Integer.valueOf(100);
            case 4:
                return Integer.valueOf(200);
            case 5:
                return Integer.valueOf(400);
            case 6:
                return Integer.valueOf(800);
            case 7:
                return Integer.valueOf(1600);
            case 8:
                return Integer.valueOf(3200);
            case 9:
                return Integer.valueOf(6400);
            case 10:
                return Integer.valueOf(12800);
            case 11:
                return Integer.valueOf(25600);
            default:
                return 0;
        }
    }

    private static Integer n(int p0)
    {
        int v0_1 = a.g.r(p0);
        if (v0_1 <= 0) {
            return 0;
        } else {
            return Integer.valueOf(v0_1);
        }
    }

    private static int o(byte[] p1, int p2)
    {
        return (((p1[(p2 + 1)] & 255) << 8) | (p1[p2] & 255));
    }

    private static long p(byte[] p7, int p8)
    {
        return (((((long) p7[(p8 + 3)]) & 255) << 24) | (((((long) p7[p8]) & 255) | ((((long) p7[(p8 + 1)]) & 255) << 8)) | ((((long) p7[(p8 + 2)]) & 255) << 16)));
    }

    private static int q(byte[] p0, int p1)
    {
        return (p0[p1] & 255);
    }

    private static int r(int p1)
    {
        if ((32768 & p1) != 0) {
            return (p1 & 32767);
        } else {
            return 0;
        }
    }

    private static Integer t(byte[] p5, int p6, int p7)
    {
        if ((p7 < 5) || ((a.g.q(p5, p6) != 0) || (a.g.q(p5, (p6 + 1)) != 1))) {
            if ((p7 < 5) || ((a.g.q(p5, p6) != 0) || ((a.g.q(p5, (p6 + 3)) != 0) || (a.g.q(p5, (p6 + 4)) != 0)))) {
                if ((p7 < 4) || (a.g.q(p5, p6) != 1)) {
                    if (p7 < 2) {
                        return 0;
                    } else {
                        return a.g.n(a.g.o(p5, ((p6 + p7) - 2)));
                    }
                } else {
                    return a.g.n(a.g.o(p5, (p6 + 1)));
                }
            } else {
                return a.g.n(a.g.o(p5, (p6 + 1)));
            }
        } else {
            return a.g.n(a.g.o(p5, (p6 + 2)));
        }
    }

    public a.g A(byte[] p11, int p12, int p13)
    {
        if (a.g.h(p11, p12, p13, 2)) {
            Integer v13_1;
            Integer v0_2;
            if (p13 < 3) {
                v13_1 = 0;
                v0_2 = 0;
            } else {
                Integer v13_3 = a.g.q(p11, (p12 + 1));
                Integer v0_1 = a.g.q(p11, (p12 + 2));
                if (!a.g.k(v13_3, v0_1)) {
                } else {
                    v13_1 = Integer.valueOf(v13_3);
                    v0_2 = Integer.valueOf(v0_1);
                }
            }
            if (v13_1 == null) {
                a.g v1_1 = a.g.q(p11, p12);
                a.g v11_1 = a.g.q(p11, (p12 + 1));
                if (a.g.k(v1_1, v11_1)) {
                    v13_1 = Integer.valueOf(v1_1);
                    v0_2 = Integer.valueOf(v11_1);
                }
            }
            Integer v4 = v13_1;
            if (v4 != null) {
                return this.a(new a.g(this.a, this.b, v4, v0_2, this.e, this.f, this.g, this.h));
            }
        }
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof a.g)) {
                if ((!java.util.Objects.equals(this.a, ((a.g) p5).a)) || ((!java.util.Objects.equals(this.b, ((a.g) p5).b)) || ((!java.util.Objects.equals(this.c, ((a.g) p5).c)) || ((!java.util.Objects.equals(this.d, ((a.g) p5).d)) || ((!java.util.Objects.equals(this.e, ((a.g) p5).e)) || ((!java.util.Objects.equals(this.f, ((a.g) p5).f)) || ((!java.util.Objects.equals(this.g, ((a.g) p5).g)) || (!java.util.Objects.equals(this.h, ((a.g) p5).h))))))))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        Integer v2 = this.c;
        Integer v4 = this.e;
        Integer v6 = this.g;
        return java.util.Objects.hash(new Object[] {this.a, this.h}));
    }

    public String m()
    {
        String v0_0 = this.f;
        if ((v0_0 == null) || (v0_0.intValue() != 0)) {
            String v0_12 = this.g;
            if ((v0_12 == null) || (v0_12.intValue() <= 0)) {
                return "ISO: --";
            } else {
                String v0_3 = new StringBuilder();
                v0_3.append("ISO: ");
                v0_3.append(this.g);
                return v0_3.toString();
            }
        } else {
            String v0_5 = this.g;
            if ((v0_5 == null) || (v0_5.intValue() <= 0)) {
                return "ISO: Auto";
            } else {
                String v0_9 = new StringBuilder();
                v0_9.append("ISO: Auto (");
                v0_9.append(this.g);
                v0_9.append(")");
                return v0_9.toString();
            }
        }
    }

    public String s()
    {
        String v0_3 = a.g$a.b(this.c);
        StringBuilder v1_3 = a.g.g(this.d);
        if (v0_3 != null) {
            String v2_4 = new StringBuilder();
            v2_4.append(v0_3.b);
            v2_4.append("x");
            v2_4.append(v0_3.c);
            String v0_2 = v2_4.toString();
            if (v1_3 != null) {
                String v2_1 = new StringBuilder();
                v2_1.append(v0_2);
                v2_1.append(" ");
                v2_1.append(v1_3);
                v2_1.append("fps");
                v0_2 = v2_1.toString();
            }
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("Resolution: ");
            v1_1.append(v0_2);
            return v1_1.toString();
        } else {
            return "Resolution: --";
        }
    }

    public String u()
    {
        if (!this.i()) {
            String v0_9 = this.h;
            if ((v0_9 == null) || (v0_9.intValue() <= 0)) {
                return "Shutter: --";
            } else {
                String v0_2 = new StringBuilder();
                v0_2.append("Shutter: 1/");
                v0_2.append(this.h);
                return v0_2.toString();
            }
        } else {
            String v0_4 = this.h;
            if ((v0_4 == null) || (v0_4.intValue() <= 0)) {
                return "Shutter: Auto";
            } else {
                String v0_8 = new StringBuilder();
                v0_8.append("Shutter: Auto (1/");
                v0_8.append(this.h);
                v0_8.append(")");
                return v0_8.toString();
            }
        }
    }

    public a.g v(byte[] p12, int p13, int p14)
    {
        if (a.g.h(p12, p13, p14, 91)) {
            Integer v10 = a.g.f(a.g.q(p12, (p13 + 40)), a.g.r(a.g.o(p12, (p13 + 2))), this.h);
            int v14_2 = a.g.q(p12, (p13 + 5));
            int v0_3 = a.g.o(p12, (p13 + 43));
            if ((v0_3 <= 0) || (v0_3 >= 2147483647)) {
                v0_3 = a.g.e(a.g.l(v14_2), this.g).intValue();
            }
            Integer v9 = Integer.valueOf(v0_3);
            int v0_7 = a.g.q(p12, (p13 + 13));
            Integer v1_3 = (p13 + 14);
            a.g v2_0 = a.g.q(p12, v1_3);
            if (!a.g.k(v0_7, v2_0)) {
                v0_7 = a.g.q(p12, v1_3);
                v2_0 = a.g.q(p12, (p13 + 15));
            }
            Integer v1_5 = this.c;
            Integer v3_1 = this.d;
            if (a.g.k(v0_7, v2_0)) {
                v1_5 = Integer.valueOf(v0_7);
                v3_1 = Integer.valueOf(v2_0);
            }
            Integer v7;
            Integer v5 = v1_5;
            Integer v6 = v3_1;
            Integer vtmp21 = a.g.d(a.g.q(p12, (p13 + 20)));
            Integer v13_2 = this.e;
            if (v13_2 != null) {
                v7 = v13_2;
            } else {
                v7 = vtmp21;
            }
            return this.a(new a.g(this.a, this.b, v5, v6, v7, Integer.valueOf(v14_2), v9, v10));
        } else {
            return this;
        }
    }

    public a.g w(byte[] p10, int p11, int p12)
    {
        if (a.g.h(p10, p11, p12, 37)) {
            return this.a(new a.g(Integer.valueOf(((int) ((a.g.p(p10, p11) & 192) >> 6))), Integer.valueOf(a.g.q(p10, (p11 + 4))), this.c, this.d, this.e, this.f, this.g, this.h));
        } else {
            return this;
        }
    }

    public a.g x(byte[] p11, int p12, int p13)
    {
        if (a.g.h(p11, p12, p13, 1)) {
            Integer v6 = a.g.c(p11, p12, p13);
            if (v6 != null) {
                return this.a(new a.g(this.a, this.b, this.c, this.d, v6, this.f, this.g, this.h));
            }
        }
        return this;
    }

    public a.g y(byte[] p10, int p11, int p12)
    {
        if (a.g.h(p10, p11, p12, 1)) {
            a.g v10_2 = a.g.q(p10, ((p11 + p12) - 1));
            return this.a(new a.g(this.a, this.b, this.c, this.d, this.e, Integer.valueOf(v10_2), a.g.e(a.g.l(v10_2), this.g), this.h));
        } else {
            return this;
        }
    }

    public a.g z(byte[] p10, int p11, int p12)
    {
        if (a.g.h(p10, p11, p12, 1)) {
            return this.a(new a.g(this.a, this.b, this.c, this.d, this.e, this.f, this.g, a.g.e(a.g.t(p10, p11, p12), this.h)));
        } else {
            return this;
        }
    }
}
