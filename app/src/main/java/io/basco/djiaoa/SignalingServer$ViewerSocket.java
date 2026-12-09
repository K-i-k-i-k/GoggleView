package io.basco.djiaoa;
public final class SignalingServer$ViewerSocket extends fi.iki.elonen.NanoWSD$WebSocket {
    private java.util.concurrent.ScheduledFuture pingTask;
    final synthetic io.basco.djiaoa.SignalingServer this$0;

    public static synthetic void $r8$lambda$iL8H8GDVa2utQV9Ih6sRK0Vaaac(io.basco.djiaoa.SignalingServer$ViewerSocket p0)
    {
        io.basco.djiaoa.SignalingServer$ViewerSocket.onOpen$lambda$0(p0);
        return;
    }

    public SignalingServer$ViewerSocket(io.basco.djiaoa.SignalingServer p2, fi.iki.elonen.NanoHTTPD$IHTTPSession p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "handshake");
        this.this$0 = p2;
        super(p3);
        return;
    }

    private static final void onOpen$lambda$0(io.basco.djiaoa.SignalingServer$ViewerSocket p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        try {
            p1.ping(io.basco.djiaoa.SignalingServer.access$getPING_PAYLOAD$cp());
            return;
        } catch (Throwable) {
            p1.closeQuietly();
            return;
        }
    }

    public final void closeQuietly()
    {
        try {
            this.close(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.NormalClosure, "bye", 0);
        } catch (Throwable) {
        }
        return;
    }

    protected void onClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p1, String p2, boolean p3)
    {
        io.basco.djiaoa.SignalingServer$Handler v1_0 = this.pingTask;
        if (v1_0 != null) {
            v1_0.cancel(0);
        }
        this.pingTask = 0;
        io.basco.djiaoa.SignalingServer.access$getHandler$p(this.this$0).onViewerClosed(this);
        return;
    }

    protected void onException(java.io.IOException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "exception");
        android.util.Log.w("SignalingServer", new StringBuilder("viewer socket error: ").append(p3.getMessage()).toString());
        return;
    }

    protected void onMessage(fi.iki.elonen.NanoWSD$WebSocketFrame p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        String v2_1 = p2.getTextPayload();
        if (v2_1 != null) {
            io.basco.djiaoa.SignalingServer.access$getHandler$p(this.this$0).onViewerMessage(this, v2_1);
            return;
        } else {
            return;
        }
    }

    protected void onOpen()
    {
        this.pingTask = io.basco.djiaoa.SignalingServer.access$getPinger$p(this.this$0).scheduleWithFixedDelay(new io.basco.djiaoa.SignalingServer$ViewerSocket$$ExternalSyntheticLambda0(this), 2, 2, java.util.concurrent.TimeUnit.SECONDS);
        if (!io.basco.djiaoa.SignalingServer.access$getHandler$p(this.this$0).onViewerOpen(this)) {
            this.sendSafe("{\"type\":\"full\"}");
            this.closeQuietly();
        }
        return;
    }

    protected void onPong(fi.iki.elonen.NanoWSD$WebSocketFrame p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pong");
        return;
    }

    public final void sendSafe(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        try {
            this.send(p3);
            return;
        } catch (String v3_3) {
            android.util.Log.w("SignalingServer", new StringBuilder("ws send failed: ").append(v3_3.getMessage()).toString());
            return;
        }
    }
}
