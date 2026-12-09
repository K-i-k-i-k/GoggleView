package mod.goggleview;
public final class MainActivity extends android.app.Activity {
    private android.widget.TextView A;
    private android.widget.TextView B;
    private android.widget.TextView C;
    private android.widget.TextView D;
    private android.widget.TextView E;
    private android.widget.TextView F;
    private android.widget.TextView G;
    private android.widget.TextView H;
    private android.widget.TextView I;
    private android.widget.LinearLayout J;
    private String K;
    private String L;
    private String M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private int R;
    private int S;
    private double T;
    private a.g U;
    private long V;
    private volatile boolean W;
    private final mod.goggleview.h$a X;
    private final android.content.BroadcastReceiver Y;
    private android.hardware.usb.UsbManager a;
    private mod.goggleview.K b;
    private long bk;
    private long brAt;
    private long brBytes;
    private mod.goggleview.I c;
    private long camAt;
    private volatile String camTxt;
    private mod.goggleview.j d;
    private mod.goggleview.m e;
    private mod.goggleview.m f;
    private mod.goggleview.g g;
    private final mod.goggleview.h h;
    private final mod.goggleview.a i;
    private final android.os.Handler j;
    private final Runnable k;
    private final Runnable l;
    private final mod.goggleview.c m;
    private final mod.goggleview.c n;
    private final mod.goggleview.J o;
    private final mod.goggleview.b p;
    private a.a q;
    private android.widget.FrameLayout r;
    private volatile long rtmpAt;
    private volatile boolean rtmpLive;
    private volatile android.view.Surface s;
    private volatile android.view.Surface t;
    private volatile android.view.Surface u;
    private volatile android.view.Surface v;
    private android.widget.TextView w;
    private boolean wifiSrc;
    private android.widget.TextView x;
    private android.widget.TextView y;
    private android.widget.TextView z;

    public MainActivity()
    {
        this.h = new mod.goggleview.h();
        this.i = new mod.goggleview.a();
        this.j = new android.os.Handler(android.os.Looper.getMainLooper());
        this.k = new a.s(this);
        this.l = new a.t(this);
        this.m = new mod.goggleview.c();
        this.n = new mod.goggleview.c();
        this.o = new mod.goggleview.J(30000);
        this.p = new mod.goggleview.b();
        this.L = "FPS: --";
        this.M = "";
        this.U = a.g.b();
        this.X = new mod.goggleview.MainActivity$a(this);
        this.Y = new mod.goggleview.MainActivity$b(this);
        return;
    }

    static bridge synthetic a.a A(mod.goggleview.MainActivity p0)
    {
        return p0.q;
    }

    private void A0(android.hardware.usb.UsbAccessory p3)
    {
        if (p3 != null) {
            this.o.b(mod.goggleview.MainActivity.l0(p3));
            if (this.L0(p3)) {
                this.V = android.os.SystemClock.elapsedRealtime();
                this.N = 0;
                this.K = 0;
                this.M1();
                this.h.o();
                this.c.close();
                this.N1();
                this.z1();
                this.E0("Disconnected");
                this.D1(2500);
                return;
            } else {
                if (!this.F0()) {
                    this.D1(0);
                }
            }
        }
        return;
    }

