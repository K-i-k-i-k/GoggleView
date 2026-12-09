package io.basco.djiaoa;
 class WebRtcBroadcaster$SdpObserverAdapter implements org.webrtc.SdpObserver {
    private final String op;

    public WebRtcBroadcaster$SdpObserverAdapter(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "op");
        this.op = p2;
        return;
    }

    public void onCreateFailure(String p3)
    {
        android.util.Log.e("WebRtcBroadcaster", new StringBuilder().append(this.op).append(" create failed: ").append(p3).toString());
        return;
    }

    public void onCreateSuccess(org.webrtc.SessionDescription p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return;
    }

    public void onSetFailure(String p3)
    {
        android.util.Log.e("WebRtcBroadcaster", new StringBuilder().append(this.op).append(" set failed: ").append(p3).toString());
        return;
    }

    public void onSetSuccess()
    {
        return;
    }
}
