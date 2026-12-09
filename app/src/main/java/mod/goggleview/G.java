package mod.goggleview;
public final class g implements java.lang.AutoCloseable {
    private final android.content.Context a;
    private final android.hardware.display.DisplayManager b;
    private final android.os.Handler c;
    private final mod.goggleview.g$c d;
    private final Runnable e;
    private final android.hardware.display.DisplayManager$DisplayListener f;
    private boolean g;
    private boolean h;
    private boolean i;
    private volatile boolean j;
    private mod.goggleview.g$d k;
    private android.view.Surface l;
    private String m;
    private int n;
    private int o;
    private boolean p;

    public g(android.content.Context p3, mod.goggleview.g$c p4)
    {
        this.c = new android.os.Handler(android.os.Looper.getMainLooper());
        this.e = new a.c(this);
        this.f = new mod.goggleview.g$a(this);
        this.n = 16;
        this.o = 9;
        this.a = p3;
        this.d = p4;
        this.b = ((android.hardware.display.DisplayManager) p3.getSystemService("display"));
        return;
    }

    public static synthetic void a(mod.goggleview.g p0, boolean p1)
    {
        p0.n(p1);
        return;
    }

    public static synthetic void b(mod.goggleview.g p0)
    {
        p0.x();
        return;
    }

    public static synthetic void c(mod.goggleview.g p0, mod.goggleview.g$d p1, android.view.Display p2, android.content.DialogInterface p3)
    {
        p0.p(p1, p2, p3);
        return;
    }

    public static synthetic void d(mod.goggleview.g p0)
    {
        p0.o();
        return;
    }

    static bridge synthetic boolean e(mod.goggleview.g p0)
    {
        return p0.i;
    }

    static bridge synthetic boolean f(mod.goggleview.g p0)
    {
        return p0.j;
    }

    static bridge synthetic mod.goggleview.g$d g(mod.goggleview.g p0)
    {
        return p0.k;
    }

    static bridge synthetic void h(mod.goggleview.g p0, String p1)
    {
        p0.q(p1);
        return;
    }

    static bridge synthetic void i(mod.goggleview.g p0, android.view.Surface p1, String p2)
    {
        p0.r(p1, p2);
        return;
    }

    static bridge synthetic void j(mod.goggleview.g p0)
    {
        p0.w();
        return;
    }

    private void k()
    {
        String v0_0 = this.k;
        this.k = 0;
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        this.r(0, "HDMI");
        return;
    }

    private android.view.Display l(int p7)
    {
        android.view.Display[] v0_1 = this.b.getDisplays("android.hardware.display.category.PRESENTATION");
        android.view.Display v2 = 0;
        int v3 = 0;
        while (v3 < v0_1.length) {
            android.view.Display v4 = v0_1[v3];
            if ((v4 != null) && (v4.isValid())) {
                if (v4.getDisplayId() != p7) {
                    if (v2 == null) {
                        v2 = v4;
                    }
                } else {
                    return v4;
                }
            }
            v3++;
        }
        return v2;
    }

    private synthetic void n(boolean p1)
    {
        this.t(p1);
        return;
    }

    private synthetic void o()
    {
        if (!this.i) {
            mod.goggleview.g$d v0_1 = this.k;
            if (v0_1 != null) {
                v0_1.d(this.n, this.o);
            }
        }
        return;
    }

    private synthetic void p(mod.goggleview.g$d p1, android.view.Display p2, android.content.DialogInterface p3)
    {
        if ((!this.i) && (this.k == p1)) {
            this.k = 0;
            this.r(0, p2.getName());
            this.w();
        }
        return;
    }

    private void q(String p2)
    {
        if ((p2 != null) && (!p2.equals(this.m))) {
            this.m = p2;
            mod.goggleview.g$c v0_2 = this.d;
            if (v0_2 != null) {
                v0_2.a(p2);
            }
        }
        return;
    }

