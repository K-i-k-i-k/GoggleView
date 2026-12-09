package io.basco.djiaoa;
final class WebRtcDecodeCapturer$start$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic io.basco.djiaoa.WebRtcDecodeCapturer this$0;

    WebRtcDecodeCapturer$start$2$1(io.basco.djiaoa.WebRtcDecodeCapturer p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p3, int p4)
    {
        android.util.Log.i("WebRtcCapture", new StringBuilder("stream size ").append(p3).append(" x ").append(p4).toString());
        io.basco.djiaoa.WebRtcDecodeCapturer.access$getHelper$p(this.this$0).setTextureSize(p3, p4);
        return;
    }
}
