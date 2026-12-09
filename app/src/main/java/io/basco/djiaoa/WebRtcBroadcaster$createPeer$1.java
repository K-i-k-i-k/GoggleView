package io.basco.djiaoa;
public final class WebRtcBroadcaster$createPeer$1 extends io.basco.djiaoa.WebRtcBroadcaster$SdpObserverAdapter {
    final synthetic org.webrtc.PeerConnection $pc;
    final synthetic io.basco.djiaoa.SignalingServer$ViewerSocket $socket;
    final synthetic io.basco.djiaoa.WebRtcBroadcaster this$0;

    public static synthetic void $r8$lambda$zbzNzj41fYMMsKYP2Jwcq3l4IZ4(org.webrtc.PeerConnection p0, org.webrtc.SessionDescription p1, io.basco.djiaoa.SignalingServer$ViewerSocket p2)
    {
        io.basco.djiaoa.WebRtcBroadcaster$createPeer$1.onCreateSuccess$lambda$0(p0, p1, p2);
        return;
    }

    WebRtcBroadcaster$createPeer$1(io.basco.djiaoa.WebRtcBroadcaster p1, org.webrtc.PeerConnection p2, io.basco.djiaoa.SignalingServer$ViewerSocket p3)
    {
        this.this$0 = p1;
        this.$pc = p2;
        this.$socket = p3;
        super("createOffer");
        return;
    }

    private static final void onCreateSuccess$lambda$0(org.webrtc.PeerConnection p2, org.webrtc.SessionDescription p3, io.basco.djiaoa.SignalingServer$ViewerSocket p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$pc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$socket");
        p2.setLocalDescription(((org.webrtc.SdpObserver) new io.basco.djiaoa.WebRtcBroadcaster$createPeer$1$onCreateSuccess$1$1()), p3);
        String v2_5 = new org.json.JSONObject().put("type", "offer").put("sdp", p3.description).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "toString(...)");
        p4.sendSafe(v2_5);
        return;
    }

    public void onCreateSuccess(org.webrtc.SessionDescription p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "desc");
        io.basco.djiaoa.WebRtcBroadcaster.access$getExec$p(this.this$0).execute(new io.basco.djiaoa.WebRtcBroadcaster$createPeer$1$$ExternalSyntheticLambda0(this.$pc, p5, this.$socket));
        return;
    }
}
