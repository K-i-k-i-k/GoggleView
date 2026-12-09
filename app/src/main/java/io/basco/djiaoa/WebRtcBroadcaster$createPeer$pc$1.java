package io.basco.djiaoa;
public final class WebRtcBroadcaster$createPeer$pc$1 implements org.webrtc.PeerConnection$Observer {
    final synthetic io.basco.djiaoa.SignalingServer$ViewerSocket $socket;
    final synthetic io.basco.djiaoa.WebRtcBroadcaster this$0;

    public static synthetic void $r8$lambda$vwXYM0QqXgeKVJlVAbYiKrDR7uE(io.basco.djiaoa.WebRtcBroadcaster p0, io.basco.djiaoa.SignalingServer$ViewerSocket p1)
    {
        io.basco.djiaoa.WebRtcBroadcaster$createPeer$pc$1.onIceConnectionChange$lambda$1(p0, p1);
        return;
    }

    WebRtcBroadcaster$createPeer$pc$1(io.basco.djiaoa.SignalingServer$ViewerSocket p1, io.basco.djiaoa.WebRtcBroadcaster p2)
    {
        this.$socket = p1;
        this.this$0 = p2;
        return;
    }

    private static final void onIceConnectionChange$lambda$1(io.basco.djiaoa.WebRtcBroadcaster p1, io.basco.djiaoa.SignalingServer$ViewerSocket p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$socket");
        org.webrtc.PeerConnection v0_4 = ((org.webrtc.PeerConnection) io.basco.djiaoa.WebRtcBroadcaster.access$getPeers$p(p1).remove(p2));
        if (v0_4 != null) {
            try {
                v0_4.close();
            } catch (Throwable) {
            }
            p2.closeQuietly();
            io.basco.djiaoa.WebRtcBroadcaster.access$emitState(p1);
        }
        return;
    }

    public void onAddStream(org.webrtc.MediaStream p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stream");
        return;
    }

    public void onDataChannel(org.webrtc.DataChannel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "channel");
        return;
    }

    public void onIceCandidate(org.webrtc.IceCandidate p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "candidate");
        io.basco.djiaoa.SignalingServer$ViewerSocket v0_3 = this.$socket;
        String v5_3 = new org.json.JSONObject().put("type", "ice").put("candidate", p5.sdp).put("sdpMid", p5.sdpMid).put("sdpMLineIndex", p5.sdpMLineIndex).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "toString(...)");
        v0_3.sendSafe(v5_3);
        return;
    }

    public void onIceCandidatesRemoved(org.webrtc.IceCandidate[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "candidates");
        return;
    }

    public void onIceConnectionChange(org.webrtc.PeerConnection$IceConnectionState p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "state");
        if ((p4 != org.webrtc.PeerConnection$IceConnectionState.FAILED) && (p4 != org.webrtc.PeerConnection$IceConnectionState.CLOSED)) {
            return;
        } else {
            io.basco.djiaoa.WebRtcBroadcaster.access$getExec$p(this.this$0).execute(new io.basco.djiaoa.WebRtcBroadcaster$createPeer$pc$1$$ExternalSyntheticLambda0(this.this$0, this.$socket));
            return;
        }
    }

    public void onIceConnectionReceivingChange(boolean p1)
    {
        return;
    }

    public void onIceGatheringChange(org.webrtc.PeerConnection$IceGatheringState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return;
    }

    public void onRemoveStream(org.webrtc.MediaStream p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stream");
        return;
    }

    public void onRenegotiationNeeded()
    {
        return;
    }

    public void onSignalingChange(org.webrtc.PeerConnection$SignalingState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return;
    }
}
