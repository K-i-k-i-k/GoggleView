package io.basco.djiaoa;
final class WebRtcDecodeCapturer$sink$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic io.basco.djiaoa.WebRtcDecodeCapturer this$0;

    WebRtcDecodeCapturer$sink$1(io.basco.djiaoa.WebRtcDecodeCapturer p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((byte[]) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "bytes");
        io.basco.djiaoa.VideoDecoder v0_2 = io.basco.djiaoa.WebRtcDecodeCapturer.access$getDecoder$p(this.this$0);
        if (v0_2 != null) {
            v0_2.feed(p2);
        }
        return;
    }
}