    private void A1()
    {
        this.h1();
        this.i.f();
        mod.goggleview.m v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.D();
        }
        mod.goggleview.m v0_2 = this.f;
        if (v0_2 != null) {
            v0_2.D();
        }
        return;
    }

    static bridge synthetic boolean B(mod.goggleview.MainActivity p0)
    {
        return p0.P;
    }

    private void B0(android.hardware.usb.UsbDevice p3)
    {
        if (p3 != null) {
            this.o.b(mod.goggleview.MainActivity.s0(p3));
            if (this.M0(p3)) {
                this.V = android.os.SystemClock.elapsedRealtime();
                this.K = 0;
                this.b.close();
                this.N1();
                this.z1();
                this.E0("Disconnected");
                this.D1(2500);
                return;
            } else {
                if (!this.F0()) {
                    this.D1(0);
                }
            }
        }
        return;
    }

    private void B1(Runnable p3)
    {
        if ((p3 != null) && (!this.W)) {
            a.n v0_2 = new a.n(this, p3);
            if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
                this.j.post(v0_2);
            } else {
                v0_2.run();
                return;
            }
        }
        return;
    }

    static bridge synthetic mod.goggleview.I C(mod.goggleview.MainActivity p0)
    {
        return p0.c;
    }

    private boolean C0(android.content.Intent p7)
    {
        if (p7 != null) {
            if (!"android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(p7.getAction())) {
                if ("android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(p7.getAction())) {
                    android.hardware.usb.UsbAccessory v7_1 = this.r1(p7);
                    if (mod.goggleview.k.n(v7_1)) {
                        this.V = 0;
                        this.x1(v7_1);
                        return 1;
                    }
                }
            } else {
                android.hardware.usb.UsbAccessory v7_2 = this.s1(p7);
                if ((mod.goggleview.k.p(v7_2)) && (mod.goggleview.k.j(v7_2))) {
                    this.V = 0;
                    this.y1(v7_2);
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private static String C1(String p0)
    {
        if (p0 == null) {
            p0 = "";
        }
        return p0;
    }

    static bridge synthetic mod.goggleview.K D(mod.goggleview.MainActivity p0)
    {
        return p0.b;
    }

    private void D0(android.content.Intent p9)
    {
        long v2_1;
        android.hardware.usb.UsbDevice v0 = this.s1(p9);
        android.hardware.usb.UsbAccessory v1 = this.r1(p9);
        if (v0 == null) {
            v2_1 = mod.goggleview.MainActivity.l0(v1);
        } else {
            v2_1 = mod.goggleview.MainActivity.s0(v0);
        }
        boolean v9_1 = p9.getBooleanExtra("permission", 0);
        long v3_0 = android.os.SystemClock.elapsedRealtime();
        if (v2_1 != 0) {
            if (this.o.c(v2_1, v9_1, v3_0)) {
                if (v9_1) {
                    if ((v0 == null) || ((!this.K0(v0)) || ((!mod.goggleview.k.p(v0)) || (!mod.goggleview.k.j(v0))))) {
                        if ((v1 == null) || ((!this.J0(v1)) || (!mod.goggleview.k.n(v1)))) {
                            this.D1(0);
                            return;
                        } else {
                            this.m1(v1);
                            return;
                        }
                    } else {
                        this.n1(v0);
                        return;
                    }
                } else {
                    this.F1("USB Access Needed");
                    long v2_0 = this.o.e(v2_1, v3_0);
                    if (((v0 != null) && (this.K0(v0))) || ((v1 != null) && (this.J0(v1)))) {
                        this.D1(v2_0);
                    }
                }
            }
            return;
        } else {
            this.o.d();
            this.D1(0);
            return;
        }
    }

    private void D1(long p5)
    {
        if (!this.W) {
            this.j.removeCallbacks(this.k);
            this.j.postDelayed(this.k, Math.max(0, p5));
            return;
        } else {
            return;
        }
    }

    static bridge synthetic void E(mod.goggleview.MainActivity p0, boolean p1)
    {
        p0.N = p1;
        return;
    }

    private void E0(String p3)
    {
        this.P = 0;
        this.T = 0;
        this.h1();
        this.F1(p3);
        return;
    }

    private void E1(android.widget.TextView p2, String p3)
    {
        if ((p2 != null) && ((p3 != null) && (!p3.contentEquals(p2.getText())))) {
            p2.setText(p3);
        }
        return;
    }

    static bridge synthetic void F(mod.goggleview.MainActivity p0, android.view.Surface p1)
    {
        p0.t = p1;
        return;
    }

    private boolean F0()
    {
        int v0_0 = this.c;
        if ((v0_0 == 0) || (!v0_0.isOpen())) {
            int v0_4 = this.b;
            if ((v0_4 == 0) || (!v0_4.isOpen())) {
                return 0;
            }
        }
        return 1;
    }

    private void F1(String p2)
    {
        if (p2 != null) {
            this.p.c(p2);
            this.R1();
            return;
        } else {
            return;
        }
    }

    static bridge synthetic void G(mod.goggleview.MainActivity p0, String p1)
    {
        p0.K = p1;
        return;
    }

    private String G0()
    {
        return this.p.a();
    }

    private static boolean G1(String p2)
    {
        if ((p2) && (!p2.startsWith("Control "))) {
            boolean v2_3 = p2.toLowerCase(java.util.Locale.US);
            if ((!v2_3.contains("liveview frames")) && ((!v2_3.contains("waiting")) && ((!v2_3.contains("timeout")) && ((!v2_3.contains("stream ended")) && ((!v2_3.contains("detached")) && ((!v2_3.contains("unavailable")) && ((!v2_3.contains("failed")) && (!v2_3.contains("error"))))))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    static bridge synthetic void H(mod.goggleview.MainActivity p0, long p1)
    {
        p0.V = p1;
        return;
    }

    private static String H0(android.hardware.usb.UsbAccessory p3)
    {
        if (p3 != null) {
            java.util.Locale v0_1 = new StringBuilder();
            v0_1.append(mod.goggleview.MainActivity.C1(p3.getManufacturer()));
            v0_1.append(" ");
            v0_1.append(mod.goggleview.MainActivity.C1(p3.getModel()));
            v0_1.append(" ");
            v0_1.append(mod.goggleview.MainActivity.C1(p3.getDescription()));
            v0_1.append(" ");
            v0_1.append(mod.goggleview.MainActivity.C1(p3.getVersion()));
            return mod.goggleview.i.b(v0_1.toString().toUpperCase(java.util.Locale.US));
        } else {
            return 0;
        }
    }

    private void H1()
    {
        android.app.AlertDialog v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(this.u0(24), this.u0(10), this.u0(24), this.u0(24));
        String v2_19 = this.b1(15, 0);
        v2_19.setText(mod.goggleview.WebRtcGlue.hostOf("A lightweight FPV viewer for DJI Goggles live video feed.           "));
        int v3_8 = this.t0();
        v3_8.setMargins(0, 0, 0, this.u0(18));
        v0_1.addView(v2_19, v3_8);
        android.widget.LinearLayout v8_1 = new android.widget.LinearLayout(this);
        v8_1.setOrientation(0);
        v8_1.setGravity(16);
        new a.y(this).onClick(v8_1);
        v0_1.addView(v8_1);
        mod.goggleview.AboutBtn v7_1 = new mod.goggleview.AboutBtn(this, 1);
        android.app.AlertDialog$Builder v1_18 = this.b1(14, 1);
        v1_18.setText("CHECK UPDATES");
        v1_18.setTextColor(-4795061);
        v1_18.setGravity(21);
        v1_18.setPadding(this.u0(12), this.u0(8), this.u0(12), this.u0(8));
        v1_18.setClickable(1);
        mod.goggleview.Pf.a(v1_18);
        v1_18.setOnClickListener(new mod.goggleview.UpdChk(this, 0));
        v8_1.addView(v1_18, new android.widget.LinearLayout$LayoutParams(-2, -2));
        android.widget.LinearLayout v9_1 = new android.widget.LinearLayout(this);
        v9_1.setOrientation(0);
        v9_1.addView(new android.view.View(this), new android.widget.LinearLayout$LayoutParams(0, 0, 1065353216));
        android.app.AlertDialog$Builder v1_3 = this.b1(14, 1);
        v1_3.setText("CLOSE");
        v1_3.setGravity(21);
        v1_3.setPadding(this.u0(12), this.u0(8), this.u0(12), this.u0(8));
        v1_3.setClickable(1);
        mod.goggleview.Pf.a(v1_3);
        v1_3.setOnClickListener(v7_1);
        v9_1.addView(v1_3, new android.widget.LinearLayout$LayoutParams(-2, -2));
        android.app.AlertDialog$Builder v1_6 = new android.widget.LinearLayout$LayoutParams(-1, -2);
        v1_6.setMargins(0, this.u0(18), 0, 0);
        v0_1.addView(v9_1, v1_6);
        android.app.AlertDialog v0_3 = new android.app.AlertDialog$Builder(this).setTitle(this.getString(a.z.a)).setView(v0_1).create();
        v7_1.c = v0_3;
        v0_3.show();
        mod.goggleview.Sb.dlg(this, v0_3);
        return;
    }

    static bridge synthetic void I(mod.goggleview.MainActivity p0, android.view.Surface p1)
    {
        p0.s = p1;
        return;
    }

    private String I0()
    {
        if (!this.c.isOpen()) {
            String v0_1 = this.b;
            if ((v0_1 == null) || (!v0_1.isOpen())) {
                String v0_3 = this.rtmpAt;
                if ((v0_3 == 0) || ((android.os.SystemClock.elapsedRealtime() - v0_3) >= 3000)) {
                    if (!this.wifiSrc) {
                        return "Source: None";
                    } else {
                        return "Source: DJI Goggles 3 (Wi-Fi)";
                    }
                } else {
                    return "Source: RTMP";
                }
            } else {
                return "Source: USB Video";
            }
        } else {
            String v0_12 = new StringBuilder();
            v0_12.append("Source: ");
            v0_12.append(mod.goggleview.MainActivity.w0(this.K, "DJI Goggles"));
            return v0_12.toString();
        }
    }

    private void I1(android.view.View p7)
    {
        new a.y(this).onClick(p7);
        return;
    }

    static bridge synthetic void J(mod.goggleview.MainActivity p0, a.g p1)
    {
        p0.U = p1;
        return;
    }

    private boolean J0(android.hardware.usb.UsbAccessory p6)
    {
        if (p6 != 0) {
            android.hardware.usb.UsbAccessory[] v1_1 = this.a.getAccessoryList();
            if (v1_1 != null) {
                int v3 = 0;
                while (v3 < v1_1.length) {
                    if (!mod.goggleview.k.s(v1_1[v3], p6)) {
                        v3++;
                    } else {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private void J1()
    {
        this.j.removeCallbacks(this.l);
        this.m.a();
        this.n.a();
        this.O1();
        return;
    }

    static bridge synthetic String K(mod.goggleview.MainActivity p0, String p1)
    {
        return p0.y0(p1);
    }

    private boolean K0(android.hardware.usb.UsbDevice p4)
    {
        if (p4 != 0) {
            java.util.Iterator v1_3 = this.a.getDeviceList().values().iterator();
            while (v1_3.hasNext()) {
                if (mod.goggleview.MainActivity.O0(((android.hardware.usb.UsbDevice) v1_3.next()), p4)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private void K1()
    {
        mod.goggleview.j v0 = this.d;
        if (v0 != null) {
            v0.h();
        }
        return;
    }

    static bridge synthetic String L(mod.goggleview.MainActivity p0, String p1)
    {
        return p0.z0(p1);
    }

    private boolean L0(android.hardware.usb.UsbAccessory p2)
    {
        if ((p2 == 0) || (!mod.goggleview.k.s(this.c.c(), p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void L1()
    {
        this.j.removeCallbacks(this.l);
        return;
    }

    static bridge synthetic void M(mod.goggleview.MainActivity p0, android.hardware.usb.UsbAccessory p1)
    {
        p0.A0(p1);
        return;
    }

    private boolean M0(android.hardware.usb.UsbDevice p2)
    {
        if ((p2 == 0) || (!mod.goggleview.MainActivity.O0(this.b.b(), p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void M1()
    {
        mod.goggleview.j v0 = this.d;
        if (v0 != null) {
            v0.i();
        }
        return;
    }

    static bridge synthetic void N(mod.goggleview.MainActivity p0, android.hardware.usb.UsbDevice p1)
    {
        p0.B0(p1);
        return;
    }

    private boolean N0()
    {
        if (this.getResources().getConfiguration().orientation != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    private void N1()
    {
        this.h1();
        this.i.f();
        mod.goggleview.m v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.L();
        }
        mod.goggleview.m v0_2 = this.f;
        if (v0_2 != null) {
            v0_2.L();
        }
        return;
    }

    static bridge synthetic void O(mod.goggleview.MainActivity p0, android.content.Intent p1)
    {
        p0.D0(p1);
        return;
    }

    private static boolean O0(android.hardware.usb.UsbDevice p2, android.hardware.usb.UsbDevice p3)
    {
        if ((p2 == 0) || ((p3 == null) || ((p2.getDeviceId() != p3.getDeviceId()) || (!mod.goggleview.MainActivity.C1(p2.getDeviceName()).equals(mod.goggleview.MainActivity.C1(p3.getDeviceName())))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void O1()
    {
        if ((!this.W) && ((this.e != null) && (this.f != null))) {
            android.os.Handler v0_8 = android.os.SystemClock.elapsedRealtime();
            long v2_0 = this.m.b(this.e.K(), v0_8);
            android.os.Handler v0_1 = this.n.b(this.f.K(), v0_8);
            this.L = this.x0("FPS", v2_0, mod.goggleview.MainActivity.Q0(this.u));
            this.x0("HDMI", v0_1, mod.goggleview.MainActivity.Q0(this.v));
            this.M = "";
            this.E1(this.C, this.L);
            this.E1(this.D, this.M);
            this.j.postDelayed(this.l, 1000);
        }
        return;
    }

    static bridge synthetic void P(mod.goggleview.MainActivity p0, String p1)
    {
        p0.E0(p1);
        return;
    }

    private boolean P0()
    {
        return this.F0();
    }

    private void P1()
    {
        mod.goggleview.m v0_8;
        android.view.Surface v1 = 0;
        if ((this.s == null) || (!this.s.isValid())) {
            v0_8 = 0;
        } else {
            v0_8 = this.s;
        }
        if (v0_8 != this.u) {
            this.u = v0_8;
            mod.goggleview.m v2_0 = this.e;
            if (v2_0 != null) {
                v2_0.H(v0_8);
            }
        }
        if ((this.t != null) && (this.t.isValid())) {
            v1 = this.t;
        }
        if (v1 != this.v) {
            this.v = v1;
            mod.goggleview.m v0_5 = this.f;
            if (v0_5 != null) {
                v0_5.H(v1);
            }
        }
        return;
    }

    static bridge synthetic boolean Q(mod.goggleview.MainActivity p0)
    {
        return p0.F0();
    }

    private static boolean Q0(android.view.Surface p0)
    {
        if ((p0 == 0) || (!p0.isValid())) {
            return 0;
        } else {
            return 1;
        }
    }

    private void Q1()
    {
        if (this.N0()) {
            android.view.ViewGroup$LayoutParams v0_1 = this.r;
            if (v0_1 != null) {
                android.view.ViewGroup$LayoutParams v0_2 = v0_1.getLayoutParams();
                if (v0_2 != null) {
                    android.widget.FrameLayout v1_1 = this.p1();
                    if (v0_2.height != v1_1) {
                        v0_2.height = v1_1;
                        this.r.setLayoutParams(v0_2);
                    }
                }
            }
        }
        return;
    }

    static bridge synthetic void R(mod.goggleview.MainActivity p0)
    {
        p0.i1();
        return;
    }

    private synthetic void R0(String p2)
    {
        if (this.c.isOpen()) {
            this.F1(this.z0(p2));
        }
        return;
    }

    private void R1()
    {
        android.widget.TextView v0_0 = this.x;
        String v1_2 = new StringBuilder();
        v1_2.append("Status: ");
        String v2_0 = this.p.d();
        v1_2.append(v2_0);
        this.E1(v0_0, v1_2.toString());
        this.E1(this.y, this.I0());
        this.E1(this.B, this.V1());
        this.E1(this.z, this.G0());
        this.E1(this.C, this.L);
        this.E1(this.D, this.M);
        this.E1(this.E, "CAMERA SETTINGS");
        if (!this.camRemote()) {
            android.widget.TextView v0_8 = this.F;
            String v1_10 = this.U.s();
            this.E1(v0_8, v1_10);
            mod.goggleview.SeiDump.colorRes(v0_8, v1_10);
            this.E1(this.G, mod.goggleview.SeiDump.pick(this.U.m(), 1));
            this.E1(this.H, mod.goggleview.SeiDump.pick(this.U.u(), 0));
        } else {
            this.camApply();
        }
        this.U1();
        return;
    }

    static bridge synthetic void S(mod.goggleview.MainActivity p0)
    {
        p0.j1();
        return;
    }

    private synthetic void S0(String p2)
    {
        this.B1(new a.x(this, p2));
        return;
    }

    private void S1(double p3)
    {
        if (p3 > 0) {
            this.T = p3;
        }
        this.P = 1;
        this.F1("Receiving");
        return;
    }

    static bridge synthetic void T(mod.goggleview.MainActivity p0, byte[] p1, int p2, int p3)
    {
        p0.q1(p1, p2, p3);
        return;
    }

    private synthetic void T0(byte[] p2)
    {
        mod.goggleview.GvRec.feed(p2);
        mod.goggleview.WebRtcGlue.feed(p2);
        mod.goggleview.m v0_4 = this.e;
        if (v0_4 != null) {
            v0_4.w(p2);
        }
        if (this.f != null) {
            if ((this.v == null) || (!this.v.isValid())) {
                this.f.v(p2);
            } else {
                this.f.w(p2);
                return;
            }
        }
        return;
    }

    private void T1(int p2, int p3)
    {
        this.R = p2;
        this.S = p3;
        mod.goggleview.g v0_0 = this.q;
        if (v0_0 != null) {
            v0_0.a(p2, p3);
        }
        this.Q1();
        this.g.u(p2, p3);
        this.R1();
        return;
    }

    static bridge synthetic android.hardware.usb.UsbAccessory U(mod.goggleview.MainActivity p0, android.content.Intent p1)
    {
        return p0.r1(p1);
    }

    private synthetic void U0(long p2)
    {
        if (!this.W) {
            mod.goggleview.m v0_1 = this.f;
            if ((v0_1 != null) && ((v0_1.k(p2)) && ((this.v != null) && (this.v.isValid())))) {
                mod.goggleview.g v2_2 = this.g;
                if (v2_2 != null) {
                    v2_2.t(1);
                }
            }
        }
        return;
    }

    private void U1()
    {
        android.widget.TextView v0_0 = this.I;
        if (v0_0 != null) {
            int v1_3;
            if (!this.P) {
                v1_3 = mod.goggleview.WaitFeed.text(v0_0);
            } else {
                v1_3 = "";
            }
            if (!v1_3.contentEquals(v0_0.getText())) {
                this.I.setText(v1_3);
            }
            int v1_1;
            android.widget.TextView v0_3 = this.I;
            if (!this.Q) {
                v1_1 = 0;
            } else {
                v1_1 = 8;
            }
            int v2_1;
            if (!this.Q) {
                v2_1 = -16777216;
            } else {
                v2_1 = 0;
            }
            v0_3.setBackgroundColor(v2_1);
            v0_3.setVisibility(v1_1);
            mod.goggleview.WaitFeed.sync(v0_3, v1_1);
            return;
        } else {
            return;
        }
    }

    static bridge synthetic android.hardware.usb.UsbDevice V(mod.goggleview.MainActivity p0, android.content.Intent p1)
    {
        return p0.s1(p1);
    }

    private synthetic void V0(long p2)
    {
        if (!this.W) {
            mod.goggleview.m v0_1 = this.e;
            if ((v0_1 != null) && ((v0_1.k(p2)) && ((this.u != null) && (this.u.isValid())))) {
                this.Q = 1;
                this.P = 1;
                this.F1("Receiving");
            }
        }
        return;
    }

    private String V1()
    {
        if ((this.R <= 0) || (this.S <= 0)) {
            String v0_1 = "--";
        } else {
            String v0_8 = new StringBuilder();
            v0_8.append(this.R);
            v0_8.append("x");
            v0_8.append(this.S);
            v0_1 = v0_8.toString();
        }
        String v1_2;
        String v1_1 = this.T;
        if (v1_1 <= 0) {
            v1_2 = "--";
        } else {
            v1_2 = String.format(java.util.Locale.US, "%.1f Mbps", new Object[] {Double.valueOf(v1_1)}));
        }
        if (!this.N0()) {
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("Stream: ");
            v2_3.append(v0_1);
            v2_3.append("\nBitrate: ");
            v2_3.append(v1_2);
            return v2_3.toString();
        } else {
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("Stream: ");
            v2_5.append(v0_1);
            v2_5.append(" | ");
            v2_5.append(v1_2);
            return v2_5.toString();
        }
    }

    static bridge synthetic void W(mod.goggleview.MainActivity p0, long p1)
    {
        p0.u1(p1);
        return;
    }

    private synthetic void W0(android.hardware.usb.UsbDevice p2, android.app.PendingIntent p3)
    {
        this.a.requestPermission(p2, p3);
        return;
    }

    static bridge synthetic void X(mod.goggleview.MainActivity p0, long p1)
    {
        p0.v1(p1);
        return;
    }

    private synthetic void X0(android.hardware.usb.UsbAccessory p2, android.app.PendingIntent p3)
    {
        this.a.requestPermission(p2, p3);
        return;
    }

    static bridge synthetic void Y(mod.goggleview.MainActivity p0, android.hardware.usb.UsbAccessory p1)
    {
        p0.x1(p1);
        return;
    }

    private synthetic void Y0(Runnable p2)
    {
        if (!this.W) {
            p2.run();
        }
        return;
    }

    static bridge synthetic void Z(mod.goggleview.MainActivity p0, android.hardware.usb.UsbDevice p1)
    {
        p0.y1(p1);
        return;
    }

    private synthetic void Z0(android.view.View p1)
    {
        this.l1();
        return;
    }

    public static synthetic void a(mod.goggleview.MainActivity p0, Runnable p1)
    {
        p0.Y0(p1);
        return;
    }

    static bridge synthetic void a0(mod.goggleview.MainActivity p0)
    {
        p0.z1();
        return;
    }

    private synthetic boolean a1(android.view.MenuItem p5)
    {
        int v0_1 = new StringBuilder();
        v0_1.append(p5);
        int v0_7 = v0_1.toString();
        if (!v0_7.startsWith("\u25c2")) {
            if (!v0_7.startsWith("Features")) {
                if (!v0_7.startsWith("RTMP Server")) {
                    if (!v0_7.startsWith("Wi-Fi Liveview")) {
                        if (!v0_7.startsWith("Replay Before Loss")) {
                            if (!v0_7.startsWith("Map Overlay")) {
                                if (!v0_7.startsWith("Map transparency")) {
                                    if (("About".contentEquals(v0_7)) || (v0_7.charAt(0) != 83)) {
                                        int v1_18 = v0_7.charAt(0);
                                        if (v1_18 != 87) {
                                            if (v1_18 != 76) {
                                                if (v1_18 != 69) {
                                                    this.H1();
                                                } else {
                                                    mod.goggleview.RtmpIn.offAll(this);
                                                    mod.goggleview.RepPop.exitCleanNow(this);
                                                    this.finishAndRemoveTask();
                                                    return 1;
                                                }
                                            } else {
                                                mod.goggleview.WebRtcGlue.shareLog(this);
                                                return 1;
                                            }
                                        } else {
                                            mod.goggleview.WebRtcPanel.show(this);
                                            return 1;
                                        }
                                    } else {
                                        int v1_24 = this.w;
                                        if (v1_24 != 0) {
                                            int v0_8 = this.J;
                                            if (!"CONNECTION".contentEquals(v1_24.getText())) {
                                                v1_24.setText("CONNECTION");
                                                v0_8.setVisibility(0);
                                            } else {
                                                v1_24.setText("LIVE VIDEO");
                                                v0_8.setVisibility(8);
                                            }
                                        }
                                    }
                                    this.saveDetailsState();
                                    return 1;
                                } else {
                                    mod.goggleview.GvMap.cycleAlpha(this);
                                    return 1;
                                }
                            } else {
                                mod.goggleview.GvMap.toggle(this);
                                return 1;
                            }
                        } else {
                            mod.goggleview.GvRec.toggleRbl(this);
                            return 1;
                        }
                    } else {
                        mod.goggleview.WifiSet.show(this);
                        return 1;
                    }
                } else {
                    mod.goggleview.RtmpIn.showPanel(this);
                    return 1;
                }
            } else {
                mod.goggleview.FeatMenu.show(this);
                return 1;
            }
        } else {
            a.y.back();
            return 1;
        }
    }

    public static synthetic boolean b(mod.goggleview.MainActivity p0, android.view.MenuItem p1)
    {
        return p0.a1(p1);
    }

    static bridge synthetic void b0(mod.goggleview.MainActivity p0, Runnable p1)
    {
        p0.B1(p1);
        return;
    }

    private android.widget.TextView b1(int p3, int p4)
    {
        android.widget.TextView v0_1 = new android.widget.TextView(this);
        v0_1.setTextColor(-1);
        v0_1.setTextSize(((float) p3));
        v0_1.setTypeface(android.graphics.Typeface.DEFAULT, p4);
        v0_1.setIncludeFontPadding(1);
        v0_1.setSingleLine(0);
        return v0_1;
    }

    public static synthetic void c(mod.goggleview.MainActivity p0, long p1)
    {
        p0.V0(p1);
        return;
    }

    static bridge synthetic void c0(mod.goggleview.MainActivity p0, long p1)
    {
        p0.D1(p1);
        return;
    }

    private android.widget.TextView c1()
    {
        android.widget.TextView v0_1 = new android.widget.TextView(this);
        v0_1.setText("\u2630");
        v0_1.setTextColor(-1823);
        v0_1.setTextSize(1103101952);
        v0_1.setTypeface(android.graphics.Typeface.DEFAULT, 1);
        v0_1.setGravity(17);
        v0_1.setIncludeFontPadding(0);
        v0_1.setOnClickListener(new a.u(this));
        v0_1.setContentDescription("Menu");
        return v0_1;
    }

    private void camApply()
    {
        String v3_0;
        String[] v0_1 = this.camTxt.split("\n", -1);
        int v2_1 = v0_1.length;
        if (v2_1 <= 0) {
            v3_0 = "";
        } else {
            v3_0 = v0_1[0];
        }
        String v3_2;
        android.widget.TextView v4_0 = this.F;
        this.E1(v4_0, v3_0);
        mod.goggleview.SeiDump.colorRes(v4_0, v3_0);
        if (v2_1 <= 1) {
            v3_2 = "";
        } else {
            v3_2 = v0_1[1];
        }
        String v3_4;
        this.E1(this.G, v3_2);
        if (v2_1 <= 2) {
            v3_4 = "";
        } else {
            v3_4 = v0_1[2];
        }
        this.E1(this.H, v3_4);
        return;
    }

    private boolean camRemote()
    {
        if ((!this.rtmpLive) || ((this.camTxt == null) || ((android.os.SystemClock.elapsedRealtime() - this.camAt) >= 5000))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic void d(mod.goggleview.MainActivity p0, android.view.View p1)
    {
        p0.I1(p1);
        return;
    }

    static bridge synthetic void d0(mod.goggleview.MainActivity p0, String p1)
    {
        p0.F1(p1);
        return;
    }

    private android.widget.TextView d1(String p3)
    {
        android.widget.TextView v0_1 = this.e1(13, 1);
        v0_1.setTextColor(-1);
        v0_1.setText(p3);
        return v0_1;
    }

    public static synthetic void e(mod.goggleview.MainActivity p0, android.hardware.usb.UsbAccessory p1, android.app.PendingIntent p2)
    {
        p0.X0(p1, p2);
        return;
    }

    static bridge synthetic void e0(mod.goggleview.MainActivity p0)
    {
        p0.M1();
        return;
    }

    private android.widget.TextView e1(int p3, int p4)
    {
        android.widget.TextView v0_1 = new android.widget.TextView(this);
        v0_1.setTextColor(-23552);
        v0_1.setTextSize(((float) p3));
        v0_1.setTypeface(android.graphics.Typeface.DEFAULT, p4);
        v0_1.setIncludeFontPadding(1);
        v0_1.setSingleLine(1);
        return v0_1;
    }

    public static synthetic void f(mod.goggleview.MainActivity p0, String p1)
    {
        p0.R0(p1);
        return;
    }

    static bridge synthetic void f0(mod.goggleview.MainActivity p0)
    {
        p0.N1();
        return;
    }

    private android.widget.TextView f1()
    {
        android.widget.TextView v0_1 = new android.widget.TextView(this);
        v0_1.setTextColor(-1823);
        v0_1.setTextSize(1101004800);
        v0_1.setTypeface(android.graphics.Typeface.DEFAULT, 1);
        v0_1.setGravity(8388627);
        v0_1.setIncludeFontPadding(1);
        v0_1.setShadowLayer(1090519040, 0, 0, 2013254991);
        return v0_1;
    }

    public static synthetic void g(mod.goggleview.MainActivity p0, byte[] p1)
    {
        p0.T0(p1);
        return;
    }

    static bridge synthetic void g0(mod.goggleview.MainActivity p0)
    {
        p0.P1();
        return;
    }

    private android.widget.TextView g1()
    {
        android.widget.TextView v0_1 = this.e1(28, 1);
        v0_1.setText("Waiting for Video Feed...");
        v0_1.postDelayed(new mod.goggleview.WaitDots(v0_1), 400);
        v0_1.setGravity(17);
        v0_1.setSingleLine(0);
        v0_1.setMaxLines(2);
        v0_1.setShadowLayer(1090519040, 0, 0, -16777216);
        v0_1.setBackgroundColor(-16777216);
        v0_1.setPadding(this.u0(16), this.u0(16), this.u0(16), this.u0(16));
        return v0_1;
    }

    public static synthetic void h(mod.goggleview.MainActivity p0)
    {
        p0.n0();
        return;
    }

    static bridge synthetic void h0(mod.goggleview.MainActivity p0)
    {
        p0.R1();
        return;
    }

    private void h1()
    {
        this.j1();
        this.i1();
        return;
    }

    public static synthetic void i(mod.goggleview.MainActivity p0, android.hardware.usb.UsbDevice p1, android.app.PendingIntent p2)
    {
        p0.W0(p1, p2);
        return;
    }

    static bridge synthetic void i0(mod.goggleview.MainActivity p0, double p1)
    {
        p0.S1(p1);
        return;
    }

    private void i1()
    {
        mod.goggleview.g v0_0 = this.f;
        if (v0_0 != null) {
            v0_0.c();
        }
        mod.goggleview.g v0_1 = this.g;
        if (v0_1 != null) {
            v0_1.t(0);
        }
        return;
    }

    public static synthetic void j(mod.goggleview.MainActivity p0, android.view.View p1)
    {
        p0.Z0(p1);
        return;
    }

    static bridge synthetic void j0(mod.goggleview.MainActivity p0, int p1, int p2)
    {
        p0.T1(p1, p2);
        return;
    }

    private void j1()
    {
        this.Q = 0;
        mod.goggleview.m v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.c();
        }
        this.U1();
        return;
    }

    public static synthetic void k(mod.goggleview.MainActivity p0, long p1)
    {
        p0.U0(p1);
        return;
    }

    static bridge synthetic boolean k0(String p0)
    {
        return mod.goggleview.MainActivity.G1(p0);
    }

    private boolean k1()
    {
        int v0_6;
        android.view.Surface v1 = 0;
        if ((this.s == null) || (!this.s.isValid())) {
            v0_6 = 0;
        } else {
            v0_6 = this.s;
        }
        if ((this.t != null) && (this.t.isValid())) {
            v1 = this.t;
        }
        if ((v0_6 == this.u) && (v1 == this.v)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic void l(mod.goggleview.MainActivity p0)
    {
        p0.O1();
        return;
    }

    private static String l0(android.hardware.usb.UsbAccessory p2)
    {
        String v2_1 = mod.goggleview.k.c(p2);
        if (v2_1 != null) {
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("accessory:");
            v0_1.append(v2_1);
            return v0_1.toString();
        } else {
            return 0;
        }
    }

    private void l1()
    {
        return;
    }

    public static synthetic void m(mod.goggleview.MainActivity p0, String p1)
    {
        p0.S0(p1);
        return;
    }

    private void m0()
    {
        this.J.addView(new android.view.View(this), new android.widget.LinearLayout$LayoutParams(1, this.u0(6)));
        return;
    }

    private void m1(android.hardware.usb.UsbAccessory p6)
    {
        if ((!this.W) && ((this.J0(p6)) && ((this.a.hasPermission(p6)) && (mod.goggleview.k.n(p6))))) {
            if (!this.c.isOpen()) {
                this.E0("Connecting");
                this.K = mod.goggleview.MainActivity.w0(mod.goggleview.i.e(0, mod.goggleview.MainActivity.H0(p6)), "DJI Goggles");
                this.b.close();
                this.h.o();
                this.A1();
                this.z1();
                this.c.j(p6);
                if (!this.c.isOpen()) {
                    this.N = 0;
                    this.K = 0;
                    this.D1(3000);
                    return;
                } else {
                    this.N = 1;
                    this.R1();
                    this.j.removeCallbacks(this.k);
                    this.K1();
                    return;
                }
            } else {
                return;
            }
        } else {
            this.D1(3000);
            return;
        }
    }

    public static synthetic void n(android.app.AlertDialog p0, android.content.DialogInterface p1)
    {
        p0.getButton(-1).setTextColor(-23552);
        return;
    }

    private void n0()
    {
        this.P1();
        return;
    }

    private void n1(android.hardware.usb.UsbDevice p3)
    {
        if ((!this.W) && ((this.K0(p3)) && ((this.a.hasPermission(p3)) && ((mod.goggleview.k.p(p3)) && ((mod.goggleview.k.j(p3)) && (!this.c.isOpen())))))) {
            if (!this.b.isOpen()) {
                this.N = 0;
                this.K = 0;
                this.E0("Connecting");
                this.M1();
                this.h.o();
                this.A1();
                this.z1();
                this.c.close();
                this.b.i(p3, a.F.c);
                if (this.b.isOpen()) {
                    this.j.removeCallbacks(this.k);
                }
            }
            return;
        } else {
            this.D1(3000);
            return;
        }
    }

    public static synthetic void o(mod.goggleview.MainActivity p0)
    {
        p0.o0();
        return;
    }

    private void o0()
    {
        this.j.removeCallbacks(this.k);
        if ((!this.W) && (!this.F0())) {
            android.hardware.usb.UsbDevice v0_10 = this.r0();
            if (v0_10 <= 0) {
                android.hardware.usb.UsbDevice v0_2 = mod.goggleview.k.h(this.a);
                if (v0_2 == null) {
                    android.hardware.usb.UsbDevice v0_4 = mod.goggleview.k.i(this.a);
                    if (!v0_4.isEmpty()) {
                        this.y1(((android.hardware.usb.UsbDevice) v0_4.get(0)));
                    } else {
                        this.F1("No Goggles");
                        return;
                    }
                } else {
                    this.x1(v0_2);
                    return;
                }
            } else {
                this.D1(v0_10);
                return;
            }
        }
        return;
    }

    private android.widget.LinearLayout$LayoutParams o1()
    {
        return new android.widget.LinearLayout$LayoutParams(-2, -2);
    }

    static bridge synthetic mod.goggleview.h$a p(mod.goggleview.MainActivity p0)
    {
        return p0.X;
    }

    private android.view.View p0()
    {
        android.widget.FrameLayout$LayoutParams v1_0;
        this.Q = 0;
        if (this.getResources().getConfiguration().orientation != 1) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        int v3_1 = new a.a(this);
        this.q = v3_1;
        int v4_0 = this.R;
        if (v4_0 <= 0) {
            v4_0 = 16;
        }
        int v6_18 = this.S;
        if (v6_18 <= 0) {
            v6_18 = 9;
        }
        v3_1.a(v4_0, v6_18);
        this.q.getHolder().addCallback(new mod.goggleview.MainActivity$h(this, v3_1));
        this.I = this.g1();
        this.U1();
        this.r = this.q0();
        int v3_14 = new android.widget.LinearLayout(this);
        this.J = v3_14;
        v3_14.setOrientation(1);
        int v3_15 = this.J;
        v3_15.setPadding(this.u0(8), this.u0(6), this.u0(8), this.u0(6));
        int v6_29 = new android.graphics.drawable.GradientDrawable();
        v6_29.setColor(939524096);
        v6_29.setCornerRadius(((float) this.u0(14)));
        v3_15.setBackground(v6_29);
        v3_15.setMinimumWidth(((int) (((float) this.getResources().getDisplayMetrics().widthPixels) * 1046730506)));
        this.w = this.d1("CONNECTION");
        this.x = this.e1(12, 0);
        this.y = this.e1(12, 0);
        int v6_38 = this.e1(12, 0);
        this.z = v6_38;
        v6_38.setVisibility(8);
        this.A = this.d1("LIVE VIDEO");
        int v6_41 = this.e1(12, 0);
        this.B = v6_41;
        v6_41.setSingleLine(0);
        this.B.setMaxLines(2);
        this.C = this.e1(12, 0);
        int v6_0 = this.e1(12, 0);
        this.D = v6_0;
        v6_0.setVisibility(8);
        this.E = this.d1("CAMERA SETTINGS");
        this.F = this.e1(12, 0);
        this.G = this.e1(12, 0);
        this.H = this.e1(12, 0);
        this.J.addView(this.w, this.o1());
        this.J.addView(this.x, this.o1());
        this.J.addView(this.y, this.o1());
        this.J.addView(this.z, this.o1());
        this.m0();
        this.J.addView(this.A, this.o1());
        this.J.addView(this.B, this.o1());
        this.J.addView(this.C, this.o1());
        this.J.addView(this.D, this.o1());
        this.m0();
        this.J.addView(this.E, this.o1());
        this.J.addView(this.F, this.o1());
        this.J.addView(this.G, this.o1());
        this.J.addView(this.H, this.o1());
        this.restoreDetailsState();
        this.R1();
        if (v1_0 == null) {
            android.widget.FrameLayout v0_2 = new android.widget.FrameLayout(this);
            v0_2.setBackgroundColor(-16777216);
            v0_2.addView(this.r, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
            android.widget.FrameLayout$LayoutParams v1_3 = this.c1();
            android.widget.LinearLayout v2_3 = new android.widget.FrameLayout$LayoutParams(this.u0(40), this.u0(40), 8388659);
            v2_3.setMargins(this.u0(10), this.u0(10), this.u0(10), this.u0(10));
            v0_2.addView(v1_3, v2_3);
            android.widget.FrameLayout$LayoutParams v1_5 = new android.widget.FrameLayout$LayoutParams(-2, -2, 8388659);
            v1_5.setMargins(this.u0(12), this.u0(54), this.u0(12), this.u0(12));
            v0_2.addView(this.J, v1_5);
            return v0_2;
        } else {
            android.widget.FrameLayout$LayoutParams v1_7 = new android.widget.LinearLayout(this);
            v1_7.setOrientation(1);
            v1_7.setBackgroundColor(-16777216);
            android.widget.LinearLayout v2_7 = new android.widget.LinearLayout(this);
            v2_7.setOrientation(0);
            v2_7.setGravity(16);
            v2_7.setPadding(this.u0(8), this.u0(6), this.u0(16), this.u0(2));
            v1_7.addView(v2_7, new android.widget.LinearLayout$LayoutParams(-1, -2));
            v2_7.addView(this.c1(), new android.widget.LinearLayout$LayoutParams(this.u0(40), this.u0(40)));
            int v3_7 = this.f1();
            v3_7.setText(this.getString(a.z.a));
            int v5_10 = new android.widget.LinearLayout$LayoutParams(0, -2, 1065353216);
            v5_10.setMargins(this.u0(8), 0, 0, 0);
            v2_7.addView(v3_7, v5_10);
            v1_7.addView(this.r, new android.widget.LinearLayout$LayoutParams(-1, this.p1()));
            android.widget.LinearLayout v2_10 = new android.widget.LinearLayout$LayoutParams(-1, -2);
            v2_10.setMargins(this.u0(8), this.u0(4), this.u0(8), 0);
            v1_7.addView(this.J, v2_10);
            return v1_7;
        }
    }

    private int p1()
    {
        int v0_7 = this.getResources().getDisplayMetrics().widthPixels;
        int v1_2 = this.R;
        if (v1_2 <= 0) {
            v1_2 = 16;
        }
        int v2 = this.S;
        if (v2 <= 0) {
            v2 = 9;
        }
        if ((v0_7 > 0) && ((v1_2 > 0) && (v2 > 0))) {
            return Math.max(this.u0(180), ((v0_7 * v2) / v1_2));
        } else {
            return this.u0(220);
        }
    }

    static bridge synthetic mod.goggleview.h q(mod.goggleview.MainActivity p0)
    {
        return p0.h;
    }

    private android.widget.FrameLayout q0()
    {
        android.widget.FrameLayout v0_1 = new android.widget.FrameLayout(this);
        v0_1.setBackgroundColor(-16777216);
        v0_1.addView(this.q, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
        v0_1.addView(this.I, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
        v0_1.addView(mod.goggleview.GvMap.create(this), new android.widget.FrameLayout$LayoutParams(-1, -1));
        return v0_1;
    }

    private void q1(byte[] p3, int p4, int p5)
    {
        this.v0();
        this.i.a(p3, p4, p5, new a.o(this));
        return;
    }

    static bridge synthetic boolean r(mod.goggleview.MainActivity p0)
    {
        return p0.N;
    }

    private long r0()
    {
        if (this.V != 0) {
            long v0_3 = (android.os.SystemClock.elapsedRealtime() - this.V);
            if ((v0_3 >= 0) && (v0_3 < 2500)) {
                return (2500 - v0_3);
            } else {
                this.V = 0;
                return 0;
            }
        } else {
            return 0;
        }
    }

    private android.hardware.usb.UsbAccessory r1(android.content.Intent p4)
    {
        if (android.os.Build$VERSION.SDK_INT < 33) {
            return ((android.hardware.usb.UsbAccessory) p4.getParcelableExtra("accessory"));
        } else {
            return ((android.hardware.usb.UsbAccessory) a.l.a(p4, "accessory", android.hardware.usb.UsbAccessory));
        }
    }

    private void restoreDetailsState()
    {
        android.widget.LinearLayout v0_0 = this.w;
        if ((v0_0 != null) && (!this.getSharedPreferences("goggleview_prefs", 0).getBoolean("show_details", 1))) {
            v0_0.setText("LIVE VIDEO");
            android.widget.LinearLayout v0_1 = this.J;
            if (v0_1 != null) {
                v0_1.setVisibility(8);
            }
        }
        return;
    }

    static bridge synthetic mod.goggleview.b s(mod.goggleview.MainActivity p0)
    {
        return p0.p;
    }

    private static String s0(android.hardware.usb.UsbDevice p2)
    {
        if (p2 != null) {
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("device:");
            v0_1.append(p2.getDeviceId());
            v0_1.append(58);
            v0_1.append(mod.goggleview.MainActivity.C1(p2.getDeviceName()));
            return v0_1.toString();
        } else {
            return 0;
        }
    }

    private android.hardware.usb.UsbDevice s1(android.content.Intent p4)
    {
        if (android.os.Build$VERSION.SDK_INT < 33) {
            return ((android.hardware.usb.UsbDevice) p4.getParcelableExtra("device"));
        } else {
            return ((android.hardware.usb.UsbDevice) a.l.a(p4, "device", android.hardware.usb.UsbDevice));
        }
    }

    private void saveDetailsState()
    {
        boolean v0_0 = this.w;
        if (v0_0) {
            boolean v0_2 = "CONNECTION".contentEquals(v0_0.getText());
            android.content.SharedPreferences$Editor v1_1 = this.getSharedPreferences("goggleview_prefs", 0).edit();
            v1_1.putBoolean("show_details", v0_2);
            v1_1.apply();
        }
        return;
    }

    static bridge synthetic boolean t(mod.goggleview.MainActivity p0)
    {
        return p0.W;
    }

    private android.widget.LinearLayout$LayoutParams t0()
    {
        android.widget.LinearLayout$LayoutParams v0_1 = new android.widget.LinearLayout$LayoutParams(-1, -2);
        v0_1.setMargins(0, 0, 0, this.u0(10));
        return v0_1;
    }

    private void t1()
    {
        int v0_2 = new android.content.IntentFilter("mod.goggleview.USB_PERMISSION");
        v0_2.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        v0_2.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        v0_2.addAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
        v0_2.addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
        if (android.os.Build$VERSION.SDK_INT < 33) {
            this.registerReceiver(this.Y, v0_2);
        } else {
            this.registerReceiver(this.Y, v0_2, 4);
        }
        this.O = 1;
        return;
    }

    static bridge synthetic mod.goggleview.g u(mod.goggleview.MainActivity p0)
    {
        return p0.g;
    }

    private int u0(int p2)
    {
        return Math.round((((float) p2) * this.getResources().getDisplayMetrics().density));
    }

    private void u1(long p3)
    {
        this.j.postDelayed(new a.q(this, p3), 80);
        return;
    }

    static bridge synthetic android.view.Surface v(mod.goggleview.MainActivity p0)
    {
        return p0.t;
    }

    private void v0()
    {
        if (this.k1()) {
            if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
                this.B1(new a.p(this));
                return;
            } else {
                this.n0();
                return;
            }
        } else {
            return;
        }
    }

    private void v1(long p3)
    {
        this.j.postDelayed(new a.r(this, p3), 80);
        return;
    }

    static bridge synthetic mod.goggleview.m w(mod.goggleview.MainActivity p0)
    {
        return p0.f;
    }

    private static String w0(String p1, String p2)
    {
        if ((p1 == null) || (p1.isEmpty())) {
            return p2;
        } else {
            return p1;
        }
    }

    private void w1(String p7, mod.goggleview.MainActivity$i p8)
    {
        android.app.PendingIntent v0_0 = this.r0();
        if (v0_0 <= 0) {
            android.app.PendingIntent v0_6 = android.os.SystemClock.elapsedRealtime();
            long v4_2 = this.o.e(p7, v0_6);
            if (v4_2 <= 0) {
                if (this.o.a(p7, v0_6)) {
                    int v1_3;
                    android.app.PendingIntent v0_4 = new android.content.Intent("mod.goggleview.USB_PERMISSION").setPackage(this.getPackageName());
                    if (android.os.Build$VERSION.SDK_INT < 31) {
                        v1_3 = 134217728;
                    } else {
                        v1_3 = 167772160;
                    }
                    try {
                        p8.a(android.app.PendingIntent.getBroadcast(this, p7.hashCode(), v0_4, v1_3));
                        this.F1("Allow USB");
                        return;
                    } catch (SecurityException) {
                        this.o.b(p7);
                        this.F1("Connection Error");
                        this.D1(3000);
                        return;
                    }
                } else {
                    return;
                }
            } else {
                this.D1(v4_2);
                return;
            }
        } else {
            this.D1(v0_0);
            return;
        }
    }

    static bridge synthetic String x(mod.goggleview.MainActivity p0)
    {
        return p0.K;
    }

    private String x0(String p5, mod.goggleview.c$a p6, boolean p7)
    {
        if (p7 != null) {
            if ((!this.P) || (p6.b() < 0)) {
                String v7_2 = "--";
            } else {
                v7_2 = String.format(java.util.Locale.US, "%.1f fps", new Object[] {Double.valueOf(p6.b())}));
            }
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append(p5);
            v0_4.append(": ");
            v0_4.append(v7_2);
            return v0_4.toString();
        } else {
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append(p5);
            v6_2.append(": --");
            return v6_2.toString();
        }
    }

    private void x1(android.hardware.usb.UsbAccessory p3)
    {
        if ((!this.W) && ((mod.goggleview.k.n(p3)) && (this.J0(p3)))) {
            if (!this.c.isOpen()) {
                if (!this.a.hasPermission(p3)) {
                    this.w1(mod.goggleview.MainActivity.l0(p3), new mod.goggleview.n(this, p3));
                } else {
                    this.m1(p3);
                    return;
                }
            } else {
                if (mod.goggleview.k.s(this.c.c(), p3)) {
                    this.N = 1;
                    this.j.removeCallbacks(this.k);
                    this.K1();
                    return;
                }
            }
        }
        return;
    }

    static bridge synthetic mod.goggleview.m y(mod.goggleview.MainActivity p0)
    {
        return p0.e;
    }

    private String y0(String p4)
    {
        if (p4) {
            boolean v4_4 = p4.toLowerCase(java.util.Locale.US);
            if ((!v4_4.contains("ready")) && (!v4_4.contains("output"))) {
                if (!v4_4.contains("waiting")) {
                    if (!v4_4.contains("catch-up")) {
                        if ((!v4_4.contains("failed")) && ((!v4_4.contains("unable")) && (!v4_4.contains("error")))) {
                            return "Screen Ready";
                        } else {
                            this.P = 0;
                            return "Video Error";
                        }
                    } else {
                        return "Receiving";
                    }
                } else {
                    if (!this.P) {
                        return "Screen Ready";
                    } else {
                        return "Receiving";
                    }
                }
            } else {
                if (!this.P) {
                    return "Screen Ready";
                } else {
                    return "Receiving";
                }
            }
        } else {
            return "Screen Ready";
        }
    }

    private void y1(android.hardware.usb.UsbDevice p3)
    {
        if ((!this.W) && ((mod.goggleview.k.p(p3)) && ((mod.goggleview.k.j(p3)) && ((this.K0(p3)) && (!this.c.isOpen()))))) {
            if (!this.b.isOpen()) {
                if (!this.a.hasPermission(p3)) {
                    this.w1(mod.goggleview.MainActivity.s0(p3), new mod.goggleview.o(this, p3));
                } else {
                    this.n1(p3);
                    return;
                }
            } else {
                if (mod.goggleview.MainActivity.O0(this.b.b(), p3)) {
                    this.j.removeCallbacks(this.k);
                    return;
                }
            }
        }
        return;
    }

    static bridge synthetic android.view.Surface z(mod.goggleview.MainActivity p0)
    {
        return p0.s;
    }

    private String z0(String p6)
    {
        if (p6 != null) {
            String v6_2 = p6.toLowerCase(java.util.Locale.US);
            if (!v6_2.contains("opened")) {
                if ((!v6_2.contains("liveview frames")) && (!v6_2.startsWith("usb receiving"))) {
                    if (!v6_2.contains("usb accessory receiving")) {
                        if (!v6_2.contains("waiting for liveview")) {
                            if ((!v6_2.contains("waiting")) && ((!v6_2.contains("timeout")) && ((!v6_2.contains("trigger started")) && (!v6_2.contains("trigger sent"))))) {
                                if ((!v6_2.contains("stream ended")) && ((!v6_2.contains("detached")) && (!v6_2.contains("unavailable")))) {
                                    if (!v6_2.contains("permission")) {
                                        if ((!v6_2.contains("failed")) && ((!v6_2.contains("unable")) && (!v6_2.contains("error")))) {
                                            if (!this.P) {
                                                return "Ready";
                                            } else {
                                                return "Receiving";
                                            }
                                        } else {
                                            this.P = 0;
                                            return "Connection Error";
                                        }
                                    } else {
                                        this.P = 0;
                                        return "USB Access Needed";
                                    }
                                } else {
                                    this.P = 0;
                                    return "Disconnected";
                                }
                            } else {
                                if (!this.P) {
                                    this.P = 0;
                                    return "Waiting";
                                } else {
                                    return "Receiving";
                                }
                            }
                        } else {
                            this.P = 0;
                            return "Waiting";
                        }
                    } else {
                        if (!this.P) {
                            return "Waiting";
                        } else {
                            return "Receiving";
                        }
                    }
                } else {
                    this.P = 1;
                    return "Receiving";
                }
            } else {
                this.P = 0;
                return "Connected";
            }
        } else {
            return "Connection Error";
        }
    }

    private void z1()
    {
        this.U = a.g.b();
        this.R1();
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p4)
    {
        int v0_0 = mod.goggleview.FeatHint.blocked();
        if (v0_0 == 0) {
            if ((p4.getAction() == 0) && (p4.getRepeatCount() == 0)) {
                int v0_1 = p4.getKeyCode();
                String v1_1 = new StringBuilder();
                v1_1.append("key");
                v1_1.append(v0_1);
                mod.goggleview.SeiDump.mark(this, v1_1.toString());
            }
            return super.dispatchKeyEvent(p4);
        } else {
            return v0_0;
        }
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p3)
    {
        boolean v0_0 = mod.goggleview.FeatHint.blocked();
        if (!v0_0) {
            if (p3.getActionMasked() == 0) {
                mod.goggleview.SeiDump.mark(this, "tap");
            }
            return super.dispatchTouchEvent(p3);
        } else {
            return v0_0;
        }
    }

    public boolean gogglesLive()
    {
        return this.I0().equals("Source: DJI Goggles 3");
    }

    public void onBackPressed()
    {
        if (!mod.goggleview.GvMap.back()) {
            long v0_1 = android.os.SystemClock.elapsedRealtime();
            if ((v0_1 - this.bk) >= 2000) {
                this.bk = v0_1;
                android.widget.Toast.makeText(this, "Press back again to exit", 0).show();
                return;
            } else {
                this.finish();
                return;
            }
        } else {
            return;
        }
    }

    public void onConfigurationChanged(android.content.res.Configuration p1)
    {
        super.onConfigurationChanged(p1);
        this.j1();
        this.s = 0;
        this.P1();
        this.setContentView(this.p0());
        this.P1();
        this.R1();
        return;
    }

    protected void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new mod.goggleview.UpdChk(this, 7), 1500);
        mod.goggleview.WifiTune.load(this);
        mod.goggleview.RamClean.run(this);
        this.getWindow().addFlags(128);
        this.a = ((android.hardware.usb.UsbManager) this.getSystemService("usb"));
        this.e = new mod.goggleview.m(new mod.goggleview.MainActivity$c(this), "phone-h264-decoder", mod.goggleview.d$a.a);
        this.f = new mod.goggleview.m(new mod.goggleview.MainActivity$d(this), "hdmi-h264-decoder", mod.goggleview.d$a.b);
        this.b = new mod.goggleview.K(this, new mod.goggleview.MainActivity$e(this));
        this.c = new mod.goggleview.I(this, new mod.goggleview.MainActivity$f(this));
        this.d = new mod.goggleview.j(this.c, new a.v(this));
        this.g = new mod.goggleview.g(this, new mod.goggleview.MainActivity$g(this));
        this.setContentView(this.p0());
        this.t1();
        this.g.s(1);
        this.g.v();
        this.R1();
        new mod.goggleview.WifiRx(this).start();
        mod.goggleview.RtmpIn.start(this);
        if (!this.C0(this.getIntent())) {
            this.o0();
        }
        return;
    }

    protected void onDestroy()
    {
        mod.goggleview.RepPop.exitClean(this);
        mod.goggleview.WebRtcGlue.destroy();
        mod.goggleview.WifiRx.shutdown();
        if (this.isFinishing()) {
            mod.goggleview.RtmpIn.offAll(this);
        }
        mod.goggleview.RtmpIn.stop();
        this.W = 1;
        this.j.removeCallbacksAndMessages(0);
        this.o.d();
        if (this.O) {
            this.unregisterReceiver(this.Y);
            this.O = 0;
        }
        this.M1();
        this.b.close();
        this.c.close();
        this.g.close();
        this.e.close();
        this.f.close();
        super.onDestroy();
        return;
    }

    protected void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.setIntent(p3);
        if (!this.C0(p3)) {
            this.D1(500);
        }
        return;
    }

    protected void onPause()
    {
        this.L1();
        super.onPause();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        mod.goggleview.WaitFeed.resume();
        this.j1();
        this.J1();
        if (!this.P0()) {
            this.D1(500);
        }
        return;
    }

    public void rtmpBr(double p3)
    {
        this.T = p3;
        this.runOnUiThread(new mod.goggleview.MainActivity$Br(this));
        return;
    }

    public void rtmpBrUi()
    {
        if (!this.W) {
            this.R1();
        }
        return;
    }

    public void rtmpCam(String p4)
    {
        this.camTxt = p4;
        this.camAt = android.os.SystemClock.elapsedRealtime();
        this.runOnUiThread(new mod.goggleview.MainActivity$Br(this));
        return;
    }

    public void rtmpEnd()
    {
        this.runOnUiThread(new mod.goggleview.MainActivity$RtmpEnd(this));
        return;
    }

    void rtmpEnd0()
    {
        if (this.rtmpLive) {
            this.rtmpLive = 0;
            String v0_5 = this.c;
            if ((v0_5 == null) || (!v0_5.isOpen())) {
                String v0_7 = this.b;
                if ((v0_7 == null) || (!v0_7.isOpen())) {
                    this.rtmpAt = 0;
                    this.brAt = 0;
                    this.brBytes = 0;
                    this.E0("Waiting");
                }
            }
        }
        return;
    }

    public void rtmpNal(byte[] p9)
    {
        boolean v0_0 = android.os.SystemClock.elapsedRealtime();
        this.rtmpAt = v0_0;
        mod.goggleview.m.rtmpMs = v0_0;
        this.rtmpLive = 1;
        double v2_5 = (this.brBytes + ((long) p9.length));
        this.brBytes = v2_5;
        long v4_0 = this.brAt;
        if (v4_0 != 0) {
            long v4_1 = (v0_0 - v4_0);
            if (v4_1 >= 1000) {
                double v2_2 = ((((double) v2_5) * 4620693217682128896) / (((double) v4_1) * 4652007308841189376));
                this.brBytes = 0;
                this.brAt = v0_0;
                this.rtmpBr(v2_2);
            }
        } else {
            this.brAt = v0_0;
        }
        if (!this.W) {
            this.v0();
            this.T0(p9);
        }
        return;
    }

    public void wfRefresh()
    {
        this.U1();
        return;
    }

    public String wifiDec()
    {
        String v0_0 = this.e;
        if (v0_0 == null) {
            return "Dec: none";
        } else {
            return v0_0.stat();
        }
    }

    public void wifiFeed(byte[] p3, int p4)
    {
        mod.goggleview.RblDl.wifiNow();
        this.wifiSrc = 1;
        this.rtmpLive = 0;
        if (!this.W) {
            this.q1(p3, 0, p4);
        }
        return;
    }

    public void wifiForce()
    {
        mod.goggleview.m v0_0 = this.e;
        if (v0_0 != null) {
            v0_0.wifiForce();
        }
        mod.goggleview.m v0_1 = this.f;
        if (v0_1 != null) {
            v0_1.wifiForce();
        }
        return;
    }

    public boolean wifiLive()
    {
        return this.I0().equals("Source: DJI Goggles 3 (Wi-Fi)");
    }

    public void wifiPost(Runnable p1)
    {
        this.B1(p1);
        return;
    }

    public void wifiUi(int p3)
    {
        this.wifiSrc = 1;
        if (p3 != 1) {
            this.wifiSrc = 0;
            this.E0("Waiting");
            return;
        } else {
            this.S1(mod.goggleview.WifiRx.gvRate());
            return;
        }
    }
}