    private void r(android.view.Surface p3, String p4)
    {
        if ((p3 == 0) || (!p3.isValid())) {
            p3 = 0;
        }
        if (this.l != p3) {
            this.l = p3;
            this.p = 0;
            mod.goggleview.g$d v1 = this.k;
            if (v1 != null) {
                v1.c(0);
            }
            mod.goggleview.g$c v0_0 = this.d;
            if (v0_0 != null) {
                v0_0.b(p3, p4);
            }
        }
        return;
    }

    private void w()
    {
        if (!this.i) {
            this.c.removeCallbacks(this.e);
            this.c.post(this.e);
            return;
        } else {
            return;
        }
    }

    private void x()
    {
        if (!this.i) {
            if (this.g) {
                String v0_1;
                String v0_6 = this.k;
                if (v0_6 != null) {
                    v0_1 = v0_6.getDisplay().getDisplayId();
                } else {
                    v0_1 = -1;
                }
                String v2_0;
                String v0_2 = this.l(v0_1);
                if (v0_2 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = 1;
                }
                this.j = v2_0;
                if (v0_2 != null) {
                    mod.goggleview.g$d v3_0 = this.k;
                    String v4_0 = "HDMI Ready";
                    if ((v3_0 == null) || (v3_0.getDisplay().getDisplayId() != v0_2.getDisplayId())) {
                        this.k();
                        mod.goggleview.g$d v3_4 = new mod.goggleview.g$d(this.a, v0_2, new mod.goggleview.g$b(this));
                        v3_4.d(this.n, this.o);
                        v3_4.c(0);
                        v3_4.setOnDismissListener(new mod.goggleview.f(this, v3_4, v0_2));
                        this.k = v3_4;
                        try {
                            v3_4.show();
                        } catch (android.view.WindowManager$InvalidDisplayException) {
                            if (this.k == v3_4) {
                                this.k = 0;
                            }
                            v3_4.dismiss();
                            this.j = 0;
                            this.r(0, "HDMI");
                            this.q("No HDMI");
                            return;
                        }
                        if (this.l != null) {
                            v4_0 = "HDMI On";
                        }
                        this.q(v4_0);
                        return;
                    } else {
                        if (this.l != null) {
                            v4_0 = "HDMI On";
                        }
                        this.q(v4_0);
                        return;
                    }
                } else {
                    this.k();
                    this.q("No HDMI");
                    return;
                }
            } else {
                this.j = 0;
                this.k();
                this.q("HDMI Off");
                return;
            }
        } else {
            return;
        }
    }

    public void close()
    {
        if (!this.i) {
            this.i = 1;
            this.g = 0;
            this.j = 0;
            this.c.removeCallbacks(this.e);
            if (this.h) {
                this.b.unregisterDisplayListener(this.f);
                this.h = 0;
            }
            this.k();
            this.r(0, "HDMI");
            return;
        } else {
            return;
        }
    }

    public boolean m()
    {
        if ((this.i) || (!this.j)) {
            return 0;
        } else {
            return 1;
        }
    }

    public void s(boolean p2)
    {
        if ((!this.i) && (this.g != p2)) {
            this.g = p2;
            this.w();
        }
        return;
    }

    public void t(boolean p3)
    {
        if (!this.i) {
            if (android.os.Looper.myLooper() == this.c.getLooper()) {
                this.p = p3;
                mod.goggleview.g$d v0_3 = this.k;
                if (v0_3 != null) {
                    v0_3.c(p3);
                }
            } else {
                this.c.post(new a.b(this, p3));
                return;
            }
        }
        return;
    }

    public void u(int p2, int p3)
    {
        if ((p2 > null) && ((p3 > null) && (!this.i))) {
            this.n = p2;
            this.o = p3;
            this.c.post(new a.d(this));
        }
        return;
    }

    public void v()
    {
        if ((!this.h) && (!this.i)) {
            this.h = 1;
            this.b.registerDisplayListener(this.f, this.c);
            this.w();
        }
        return;
    }
}
