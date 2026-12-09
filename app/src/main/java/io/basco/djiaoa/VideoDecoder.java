package io.basco.djiaoa;
public final class VideoDecoder {
    public static final io.basco.djiaoa.VideoDecoder$Companion Companion = None;
    private static final int NAL_IDR = 5;
    private static final int NAL_PPS = 8;
    private static final int NAL_SLICE = 1;
    private static final int NAL_SPS = 7;
    private static final byte[] START_CODE = None;
    private static final String TAG = "VideoDecoder";
    private final java.util.concurrent.LinkedBlockingQueue byteQueue;
    private android.media.MediaCodec codec;
    private volatile kotlin.jvm.functions.Function2 onVideoSize;
    private final java.util.concurrent.atomic.AtomicBoolean running;
    private final android.view.Surface surface;
    private Thread thread;
    private volatile int videoHeight;
    private volatile int videoWidth;

    public static synthetic void $r8$lambda$Z0Ck77Iv2nt58dX8XdrO68WM5pc(io.basco.djiaoa.VideoDecoder p0)
    {
        p0.loop();
        return;
    }

    static VideoDecoder()
    {
        io.basco.djiaoa.VideoDecoder.Companion = new io.basco.djiaoa.VideoDecoder$Companion(0);
        byte[] v0_3 = new byte[4];
        v0_3 = {0, 0, 0, 1};
        io.basco.djiaoa.VideoDecoder.START_CODE = v0_3;
        return;
    }

    public VideoDecoder(android.view.Surface p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "surface");
        this.surface = p2;
        this.byteQueue = new java.util.concurrent.LinkedBlockingQueue();
        this.running = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private final void drainOutput()
    {
        android.media.MediaCodec v0 = this.codec;
        if (v0 != null) {
            android.media.MediaCodec$BufferInfo v1_1 = new android.media.MediaCodec$BufferInfo();
            try {
                while(true) {
                    int v2_1 = v0.dequeueOutputBuffer(v1_1, 0);
                    v0.releaseOutputBuffer(v2_1, 1);
                }
            } catch (Throwable) {
                return;
            }
            if (v2_1 >= 0) {
            } else {
                if (v2_1 == -2) {
                    this.fmt(v0);
                }
            }
        }
        return;
    }

    private final void fmt(android.media.MediaCodec p6)
    {
        try {
            android.media.MediaFormat v0 = p6.getOutputFormat();
            Integer v2_2 = v0.getInteger("width");
            Integer v3_2 = v0.getInteger("height");
        } catch (Throwable) {
            return;
        }
        if ((v0.containsKey("crop-right")) && (v0.containsKey("crop-left"))) {
            v2_2 = ((v0.getInteger("crop-right") - v0.getInteger("crop-left")) + 1);
            v3_2 = ((v0.getInteger("crop-bottom") - v0.getInteger("crop-top")) + 1);
        }
        String v1_6 = this.onVideoSize;
        if (v1_6 == null) {
            return;
        } else {
            v1_6.invoke(Integer.valueOf(v2_2), Integer.valueOf(v3_2));
            return;
        }
    }

