package mod.goggleview;
public final class K implements java.lang.AutoCloseable {
    private final android.hardware.usb.UsbManager a;
    private final mod.goggleview.K$a b;
    private volatile boolean c;
    private volatile int d;
    private android.hardware.usb.UsbDevice e;
    private a.F f;
    private android.hardware.usb.UsbDeviceConnection g;
    private mod.goggleview.k$a h;
    private Thread i;
    private final android.content.Context ig;

    public K(android.content.Context p2, mod.goggleview.K$a p3)
    {
        this.ig = p2.getApplicationContext();
        this.f = a.F.c;
        this.a = ((android.hardware.usb.UsbManager) p2.getSystemService("usb"));
        this.b = p3;
        return;
    }

    public static synthetic void a(mod.goggleview.K p0, int p1, android.hardware.usb.UsbDeviceConnection p2, mod.goggleview.k$a p3)
    {
        p0.e(p1, p2, p3);
        return;
    }

    private boolean c(int p3, android.hardware.usb.UsbDeviceConnection p4)
    {
        int v1 = 0;
        if ((this.c) && (p3 == this.d)) {
            if ((this.c) && ((p3 == this.d) && (this.g == p4))) {
                v1 = 1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    private static void d(Thread p2)
    {
        if (p2 != Thread.currentThread()) {
            try {
                p2.join(1500);
                return;
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                return;
            }
        } else {
            return;
        }
    }

    private synthetic void e(int p1, android.hardware.usb.UsbDeviceConnection p2, mod.goggleview.k$a p3)
    {
        this.j(p1, p2, p3);
        return;
    }

    private boolean f(int p3, android.hardware.usb.UsbDeviceConnection p4)
    {
        if (p3 == this.d) {
            if (p3 == this.d) {
                if (this.g == p4) {
                    this.c = 0;
                    return 1;
                } else {
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private void g(String p2, Throwable p3)
    {
        mod.goggleview.K$a v0 = this.b;
        if (v0 != null) {
            v0.b(p2, p3);
        }
        return;
    }

    private void h(String p2)
    {
        mod.goggleview.K$a v0 = this.b;
        if (v0 != null) {
            v0.c(p2);
        }
        return;
    }

    private void j(int p23, android.hardware.usb.UsbDeviceConnection p24, mod.goggleview.k$a p25)
    {
        String v1_0 = this;
        String v0_0 = 65536;
        byte[] v2 = new byte[65536];
        long v3_1 = android.os.SystemClock.elapsedRealtime();
        long v13_1 = v3_1;
        long v7 = 0;
        long v9_6 = 0;
        long v11_2 = 0;
        while (this.c(p23, p24)) {
            try {
                long v18 = v3_1;
                try {
                    void v4_0 = p24.bulkTransfer(p25.b, v2, v0_0, 1000);
                } catch (String v0_1) {
                    if (!this.f(p23, p24)) {
                        break;
                    }
                    v1_0.g("USB read failed", v0_1);
                    break;
                }
                if (!this.c(p23, p24)) {
                    break;
                }
                long v5_2 = android.os.SystemClock.elapsedRealtime();
                if (v4_0 > 0) {
                    v7 += ((long) v4_0);
                    long v11_1 = v1_0.b;
                    if (v11_1 != 0) {
                        v11_1.a(v2, v4_0);
                    }
                    if (!this.c(p23, p24)) {
                        break;
                    }
                    v11_2 = v5_2;
                }
                void v4_3;
                String v0_2 = (v5_2 - v13_1);
                if (v0_2 < 2000) {
                    v4_3 = this;
                } else {
                    String v0_7;
                    long v9_5 = (((((double) Math.max(0, (v7 - v9_6))) * 4620693217682128896) / ((double) Math.max(1, v0_2))) / 4652007308841189376);
                    if (v11_2 <= 0) {
                        v0_7 = v18;
                    } else {
                        v0_7 = v11_2;
                    }
                    String v0_9 = Math.max(0, (v5_2 - v0_7));
                    long v13_3 = this.b;
                    if (v13_3 != 0) {
                        v13_3.d(v9_5, v0_9);
                    }
                    if (!this.c(p23, p24)) {
                        break;
                    }
                    String v0_11;
                    if (v0_9 >= 1500) {
                        v0_11 = "USB waiting for video";
                    } else {
                        String v0_13 = new StringBuilder();
                        v0_13.append("USB receiving ");
                        v0_13.append(v7);
                        v0_13.append(" bytes");
                        v0_11 = v0_13.toString();
                    }
                    v4_3 = this.h(v0_11);
                    v13_1 = v5_2;
                    v9_6 = v7;
                }
                v1_0 = v4_3;
                v3_1 = v18;
                v0_0 = 65536;
            } catch (String v0_1) {
            }
        }
        return;
    }

    public declared_synchronized android.hardware.usb.UsbDevice b()
    {
        return this.e;
    }

    public void close()
    {
        this.c = 0;
        this.d = (this.d + 1);
        Throwable v0_4 = this.i;
        android.hardware.usb.UsbDeviceConnection v1 = this.g;
        android.hardware.usb.UsbInterface v2_1 = this.h;
        this.i = 0;
        this.g = 0;
        this.h = 0;
        this.e = 0;
        try {
            if (v1 != null) {
                if (v2_1 != null) {
                    v1.releaseInterface(v2_1.a);
                }
                v1.close();
            }
        } catch (RuntimeException) {
        }
        if (v0_4 != null) {
            v0_4.interrupt();
            mod.goggleview.K.d(v0_4);
        }
        return;
    }

    public declared_synchronized void i(android.hardware.usb.UsbDevice p5, a.F p6)
    {
        this.close();
        if (mod.goggleview.IntegrityGuard.valid(this.ig)) {
            this.e = p5;
            this.f = p6;
            StringBuilder v6_14 = mod.goggleview.k.u(p5, p6);
            this.h = v6_14;
            if (v6_14 != null) {
                StringBuilder v6_2 = this.a.openDevice(p5);
                this.g = v6_2;
                if (v6_2 != null) {
                    if (v6_2.claimInterface(this.h.a, 1)) {
                        this.c = 1;
                        StringBuilder v6_5 = (this.d + 1);
                        this.d = v6_5;
                        Thread v2_2 = new Thread(new a.E(this, v6_5, this.g, this.h), "usb-video-source");
                        this.i = v2_2;
                        v2_2.start();
                        StringBuilder v6_8 = new StringBuilder();
                        v6_8.append("USB opened ");
                        v6_8.append(mod.goggleview.k.f(p5));
                        v6_8.append(" ");
                        v6_8.append(this.f.c());
                        v6_8.append(" ");
                        v6_8.append(mod.goggleview.k.g(this.h));
                        this.h(v6_8.toString());
                        return;
                    } else {
                        String v5_11 = new StringBuilder();
                        v5_11.append("Unable to claim USB interface ");
                        v5_11.append(this.h.a.getId());
                        this.g(v5_11.toString(), 0);
                        this.close();
                        return;
                    }
                } else {
                    this.e = 0;
                    this.h = 0;
                    this.g("Unable to open USB device. Permission may be missing.", 0);
                    return;
                }
            } else {
                this.e = 0;
                StringBuilder v6_15 = new StringBuilder();
                v6_15.append("USB device has no bulk-in endpoint: ");
                v6_15.append(mod.goggleview.k.f(p5));
                this.g(v6_15.toString(), 0);
                return;
            }
        } else {
            mod.goggleview.k$a v1_5 = new StringBuilder();
            v1_5.append("USB device has no bulk-in endpoint: ");
            v1_5.append(mod.goggleview.k.f(p5));
            this.g(v1_5.toString(), 0);
            return;
        }
    }

    public declared_synchronized boolean isOpen()
    {
        if ((!this.c) || (this.g == null)) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }
}
