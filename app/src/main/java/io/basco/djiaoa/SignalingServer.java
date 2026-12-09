package io.basco.djiaoa;
public final class SignalingServer extends fi.iki.elonen.NanoWSD {
    public static final io.basco.djiaoa.SignalingServer$Companion Companion = None;
    private static final byte[] PING_PAYLOAD = None;
    private static final String TAG = "SignalingServer";
    private final io.basco.djiaoa.SignalingServer$Handler handler;
    private final java.util.concurrent.ScheduledExecutorService pinger;
    private final String viewerHtml;

    public static synthetic Thread $r8$lambda$K2DnF1ATQaT3GJGDINgisazNYNs(Runnable p0)
    {
        return io.basco.djiaoa.SignalingServer.pinger$lambda$1(p0);
    }

    static SignalingServer()
    {
        io.basco.djiaoa.SignalingServer.Companion = new io.basco.djiaoa.SignalingServer$Companion(0);
        byte[] v0_3 = new byte[1];
        v0_3[0] = 112;
        io.basco.djiaoa.SignalingServer.PING_PAYLOAD = v0_3;
        return;
    }

    public SignalingServer(int p2, String p3, io.basco.djiaoa.SignalingServer$Handler p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewerHtml");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "handler");
        super(p2);
        super.viewerHtml = p3;
        super.handler = p4;
        java.util.concurrent.ScheduledExecutorService v2_1 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new io.basco.djiaoa.SignalingServer$$ExternalSyntheticLambda0());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "newSingleThreadScheduledExecutor(...)");
        super.pinger = v2_1;
        return;
    }

    public static final synthetic io.basco.djiaoa.SignalingServer$Handler access$getHandler$p(io.basco.djiaoa.SignalingServer p0)
    {
        return p0.handler;
    }

    public static final synthetic byte[] access$getPING_PAYLOAD$cp()
    {
        return io.basco.djiaoa.SignalingServer.PING_PAYLOAD;
    }

    public static final synthetic java.util.concurrent.ScheduledExecutorService access$getPinger$p(io.basco.djiaoa.SignalingServer p0)
    {
        return p0.pinger;
    }

    private static final Thread pinger$lambda$1(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "SignalingPinger");
        v0_1.setDaemon(1);
        return v0_1;
    }

    protected fi.iki.elonen.NanoWSD$WebSocket openWebSocket(fi.iki.elonen.NanoHTTPD$IHTTPSession p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "handshake");
        return ((fi.iki.elonen.NanoWSD$WebSocket) new io.basco.djiaoa.SignalingServer$ViewerSocket(this, p2));
    }

    protected fi.iki.elonen.NanoHTTPD$Response serveHttp(fi.iki.elonen.NanoHTTPD$IHTTPSession p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "session");
        fi.iki.elonen.NanoHTTPD$Response v3_3 = fi.iki.elonen.NanoWSD.newFixedLengthResponse(((fi.iki.elonen.NanoHTTPD$Response$IStatus) fi.iki.elonen.NanoHTTPD$Response$Status.OK), "text/html; charset=utf-8", this.viewerHtml);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "newFixedLengthResponse(...)");
        return v3_3;
    }

    public final void startServer()
    {
        this.start(0, 1);
        return;
    }

    public final void stopServer()
    {
        this.pinger.shutdownNow();
        this.stop();
        return;
    }
}
