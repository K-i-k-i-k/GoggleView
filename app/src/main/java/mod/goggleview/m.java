package mod.goggleview;
public final class m implements java.lang.AutoCloseable {
    public static volatile long rtmpMs;
    private volatile long A;
    private volatile long B;
    private volatile long C;
    private final java.util.concurrent.atomic.AtomicBoolean D;
    private final Object a;
    private final mod.goggleview.m$a b;
    private final mod.goggleview.d c;
    private final mod.goggleview.a d;
    private final java.util.concurrent.LinkedBlockingQueue e;
    private final android.media.MediaCodec$BufferInfo f;
    private final Thread g;
    private long gvB;
    private long gvFl;
    private long gvGap;
    private int gvK;
    private long gvLast;
    private int gvN;
    private long gvT0;
    private volatile boolean h;
    private android.view.Surface i;
    private android.media.MediaCodec j;
    private final java.util.concurrent.atomic.AtomicLong k;
    private final java.util.concurrent.atomic.AtomicLong l;
    private final java.util.concurrent.atomic.AtomicLong m;
    private final java.util.concurrent.atomic.AtomicLong n;
    private final java.util.concurrent.atomic.AtomicBoolean o;
    private long p;
    private byte[] q;
    private byte[] r;
    private volatile byte[] s;
    private volatile byte[] t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private volatile long z;

    public m(mod.goggleview.m$a p4, String p5, mod.goggleview.d$a p6)
    {
        this.a = new Object();
        this.d = new mod.goggleview.a();
        this.f = new android.media.MediaCodec$BufferInfo();
        this.h = 1;
        this.k = new java.util.concurrent.atomic.AtomicLong();
        this.l = new java.util.concurrent.atomic.AtomicLong();
        this.m = new java.util.concurrent.atomic.AtomicLong();
        this.n = new java.util.concurrent.atomic.AtomicLong();
        this.o = new java.util.concurrent.atomic.AtomicBoolean();
        this.w = 1;
        this.C = -1;
        this.D = new java.util.concurrent.atomic.AtomicBoolean(1);
        this.b = p4;
        Thread v4_2 = new mod.goggleview.d(p6);
        this.c = v4_2;
        this.e = new java.util.concurrent.LinkedBlockingQueue(v4_2.b());
        Thread v4_5 = new Thread(new a.j(this), p5);
        this.g = v4_5;
        v4_5.start();
        return;
    }

