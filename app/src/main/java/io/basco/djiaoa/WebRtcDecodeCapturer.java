package io.basco.djiaoa;
public final class WebRtcDecodeCapturer {
    public static final io.basco.djiaoa.WebRtcDecodeCapturer$Companion Companion = None;
    private static final String TAG = "WebRtcCapture";
    private io.basco.djiaoa.VideoDecoder decoder;
    private final org.webrtc.SurfaceTextureHelper helper;
    private final kotlin.jvm.functions.Function1 sink;
    private android.view.Surface surface;
    private final org.webrtc.VideoSource videoSource;

    public static synthetic void $r8$lambda$XCm4-lo9dIRHuDWdonLEhMBqQac(io.basco.djiaoa.WebRtcDecodeCapturer p0, org.webrtc.VideoFrame p1)
    {
        io.basco.djiaoa.WebRtcDecodeCapturer.start$lambda$0(p0, p1);
        return;
    }

    static WebRtcDecodeCapturer()
    {
        io.basco.djiaoa.WebRtcDecodeCapturer.Companion = new io.basco.djiaoa.WebRtcDecodeCapturer$Companion(0);
        return;
    }

    public WebRtcDecodeCapturer(org.webrtc.EglBase$Context p2, org.webrtc.VideoSource p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eglContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoSource");
        this.videoSource = p3;
        this.helper = org.webrtc.SurfaceTextureHelper.create("WebRtcCapture", p2);
        this.sink = ((kotlin.jvm.functions.Function1) new io.basco.djiaoa.WebRtcDecodeCapturer$sink$1(this));
        return;
    }

    public static final synthetic io.basco.djiaoa.VideoDecoder access$getDecoder$p(io.basco.djiaoa.WebRtcDecodeCapturer p0)
    {
        return p0.decoder;
    }

    public static final synthetic org.webrtc.SurfaceTextureHelper access$getHelper$p(io.basco.djiaoa.WebRtcDecodeCapturer p0)
    {
        return p0.helper;
    }

    private static final void start$lambda$0(io.basco.djiaoa.WebRtcDecodeCapturer p1, org.webrtc.VideoFrame p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.videoSource.getCapturerObserver().onFrameCaptured(p2);
        return;
    }

    public final kotlin.jvm.functions.Function1 getSink()
    {
        return this.sink;
    }

    public final void resetDecoder()
    {
        android.view.Surface v1 = this.surface;
        if (v1 != null) {
            io.basco.djiaoa.VideoDecoder v0 = this.decoder;
            kotlin.jvm.functions.Function2 v2 = 0;
            if (v0 != null) {
                v2 = v0.getOnVideoSize();
                v0.close();
            }
            io.basco.djiaoa.VideoDecoder v3_1 = new io.basco.djiaoa.VideoDecoder(v1);
            v3_1.setOnVideoSize(v2);
            v3_1.start();
            this.decoder = v3_1;
            return;
        } else {
            return;
        }
    }

    public final void start()
    {
        if (this.decoder == null) {
            this.helper.setTextureSize(1920, 1080);
            this.videoSource.getCapturerObserver().onCapturerStarted(1);
            this.helper.startListening(new io.basco.djiaoa.WebRtcDecodeCapturer$$ExternalSyntheticLambda0(this));
            kotlin.jvm.functions.Function2 v0_3 = new android.view.Surface(this.helper.getSurfaceTexture());
            this.surface = v0_3;
            io.basco.djiaoa.VideoDecoder v1_5 = new io.basco.djiaoa.VideoDecoder(v0_3);
            v1_5.setOnVideoSize(((kotlin.jvm.functions.Function2) new io.basco.djiaoa.WebRtcDecodeCapturer$start$2$1(this)));
            v1_5.start();
            this.decoder = v1_5;
            return;
        } else {
            return;
        }
    }

    public final void stop()
    {
        this.helper.stopListening();
        this.videoSource.getCapturerObserver().onCapturerStopped();
        org.webrtc.SurfaceTextureHelper v0_4 = this.decoder;
        if (v0_4 != null) {
            v0_4.close();
        }
        this.decoder = 0;
        android.view.Surface v1 = this.surface;
        if (v1 != null) {
            v1.release();
        }
        this.surface = 0;
        try {
            this.helper.dispose();
        } catch (Throwable) {
        }
        return;
    }
}
