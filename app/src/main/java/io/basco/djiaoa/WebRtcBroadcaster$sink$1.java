package io.basco.djiaoa;
final class WebRtcBroadcaster$sink$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic io.basco.djiaoa.WebRtcBroadcaster this$0;

    WebRtcBroadcaster$sink$1(io.basco.djiaoa.WebRtcBroadcaster p1)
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
        kotlin.jvm.functions.Function1 v0_0 = this.this$0;
        if (v0_0.getViewers() > 0) {
            io.basco.djiaoa.WebRtcBroadcaster.access$getCapturer$p(v0_0).getSink().invoke(p2);
        }
        return;
    }
}