    private final boolean initCodec(byte[] p9, byte[] p10)
    {
        try {
            android.media.MediaFormat v4_1 = android.media.MediaFormat.createVideoFormat("video/avc", 1920, 1080);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "createVideoFormat(...)");
            int v6_0 = io.basco.djiaoa.VideoDecoder.Companion;
            v4_1.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(io.basco.djiaoa.VideoDecoder$Companion.access$withStartCode(v6_0, p9)));
            v4_1.setByteBuffer("csd-1", java.nio.ByteBuffer.wrap(io.basco.djiaoa.VideoDecoder$Companion.access$withStartCode(v6_0, p10)));
        } catch (String v9_1) {
            android.util.Log.e("VideoDecoder", "initCodec failed", v9_1);
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT >= 30) {
            v4_1.setInteger("low-latency", 1);
        }
        v4_1.setInteger("priority", 1);
        String v1_1 = android.media.MediaCodec.createDecoderByType("video/avc");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "createDecoderByType(...)");
        v1_1.configure(v4_1, this.surface, 0, 0);
        v1_1.start();
        this.codec = v1_1;
        android.util.Log.i("VideoDecoder", new StringBuilder("Decoder configured (SPS ").append(p9.length).append("B, PPS ").append(p10.length).append("B)").toString());
        return 1;
    }

    private final boolean initHevc(byte[] p7)
    {
        try {
            String v3_2 = android.media.MediaFormat.createVideoFormat("video/hevc", 1920, 1080);
            v3_2.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(p7));
        } catch (int v2_0) {
            android.util.Log.e("VideoDecoder", "initHevc failed", v2_0);
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT >= 30) {
            v3_2.setInteger("low-latency", 1);
        }
        v3_2.setInteger("priority", 1);
        v3_2.setInteger("max-input-size", 4194304);
        int v2_2 = android.media.MediaCodec.createDecoderByType("video/hevc");
        v2_2.configure(v3_2, this.surface, 0, 0);
        v2_2.start();
        this.codec = v2_2;
        android.util.Log.i("VideoDecoder", "Decoder configured (HEVC)");
        mod.goggleview.WebRtcGlue.hwant = 0;
        return 1;
    }

    private final void loop()
    {
        java.io.ByteArrayOutputStream v0_1 = new java.io.ByteArrayOutputStream();
        Integer v3_0 = 0;
        byte[] v4 = 0;
        boolean v5 = 0;
        int v6 = 0;
        while (this.running.get()) {
            try {
                java.util.Iterator v7_3 = ((byte[]) this.byteQueue.poll(50, java.util.concurrent.TimeUnit.MILLISECONDS));
            } catch (InterruptedException) {
                v7_3 = 0;
            }
            if (v7_3 != null) {
                v0_1.write(v7_3);
            }
            java.util.Iterator v7_4 = v0_1.toByteArray();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
            java.util.Iterator v7_5 = io.basco.djiaoa.VideoDecoder.Companion.extractNalUnits$capacitor_dji_aoa_release(v7_4);
            byte[] v8_3 = ((java.util.List) v7_5.component1());
            java.util.Iterator v7_7 = ((byte[]) v7_5.component2());
            v0_1.reset();
            v0_1.write(v7_7);
            java.util.Iterator v7_8 = v8_3.iterator();
            while (v7_8.hasNext()) {
                byte[] v8_6 = ((byte[]) v7_8.next());
                if (v8_6.length != 0) {
                    kotlin.jvm.functions.Function2 v9_3 = (v8_6[0] & 31);
                    int v11 = 1;
                    if ((v9_3 == 1) || (v9_3 == 5)) {
                        if ((!v5) && ((v3_0 != null) && (v4 != null))) {
                            v5 = this.initCodec(v3_0, v4);
                        }
                        if (v5) {
                            if (v9_3 == 5) {
                                v6 = 1;
                            }
                            if (v6 != 0) {
                                if (v9_3 != 5) {
                                    v11 = 0;
                                }
                                this.queueNal(v8_6, v11);
                            }
                        }
                    } else {
                        if (v9_3 == 7) {
                            Integer v3_2 = io.basco.djiaoa.H264Sps.INSTANCE.parse(v8_6);
                            try {
                                if ((v3_2 != null) && ((v3_2.getWidth() != this.videoWidth) || (v3_2.getHeight() != this.videoHeight))) {
                                    this.videoWidth = v3_2.getWidth();
                                    this.videoHeight = v3_2.getHeight();
                                    kotlin.jvm.functions.Function2 v9_8 = this.onVideoSize;
                                    if (v9_8 != null) {
                                        v9_8.invoke(Integer.valueOf(v3_2.getWidth()), Integer.valueOf(v3_2.getHeight()));
                                    }
                                }
                                v3_0 = v8_6;
                            } catch (Throwable) {
                            }
                        } else {
                            if (v9_3 == 8) {
                                v4 = v8_6;
                            } else {
                                if ((v5) && (v6 != 0)) {
                                    this.queueNal(v8_6, 0);
                                }
                            }
                        }
                    }
                }
            }
            this.drainOutput();
        }
        return;
    }

    private final void queueNal(byte[] p9, boolean p10)
    {
        android.media.MediaCodec v0 = this.codec;
        try {
            if (v0 != null) {
                try {
                    int v1_1 = v0.dequeueInputBuffer(10000);
                } catch (Throwable) {
                    v1_1 = -1;
                }
                if (v1_1 >= 0) {
                    try {
                        int v2_2 = v0.getInputBuffer(v1_1);
                    } catch (Throwable) {
                        v2_2 = 0;
                    }
                    if (v2_2 != 0) {
                        v2_2.clear();
                        int v3_0 = io.basco.djiaoa.VideoDecoder.START_CODE;
                        v2_2.put(v3_0);
                        v2_2.put(p9);
                        v0.queueInputBuffer(v1_1, 0, (v3_0.length + p9.length), (System.nanoTime() / ((long) 1000)), p10);
                    }
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    public final void close()
    {
        if (this.running.compareAndSet(1, 0)) {
            int v0_2 = this.thread;
            if (v0_2 != 0) {
                v0_2.interrupt();
            }
            this.thread = 0;
            android.media.MediaCodec v1_1 = this.codec;
        } else {
            return;
        }
    }

    public final void feed(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (!mod.goggleview.WebRtcGlue.au) {
            if (this.running.get()) {
                if (p2.length != 0) {
                    this.byteQueue.offer(p2);
                } else {
                    return;
                }
            }
            return;
        } else {
            if (!mod.goggleview.WebRtcGlue.hevc) {
                this.feedAu(p2);
                return;
            } else {
                this.feedHevc(p2);
                return;
            }
        }
    }

    public final void feedAu(byte[] p10)
    {
        int v8 = 0;
        try {
            if ((this.running.get()) && (p10.length != 0)) {
                android.media.MediaCodec v0_2 = this.codec;
                if (v0_2 == null) {
                    boolean v1_3 = mod.goggleview.WebRtcGlue.sps;
                    int v2_0 = mod.goggleview.WebRtcGlue.pps;
                    if ((!v1_3) || (v2_0 == 0)) {
                    } else {
                        int v3_1 = io.basco.djiaoa.H264Sps.INSTANCE.parse(v1_3);
                        try {
                            if (v3_1 != 0) {
                                Integer v4_0 = v3_1.getWidth();
                                this.videoWidth = v4_0;
                                Integer v5_0 = v3_1.getHeight();
                                this.videoHeight = v5_0;
                                kotlin.jvm.functions.Function2 v6_0 = this.onVideoSize;
                                if (v6_0 != null) {
                                    v6_0.invoke(Integer.valueOf(v4_0), Integer.valueOf(v5_0));
                                }
                            }
                        } catch (Throwable) {
                        }
                        if (!this.initCodec(v1_3, v2_0)) {
                        } else {
                            v0_2 = this.codec;
                            if (v0_2 == null) {
                            } else {
                                v8 = 1;
                            }
                        }
                    }
                }
                boolean v1_2 = v0_2.dequeueInputBuffer(10000);
                if (v1_2) {
                    int v2_1 = v0_2.getInputBuffer(v1_2);
                    if (v2_1 != 0) {
                        v2_1.clear();
                        v2_1.put(p10);
                        v0_2.queueInputBuffer(v1_2, 0, p10.length, (System.nanoTime() / ((long) 1000)), (mod.goggleview.util.AuJoin.flags(p10) | v8));
                    }
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    public final void feedHevc(byte[] p10)
    {
        try {
            if ((this.running.get()) && (p10.length != 0)) {
                android.media.MediaCodec v0_1 = this.codec;
                if (v0_1 == null) {
                    if (mod.goggleview.WebRtcGlue.hsync) {
                        boolean v1_0 = mod.goggleview.WebRtcGlue.hcsd;
                        if ((!v1_0) || (!this.initHevc(v1_0))) {
                        } else {
                            v0_1 = this.codec;
                            if (v0_1 == null) {
                            }
                        }
                    } else {
                        mod.goggleview.WebRtcGlue.hwant = 1;
                        return;
                    }
                }
                boolean v1_3 = v0_1.dequeueInputBuffer(10000);
                if (v1_3) {
                    int v2_0 = v0_1.getInputBuffer(v1_3);
                    if (v2_0 != 0) {
                        v2_0.clear();
                        v2_0.put(p10);
                        v0_1.queueInputBuffer(v1_3, 0, p10.length, (System.nanoTime() / ((long) 1000)), mod.goggleview.WebRtcGlue.fl);
                    }
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    public final kotlin.jvm.functions.Function2 getOnVideoSize()
    {
        return this.onVideoSize;
    }

    public final int getVideoHeight()
    {
        return this.videoHeight;
    }

    public final int getVideoWidth()
    {
        return this.videoWidth;
    }

    public final void setOnVideoSize(kotlin.jvm.functions.Function2 p1)
    {
        this.onVideoSize = p1;
        return;
    }

    public final void start()
    {
        if (this.running.compareAndSet(0, 1)) {
            Thread v0_1 = new Thread(new io.basco.djiaoa.VideoDecoder$$ExternalSyntheticLambda0(this), "VideoDecoder");
            v0_1.setDaemon(1);
            v0_1.setPriority(4);
            v0_1.start();
            this.thread = v0_1;
            return;
        } else {
            return;
        }
    }
}
