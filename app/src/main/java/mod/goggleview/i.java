package mod.goggleview;
public final class I implements java.lang.AutoCloseable {
    private final android.hardware.usb.UsbManager a;
    private final mod.goggleview.I$a b;
    private volatile boolean c;
    private volatile int d;
    private android.hardware.usb.UsbAccessory e;
    private android.os.ParcelFileDescriptor f;
    private java.io.FileInputStream g;
    private java.io.FileOutputStream h;
    private Thread i;
    private final android.content.Context ig;

    public I(android.content.Context p2, mod.goggleview.I$a p3)
    {
        this.ig = p2.getApplicationContext();
        this.a = ((android.hardware.usb.UsbManager) p2.getSystemService("usb"));
        this.b = p3;
        return;
    }

    public static synthetic void a(mod.goggleview.I p0, int p1, java.io.FileInputStream p2)
    {
        p0.f(p1, p2);
        return;
    }

    private static void b(AutoCloseable p0)
    {
        if (p0 != null) {
            try {
                a.A.a(p0);
            } catch (Exception) {
            }
            return;
        } else {
            return;
        }
    }

    private boolean d(int p3, java.io.FileInputStream p4)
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

    private static void e(Thread p2)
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

    private synthetic void f(int p1, java.io.FileInputStream p2)
    {
        this.k(p1, p2);
        return;
    }

    private boolean g(int p3, java.io.FileInputStream p4)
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

    private void h(String p2, Throwable p3)
    {
        mod.goggleview.I$a v0 = this.b;
        if (v0 != null) {
            v0.c(p2, p3);
        }
        return;
    }

    private void i(String p2)
    {
        mod.goggleview.I$a v0 = this.b;
        if (v0 != null) {
            v0.a(p2);
        }
        return;
    }

    private void k(int p12, java.io.FileInputStream p13)
    {
        String v0_1 = new byte[65536];
        long v1_1 = android.os.SystemClock.elapsedRealtime();
        long v3 = 0;
        while ((this.c) && (p12 == this.d)) {
            long v5_0 = p13.read(v0_1);
            if (this.d(p12, p13)) {
                if (v5_0 <= 0) {
                    if (v5_0 < 0) {
                        if (!this.g(p12, p13)) {
                            break;
                        }
                        this.h("USB accessory stream ended", 0);
                        return;
                    }
                } else {
                    v3 += ((long) v5_0);
                    mod.goggleview.GvGogWifi.rx(v0_1, v5_0);
                    mod.goggleview.I$a v6_2 = this.b;
                    if (v6_2 != null) {
                        v6_2.b(v0_1, v5_0);
                    }
                    if (!this.d(p12, p13)) {
                        break;
                    }
                }
                long v5_2 = android.os.SystemClock.elapsedRealtime();
                if ((v5_2 - v1_1) > 2000) {
                    if (this.d(p12, p13)) {
                        long v1_4 = new StringBuilder();
                        v1_4.append("USB accessory receiving ");
                        v1_4.append(v3);
                        v1_4.append(" bytes");
                        this.i(v1_4.toString());
                        v1_1 = v5_2;
                    } else {
                        break;
                    }
                }
            } else {
                break;
            }
        }
        return;
    }

    public declared_synchronized android.hardware.usb.UsbAccessory c()
    {
        return this.e;
    }

    public void close()
    {
        this.c = 0;
        this.d = (this.d + 1);
        Throwable v0_4 = this.i;
        java.io.FileInputStream v1 = this.g;
        java.io.FileOutputStream v2 = this.h;
        android.os.ParcelFileDescriptor v3 = this.f;
        this.i = 0;
        this.g = 0;
        this.h = 0;
        this.f = 0;
        this.e = 0;
        mod.goggleview.I.b(v1);
        mod.goggleview.I.b(v2);
        mod.goggleview.I.b(v3);
        if (v0_4 != null) {
            v0_4.interrupt();
            mod.goggleview.I.e(v0_4);
        }
        return;
    }

    public declared_synchronized boolean isOpen()
    {
        if ((!this.c) || (this.h == null)) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    public declared_synchronized void j(android.hardware.usb.UsbAccessory p5)
    {
        this.close();
        if (mod.goggleview.IntegrityGuard.valid(this.ig)) {
            this.e = p5;
            try {
                String v1_9 = this.a.openAccessory(p5);
                this.f = v1_9;
            } catch (String v5_1) {
                this.e = 0;
                this.h("USB accessory is no longer available.", v5_1);
                return;
            } catch (String v5_1) {
                this.e = 0;
                this.h("USB accessory is no longer available.", v5_1);
                return;
            }
            if (v1_9 != null) {
                this.g = new java.io.FileInputStream(this.f.getFileDescriptor());
                this.h = new java.io.FileOutputStream(this.f.getFileDescriptor());
                this.c = 1;
                String v1_5 = (this.d + 1);
                this.d = v1_5;
                Thread v2_1 = new Thread(new a.C(this, v1_5, this.g), "usb-accessory-video-source");
                this.i = v2_1;
                v2_1.start();
                String v0_11 = new StringBuilder();
                v0_11.append("USB accessory opened ");
                v0_11.append(mod.goggleview.k.e(p5));
                this.i(v0_11.toString());
                return;
            } else {
                this.e = 0;
                this.h("Unable to open USB accessory. Permission may be missing.", 0);
                return;
            }
        } else {
            this.h("Unable to open USB accessory. Permission may be missing.", 0);
            return;
        }
    }

    public boolean l(byte[] p7, boolean p8)
    {
        try {
            java.io.FileOutputStream v0 = this.h;
        } catch (String v7_7) {
            throw v7_7;
        }
        if ((this.c) && ((p7 != null) && (p7.length != 0))) {
            if (v0 != null) {
                int v1_2 = this.d;
                int v3 = 1;
                try {
                    v0.write(p7);
                } catch (String v7_5) {
                    if (this.d != v1_2) {
                        v3 = 0;
                    } else {
                        if (v0 != this.h) {
                        } else {
                            this.c = 0;
                        }
                    }
                    if (v3 != 0) {
                        this.h("USB accessory write failed", v7_5);
                    }
                    return 0;
                } catch (String v7_5) {
                }
                if ((!this.c) || ((this.d != v1_2) || (this.h != v0))) {
                    int v4_3 = 0;
                } else {
                    v4_3 = 1;
                }
                if ((p8 == null) || (v4_3 == 0)) {
                    return v4_3;
                } else {
                    String v8_2 = new StringBuilder();
                    v8_2.append("USB accessory wrote ");
                    v8_2.append(p7.length);
                    v8_2.append(" bytes");
                    this.i(v8_2.toString());
                    return v4_3;
                }
            } else {
            }
        }
        return 0;
    }
}