    private void A()
    {
        this.x();
        if (this.h) {
            int v1_6 = this.i;
            if ((v1_6 != 0) && (v1_6.isValid())) {
                if ((this.u) && (this.v)) {
                    int v1_2 = this.q;
                    if ((v1_2 != 0) && (this.r != null)) {
                        String v2_2;
                        int v1_3 = mod.goggleview.l.b(v1_2);
                        if (v1_3 != 0) {
                            v2_2 = v1_3.b();
                        } else {
                            v2_2 = 3840;
                        }
                        int v1_5;
                        if (v1_3 != 0) {
                            v1_5 = v1_3.a();
                        } else {
                            v1_5 = 2160;
                        }
                        android.media.MediaCodec v3_2 = android.media.MediaFormat.createVideoFormat("video/avc", v2_2, v1_5);
                        v3_2.setInteger("max-input-size", 8388608);
                        int v5_1 = this.q;
                        v3_2.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(java.util.Arrays.copyOf(v5_1, v5_1.length)));
                        int v5_4 = this.r;
                        v3_2.setByteBuffer("csd-1", java.nio.ByteBuffer.wrap(java.util.Arrays.copyOf(v5_4, v5_4.length)));
                        int v4_3 = android.os.Build$VERSION.SDK_INT;
                        if ((v4_3 >= 30) && (!this.c.a())) {
                            v3_2.setInteger("low-latency", 1);
                        }
                        if (!this.c.a()) {
                            v3_2.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
                        }
                        v3_2.setInteger("priority", 0);
                        v3_2.setInteger("operating-rate", 120);
                        v3_2.setInteger("frame-rate", 60);
                        android.os.Bundle v0_7 = android.media.MediaCodec.createDecoderByType("video/avc");
                        this.j = v0_7;
                        v0_7.configure(v3_2, this.i, 0, 0);
                        this.j.start();
                        android.os.Bundle v0_9 = this.q;
                        this.s = java.util.Arrays.copyOf(v0_9, v0_9.length);
                        android.os.Bundle v0_11 = this.r;
                        this.t = java.util.Arrays.copyOf(v0_11, v0_11.length);
                        if ((v4_3 >= 30) && (!this.c.a())) {
                            android.os.Bundle v0_16 = new android.os.Bundle();
                            v0_16.putInt("low-latency", 1);
                            this.j.setParameters(v0_16);
                        }
                        android.os.Bundle v0_2 = new StringBuilder();
                        v0_2.append("Decoder ready ");
                        v0_2.append(v2_2);
                        v0_2.append("x");
                        v0_2.append(v1_5);
                        this.r(v0_2.toString());
                        return;
                    }
                }
                this.r("Waiting for H.264 parameter sets");
                return;
            } else {
                this.r("Waiting for video surface");
                return;
            }
        }
        return;
    }

    private void B()
    {
        this.C = -1;
        this.D.set(1);
        this.q(this.z);
        return;
    }

    private void C()
    {
        this.k.set(0);
        this.l.set(0);
        this.m.set(0);
        this.n.set(0);
        this.A = 0;
        this.B = 0;
        return;
    }

    private declared_synchronized void E()
    {
        this.u = 0;
        this.v = 0;
        this.w = 1;
        this.q = 0;
        this.r = 0;
        this.p = 0;
        return;
    }

    private declared_synchronized void F()
    {
        long v0_3;
        int v1 = 0;
        if (this.q == null) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        this.u = v0_3;
        if ((v0_3 != 0) && (this.r != null)) {
            v1 = 1;
        }
        this.v = v1;
        this.w = 1;
        this.p = 0;
        return;
    }

    private declared_synchronized void G()
    {
        java.util.concurrent.LinkedBlockingQueue v0_0 = this.i;
        if ((v0_0 != null) && ((v0_0.isValid()) && (this.u))) {
            if (this.v) {
                long v7 = (android.os.SystemClock.elapsedRealtimeNanos() / 1000);
                byte[] v1_0 = this.q;
                this.e.offer(new mod.goggleview.m$c(java.util.Arrays.copyOf(v1_0, v1_0.length), 7, v7, this.z, 0));
                byte[] v1_1 = this.r;
                this.e.offer(new mod.goggleview.m$c(java.util.Arrays.copyOf(v1_1, v1_1.length), 8, v7, this.z, 0));
                return;
            } else {
            }
        }
        return;
    }

    private boolean I(byte[] p4, int p5)
    {
        if (p5 != 7) {
            if (p5 != 8) {
                if ((this.u) && (this.v)) {
                    if (p5 != 5) {
                        if (!this.w) {
                            if ((p5 != 1) && (p5 != 9)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        this.w = 0;
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                if (this.u) {
                    this.r = java.util.Arrays.copyOf(p4, p4.length);
                    this.v = 1;
                    return 1;
                } else {
                    return 0;
                }
            }
        } else {
            boolean v0_1 = this.q;
            if ((!v0_1) || (!java.util.Arrays.equals(p4, v0_1))) {
                this.q = java.util.Arrays.copyOf(p4, p4.length);
                this.r = 0;
                this.u = 1;
                this.v = 0;
                this.w = 1;
                return 1;
            } else {
                return 1;
            }
        }
    }

    private static int J(byte[] p6)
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

    public static synthetic void a(mod.goggleview.m p0)
    {
        p0.f();
        return;
    }

    private void b()
    {
        if (this.o.getAndSet(0)) {
            try {
                this.A();
                return;
            } catch (Throwable v1_1) {
                throw v1_1;
            }
        } else {
            return;
        }
    }

    private declared_synchronized void d(String p6)
    {
        if (!this.y) {
            StringBuilder v0_4 = this.e.size();
            this.e.clear();
            this.z = (this.z + 1);
            this.m.addAndGet(((long) v0_4));
            this.B();
            this.n.incrementAndGet();
            this.w = 1;
            this.x = 1;
            this.y = 1;
            this.A = 0;
            this.B = 0;
            if (!"queue full".equals(p6)) {
                this.o.set(1);
            }
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("Decoder waiting for IDR after ");
            v0_3.append(p6);
            this.r(v0_3.toString());
            return;
        } else {
            return;
        }
    }

    private void e(long p8)
    {
        this.gvFl = p8;
        int v0_1 = this.e.size();
        int v2 = 1;
        if (!this.y) {
            this.e.clear();
            this.z = (this.z + 1);
            this.m.addAndGet(((long) v0_1));
            this.B();
            this.n.incrementAndGet();
        }
        long v1_3;
        if (this.q == null) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        this.u = v1_3;
        if ((v1_3 == 0) || (this.r == null)) {
            v2 = 0;
        }
        this.v = v2;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.A = 0;
        this.B = 0;
        this.G();
        this.y(v0_1, p8);
        return;
    }

    private void f()
    {
        while(true) {
            int v1_0 = 0;
            if (!this.h) {
                return;
            } else {
                try {
                    this.b();
                } catch (InterruptedException) {
                    if (this.h) {
                        Thread.currentThread().interrupt();
                    } else {
                        while (this.h) {
                        }
                    }
                    return;
                }
                if (v1_0 == 0) {
                    long v4_1 = 50;
                    if ((android.os.SystemClock.elapsedRealtime() - mod.goggleview.m.rtmpMs) < 1500) {
                        v4_1 = 2;
                    }
                    v1_0 = ((mod.goggleview.m$c) this.e.poll(v4_1, java.util.concurrent.TimeUnit.MILLISECONDS));
                }
                if (v1_0 != 0) {
                    if (mod.goggleview.m$c.c(v1_0) == this.z) {
                        java.util.concurrent.atomic.AtomicLong v2_8 = this.i(v1_0);
                        if (v2_8 != mod.goggleview.m$b.a) {
                            if (v2_8 == mod.goggleview.m$b.c) {
                                break;
                            }
                        } else {
                        }
                    } else {
                        this.m.incrementAndGet();
                    }
                } else {
                    this.h(0);
                }
                return;
            }
        }
        this.m.incrementAndGet();
        try {
            this.d("decoder discontinuity");
        } catch (InterruptedException) {
            v1_0 = 0;
        }
    }

    private long g()
    {
        long v0_0 = this.A;
        long v2 = this.B;
        if ((v0_0 > 0) && (v2 > 0)) {
            return Math.max(0, (v0_0 - v2));
        } else {
            return 0;
        }
    }

    private void gvDiag(long p11, byte[] p13)
    {
        if (mod.goggleview.m.n(p13) == 5) {
            this.gvK = (this.gvK + 1);
        }
        int v0_3 = (this.gvN + 1);
        this.gvN = v0_3;
        this.gvB = (this.gvB + ((long) p13.length));
        long v1_3 = this.gvLast;
        if (v1_3 != 0) {
            long v1_4 = (p11 - v1_3);
            if (v1_4 > this.gvGap) {
                this.gvGap = v1_4;
            }
        }
        this.gvLast = p11;
        long v1_5 = this.gvT0;
        if (v1_5 != 0) {
            long v1_6 = (p11 - v1_5);
            if (v1_6 >= 1000000) {
                String v6_2 = new StringBuilder();
                v6_2.append("diag win=");
                v6_2.append((v1_6 / 1000));
                v6_2.append("ms nal=");
                v6_2.append(v0_3);
                v6_2.append(" kbit=");
                v6_2.append(((this.gvB * 8) / 1000));
                v6_2.append(" idr=");
                v6_2.append(this.gvK);
                v6_2.append(" maxGapMs=");
                v6_2.append((this.gvGap / 1000));
                v6_2.append(" q=");
                v6_2.append(this.e.size());
                v6_2.append(" qAgeMs=");
                v6_2.append((this.u(p11) / 1000));
                v6_2.append(" decLagMs=");
                v6_2.append((this.g() / 1000));
                v6_2.append(" decIn=");
                v6_2.append(this.k.get());
                v6_2.append(" out=");
                v6_2.append(this.l.get());
                v6_2.append(" drop=");
                v6_2.append(this.m.get());
                android.util.Log.i("GVdec", v6_2.toString());
                this.gvN = 0;
                this.gvK = 0;
                this.gvB = 0;
                this.gvGap = 0;
                this.gvT0 = p11;
            }
            return;
        } else {
            this.gvT0 = p11;
            return;
        }
    }

    private void h(boolean p8)
    {
        try {
            String v1_0 = this.j;
        } catch (int v8_4) {
            throw v8_4;
        }
        if (v1_0 == null) {
            return;
        }
        do {
            int v2_10 = v1_0.dequeueOutputBuffer(this.f, 0);
            if (v2_10 < 0) {
                if (v2_10 != -2) {
                    if (v2_10 != -1) {
                        return;
                    } else {
                        return;
                    }
                } else {
                    int v2_0 = v1_0.getOutputFormat();
                    this.s(v2_0);
                    int v3_1 = new StringBuilder();
                    v3_1.append("Decoder output ");
                    v3_1.append(v2_0);
                    this.r(v3_1.toString());
                }
            } else {
                int v3_5;
                int v3_2 = this.f;
                if ((v3_2.size <= 0) || ((v3_2.flags & 2) != 0)) {
                    v3_5 = 0;
                } else {
                    v3_5 = 1;
                }
                v1_0.releaseOutputBuffer(v2_10, v3_5);
                if (v3_5 != 0) {
                    this.l.incrementAndGet();
                    this.B = this.f.presentationTimeUs;
                    int v2_6 = this.z;
                    this.C = v2_6;
                    if (this.D.compareAndSet(1, 0)) {
                        this.p(v2_6);
                    }
                }
            }
        } while(((this.f.flags & 4) == 0) && (p8 == 0));
        return;
    }

    private mod.goggleview.m$b i(mod.goggleview.m$c p11)
    {
        if (mod.goggleview.m$c.c(p11) == this.z) {
            int v2_6 = this.j;
            if (v2_6 != 0) {
                try {
                    String v3_0 = v2_6.dequeueInputBuffer(5000);
                    int v0_0 = 0;
                } catch (int v0_2) {
                    this.o("Decoder state changed while feeding H.264 data", v0_2);
                    return mod.goggleview.m$b.c;
                }
                if (v3_0 >= null) {
                    java.nio.ByteBuffer v9 = v2_6.getInputBuffer(v3_0);
                    long v6 = mod.goggleview.m$c.b(p11);
                    if (v9 != null) {
                        if (v9.capacity() >= mod.goggleview.m$c.a(p11).length) {
                            v9.clear();
                            v9.put(mod.goggleview.m$c.a(p11));
                            v2_6.queueInputBuffer(v3_0, 0, mod.goggleview.m$c.a(p11).length, v6, 0);
                            this.k.incrementAndGet();
                            if ((mod.goggleview.m$c.d(p11) == 1) || (mod.goggleview.m$c.d(p11) == 5)) {
                                this.A = v6;
                            }
                            this.h(0);
                            return mod.goggleview.m$b.a;
                        } else {
                        }
                    }
                    v2_6.queueInputBuffer(v3_0, 0, 0, v6, 0);
                    int v2_5 = new StringBuilder();
                    v2_5.append("Decoder input buffer too small nal=");
                    v2_5.append(mod.goggleview.m$c.a(p11).length);
                    v2_5.append(" capacity=");
                    if (v9 != null) {
                        v0_0 = v9.capacity();
                    } else {
                    }
                    v2_5.append(v0_0);
                    this.r(v2_5.toString());
                    return mod.goggleview.m$b.c;
                } else {
                    this.h(0);
                    return mod.goggleview.m$b.b;
                }
            } else {
                return mod.goggleview.m$b.a;
            }
        } else {
            return mod.goggleview.m$b.a;
        }
    }

    private static int j(android.media.MediaFormat p1, String p2, int p3)
    {
        try {
            if ((p1 != 0) && (p1.containsKey(p2))) {
                return p1.getInteger(p2);
            } else {
                return p3;
            }
        } catch (NullPointerException) {
            return p3;
        }
    }

    private void m()
    {
        if (this.g != Thread.currentThread()) {
            try {
                this.g.join(500);
                return;
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                return;
            }
        } else {
            return;
        }
    }

    private static int n(byte[] p2)
    {
        int v0 = mod.goggleview.m.J(p2);
        if ((v0 >= 0) && (v0 < p2.length)) {
            return (p2[v0] & 31);
        } else {
            return -1;
        }
    }

    private void o(String p3, Throwable p4)
    {
        android.util.Log.e("GVdec", String.valueOf(p3), p4);
        mod.goggleview.m$a v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.c(p3, p4);
        }
        return;
    }

    private void p(long p2)
    {
        mod.goggleview.m$a v0 = this.b;
        if (v0 != null) {
            v0.d(p2);
        }
        return;
    }

    private void q(long p2)
    {
        mod.goggleview.m$a v0 = this.b;
        if (v0 != null) {
            v0.a(p2);
        }
        return;
    }

    private void r(String p3)
    {
        android.util.Log.i("GVdec", String.valueOf(p3));
        mod.goggleview.m$a v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.b(p3);
        }
        return;
    }

    private void s(android.media.MediaFormat p10)
    {
        int v0_1 = mod.goggleview.m.j(p10, "width", 0);
        int v2_0 = mod.goggleview.m.j(p10, "height", 0);
        String v3_2 = mod.goggleview.m.j(p10, "crop-left", 0);
        int v4_1 = mod.goggleview.m.j(p10, "crop-right", -1);
        int v6_1 = mod.goggleview.m.j(p10, "crop-top", 0);
        int v5_1 = mod.goggleview.m.j(p10, "crop-bottom", -1);
        if ((v4_1 >= v3_2) && (v5_1 >= v6_1)) {
            v0_1 = ((v4_1 - v3_2) + 1);
            v2_0 = ((v5_1 - v6_1) + 1);
        }
        mod.goggleview.m$a v10_1 = mod.goggleview.m.j(p10, "rotation-degrees", 0);
        if ((v10_1 == 90) || (v10_1 == 270)) {
            int v8 = v2_0;
            v2_0 = v0_1;
            v0_1 = v8;
        }
        mod.goggleview.m$a v10_2 = this.b;
        if ((v10_2 != null) && ((v0_1 > 0) && (v2_0 > 0))) {
            v10_2.e(v0_1, v2_0);
        }
        return;
    }

    private declared_synchronized void t(byte[] p13)
    {
        if (p13.length != 0) {
            int v3 = mod.goggleview.m.n(p13);
            if (v3 > 0) {
                if (this.I(p13, v3)) {
                    if ((v3 == 7) || (v3 == 8)) {
                        this.z();
                    }
                    long v4_1 = (android.os.SystemClock.elapsedRealtimeNanos() / 1000);
                    this.gvDiag(v4_1, p13);
                    boolean v0_4 = this.c.d(this.e.size(), this.u(v4_1), this.g());
                    if ((v0_4) && ((v4_1 - this.gvFl) < 3000000)) {
                        v0_4 = 0;
                    }
                    // Both branches of the condition point to the same code.
                    // if ((android.os.SystemClock.elapsedRealtime() - mod.goggleview.m.rtmpMs) >= 1500) {
                        if (v0_4) {
                            this.x = 1;
                        }
                        if (this.c.c(this.x, v3)) {
                            this.e(v4_1);
                        }
                        if (!this.e.offer(new mod.goggleview.m$c(p13, v3, v4_1, this.z, 0))) {
                            this.d("queue full");
                            if ((v3 != 5) || ((!this.u) || (!this.v))) {
                                this.m.incrementAndGet();
                            } else {
                                this.w = 0;
                                this.e(v4_1);
                                this.e.offer(new mod.goggleview.m$c(p13, v3, v4_1, this.z, 0));
                            }
                            return;
                        } else {
                            return;
                        }
                    // }
                } else {
                    this.m.incrementAndGet();
                    return;
                }
            } else {
                this.m.incrementAndGet();
                return;
            }
        } else {
            return;
        }
    }

    private long u(long p6)
    {
        mod.goggleview.m$c v0_2 = ((mod.goggleview.m$c) this.e.peek());
        if (v0_2 != null) {
            return Math.max(0, (p6 - mod.goggleview.m$c.b(v0_2)));
        } else {
            return 0;
        }
    }

    private void x()
    {
        android.media.MediaCodec v0 = this.j;
        this.j = 0;
        this.s = 0;
        this.t = 0;
        try {
            if (v0 != null) {
                v0.stop();
                v0.release();
            }
        } catch (RuntimeException) {
        }
        return;
    }

    private void y(int p5, long p6)
    {
        StringBuilder v6_1 = (p6 / 1000);
        if ((v6_1 - this.p) >= 2000) {
            this.p = v6_1;
            StringBuilder v6_3 = new StringBuilder();
            v6_3.append("Decoder catch-up droppedQueued=");
            v6_3.append(p5);
            v6_3.append(" pending=");
            v6_3.append(this.e.size());
            v6_3.append(" flushes=");
            v6_3.append(this.n.get());
            this.r(v6_3.toString());
        }
        return;
    }

    private void z()
    {
        if ((this.u) && ((this.v) && ((this.q != null) && ((this.r != null) && ((!java.util.Arrays.equals(this.q, this.s)) || (!java.util.Arrays.equals(this.r, this.t))))))) {
            this.o.set(1);
        }
        return;
    }

    public void D()
    {
        if (this.h) {
            this.d.f();
            this.e.clear();
            this.z = (this.z + 1);
            this.x = 0;
            this.B();
            this.y = 0;
            this.o.set(0);
            this.E();
            this.C();
            this.A();
            return;
        } else {
            return;
        }
    }

    public void H(android.view.Surface p6)
    {
        if (this.h) {
            this.i = p6;
            this.d.f();
            this.e.clear();
            this.z = (this.z + 1);
            this.x = 0;
            this.B();
            this.y = 0;
            this.o.set(0);
            this.F();
            this.C();
            this.A();
            this.G();
            return;
        } else {
            return;
        }
    }

    public mod.goggleview.e K()
    {
        return new mod.goggleview.e(this.k.get(), this.l.get(), this.m.get(), this.e.size(), this.n.get());
    }

    public void L()
    {
        try {
            this.d.f();
            this.e.clear();
            this.z = (this.z + 1);
            this.x = 0;
            this.B();
            this.y = 0;
            this.o.set(0);
            this.E();
            this.C();
            this.x();
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public void c()
    {
        try {
            this.C = -1;
            this.D.set(1);
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    public void close()
    {
        this.h = 0;
        this.g.interrupt();
        this.m();
        try {
            this.x();
            this.i = 0;
            return;
        } catch (Throwable v1_0) {
            throw v1_0;
        }
    }

    public boolean k(long p3)
    {
        if ((!this.l(p3)) || (p3 != this.C)) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean l(long p3)
    {
        if (p3 != this.z) {
            return 0;
        } else {
            return 1;
        }
    }

    public String stat()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("Dec in=");
        v0_1.append(this.k.get());
        v0_1.append(" out=");
        v0_1.append(this.l.get());
        v0_1.append(" drop=");
        v0_1.append(this.m.get());
        v0_1.append(" flush=");
        v0_1.append(this.n.get());
        v0_1.append(" q=");
        v0_1.append(this.e.size());
        return v0_1.toString();
    }

    public declared_synchronized void v(byte[] p4)
    {
        if ((this.h) && (p4 != null)) {
            if (p4.length != 0) {
                int v0_5 = mod.goggleview.m.n(p4);
                if (v0_5 != 7) {
                    if ((v0_5 == 8) && (this.q != null)) {
                        this.r = java.util.Arrays.copyOf(p4, p4.length);
                        this.u = 1;
                        this.v = 1;
                    }
                } else {
                    this.q = java.util.Arrays.copyOf(p4, p4.length);
                    this.r = 0;
                    this.u = 1;
                    this.v = 0;
                    this.w = 1;
                }
                return;
            } else {
            }
        }
        return;
    }

    public void w(byte[] p2)
    {
        if ((this.h) && ((p2 != null) && (p2.length != 0))) {
            this.t(p2);
        }
        return;
    }

    public declared_synchronized void wifiForce()
    {
        if ((this.u) && (this.v)) {
            this.w = 0;
        }
        return;
    }
}
