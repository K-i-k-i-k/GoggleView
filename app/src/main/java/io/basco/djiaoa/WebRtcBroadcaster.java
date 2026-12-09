package io.basco.djiaoa;
public final class WebRtcBroadcaster implements io.basco.djiaoa.SignalingServer$Handler {
    public static final io.basco.djiaoa.WebRtcBroadcaster$Companion Companion = None;
    public static final int DEFAULT_PORT = 8888;
    public static final int MAX_VIEWERS = 3;
    private static final String TAG = "WebRtcBroadcaster";
    private static final String VIEWER_ASSET = "webrtc-viewer.html";
    private io.basco.djiaoa.WebRtcDecodeCapturer capturer;
    private final android.content.Context context;
    private org.webrtc.EglBase eglBase;
    private final java.util.concurrent.ExecutorService exec;
    private org.webrtc.PeerConnectionFactory factory;
    private final kotlin.jvm.functions.Function3 onState;
    private final java.util.concurrent.ConcurrentHashMap peers;
    private volatile boolean running;
    private io.basco.djiaoa.SignalingServer server;
    private final kotlin.jvm.functions.Function1 sink;
    private volatile String url;
    private org.webrtc.VideoSource videoSource;
    private org.webrtc.VideoTrack videoTrack;

    public static synthetic void $r8$lambda$7DW98yqKF3u4dVoZhU4qF5W7c60(io.basco.djiaoa.WebRtcBroadcaster p0, io.basco.djiaoa.SignalingServer$ViewerSocket p1)
    {
        io.basco.djiaoa.WebRtcBroadcaster.onViewerClosed$lambda$8(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$Rv5XEbXQH68oJYyO-HglCk_sx5M(io.basco.djiaoa.WebRtcBroadcaster p0, io.basco.djiaoa.SignalingServer$ViewerSocket p1)
    {
        io.basco.djiaoa.WebRtcBroadcaster.onViewerOpen$lambda$5(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$TbKtJXyuoMzntf2YJCOLKZ-3vS4(io.basco.djiaoa.WebRtcBroadcaster p0, io.basco.djiaoa.SignalingServer$ViewerSocket p1, String p2)
    {
        io.basco.djiaoa.WebRtcBroadcaster.onViewerMessage$lambda$6(p0, p1, p2);
        return;
    }

    public static synthetic Thread $r8$lambda$fM9LRR62R1suIvfU98CyFZQHBno(Runnable p0)
    {
        return io.basco.djiaoa.WebRtcBroadcaster.exec$lambda$1(p0);
    }

    static WebRtcBroadcaster()
    {
        io.basco.djiaoa.WebRtcBroadcaster.Companion = new io.basco.djiaoa.WebRtcBroadcaster$Companion(0);
        return;
    }

    public WebRtcBroadcaster(android.content.Context p2, kotlin.jvm.functions.Function3 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onState");
        this.context = p2;
        this.onState = p3;
        this.exec = java.util.concurrent.Executors.newSingleThreadExecutor(new io.basco.djiaoa.WebRtcBroadcaster$$ExternalSyntheticLambda1());
        this.peers = new java.util.concurrent.ConcurrentHashMap();
        this.sink = ((kotlin.jvm.functions.Function1) new io.basco.djiaoa.WebRtcBroadcaster$sink$1(this));
        return;
    }

    public static final synthetic void access$emitState(io.basco.djiaoa.WebRtcBroadcaster p0)
    {
        p0.emitState();
        return;
    }

    public static final synthetic io.basco.djiaoa.WebRtcDecodeCapturer access$getCapturer$p(io.basco.djiaoa.WebRtcBroadcaster p0)
    {
        return p0.capturer;
    }

    public static final synthetic java.util.concurrent.ExecutorService access$getExec$p(io.basco.djiaoa.WebRtcBroadcaster p0)
    {
        return p0.exec;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap access$getPeers$p(io.basco.djiaoa.WebRtcBroadcaster p0)
    {
        return p0.peers;
    }

    private final void createPeer(io.basco.djiaoa.SignalingServer$ViewerSocket p5)
    {
        String v0_0 = this.factory;
        if (v0_0 != null) {
            org.webrtc.SdpObserver v1_1 = this.videoTrack;
            if (v1_1 != null) {
                org.webrtc.RtpSender v2_4 = new org.webrtc.PeerConnection$RTCConfiguration(kotlin.collections.CollectionsKt.emptyList());
                v2_4.sdpSemantics = org.webrtc.PeerConnection$SdpSemantics.UNIFIED_PLAN;
                String v0_1 = v0_0.createPeerConnection(v2_4, ((org.webrtc.PeerConnection$Observer) new io.basco.djiaoa.WebRtcBroadcaster$createPeer$pc$1(p5, this)));
                if (v0_1 != null) {
                    mod.goggleview.WebRtcGlue.tune(v0_1.addTrack(((org.webrtc.MediaStreamTrack) v1_1), kotlin.collections.CollectionsKt.listOf("fpv-stream")));
                    ((java.util.Map) this.peers).put(p5, v0_1);
                    this.emitState();
                    v0_1.createOffer(((org.webrtc.SdpObserver) new io.basco.djiaoa.WebRtcBroadcaster$createPeer$1(this, v0_1, p5)), new org.webrtc.MediaConstraints());
                    return;
                } else {
                    android.util.Log.e("WebRtcBroadcaster", "createPeerConnection returned null");
                    p5.closeQuietly();
                    return;
                }
            }
        }
        return;
    }

    private final void emitState()
    {
        try {
            this.onState.invoke(Boolean.valueOf(this.running), this.url, Integer.valueOf(this.peers.size()));
        } catch (Throwable) {
        }
        return;
    }

    private static final Thread exec$lambda$1(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "WebRtcSignaling");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private final void handleMessage(io.basco.djiaoa.SignalingServer$ViewerSocket p5, String p6)
    {
        String v5_2 = ((org.webrtc.PeerConnection) this.peers.get(p5));
        if (v5_2 != null) {
            try {
                String v0_8 = new org.json.JSONObject(p6);
                org.webrtc.IceCandidate v6_10 = v0_8.optString("type");
            } catch (String v5_3) {
                android.util.Log.w("WebRtcBroadcaster", new StringBuilder("bad signaling message: ").append(v5_3.getMessage()).toString());
                return;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_10, "answer")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_10, "ice")) {
                    v5_2.addIceCandidate(new org.webrtc.IceCandidate(v0_8.optString("sdpMid", 0), v0_8.optInt("sdpMLineIndex", 0), v0_8.getString("candidate")));
                }
            } else {
                v5_2.setRemoteDescription(((org.webrtc.SdpObserver) new io.basco.djiaoa.WebRtcBroadcaster$handleMessage$1()), new org.webrtc.SessionDescription(org.webrtc.SessionDescription$Type.ANSWER, v0_8.getString("sdp")));
                return;
            }
        }
        return;
    }

    private static final void onViewerClosed$lambda$8(io.basco.djiaoa.WebRtcBroadcaster p2, io.basco.djiaoa.SignalingServer$ViewerSocket p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$socket");
        String v3_7 = ((org.webrtc.PeerConnection) p2.peers.remove(p3));
        if (v3_7 != null) {
            try {
                v3_7.close();
            } catch (Throwable) {
            }
            android.util.Log.i("WebRtcBroadcaster", new StringBuilder("viewer left (").append(p2.peers.size()).append(" remain)").toString());
            p2.emitState();
        }
        return;
    }

    private static final void onViewerMessage$lambda$6(io.basco.djiaoa.WebRtcBroadcaster p1, io.basco.djiaoa.SignalingServer$ViewerSocket p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$text");
        p1.handleMessage(p2, p3);
        return;
    }

    private static final void onViewerOpen$lambda$5(io.basco.djiaoa.WebRtcBroadcaster p1, io.basco.djiaoa.SignalingServer$ViewerSocket p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$socket");
        p1.createPeer(p2);
        return;
    }

    private final String pickLanIp()
    {
        Object v0_3 = ((java.util.List) new java.util.ArrayList());
        try {
            java.util.Iterator v1_0 = java.net.NetworkInterface.getNetworkInterfaces();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getNetworkInterfaces(...)");
            java.util.Iterator v1_8 = kotlin.collections.CollectionsKt.iterator(v1_0);
        } catch (java.util.Iterator v1_1) {
            android.util.Log.w("WebRtcBroadcaster", new StringBuilder("interface enumeration failed: ").append(v1_1.getMessage()).toString());
            java.util.Iterator v1_7 = ((Iterable) v0_3).iterator();
            do {
                kotlin.Pair v2_8;
                String v3_1 = 0;
                if (!v1_7.hasNext()) {
                    v2_8 = 0;
                    break;
                } else {
                    v2_8 = v1_7.next();
                    kotlin.Pair v4_9 = ((String) ((kotlin.Pair) v2_8).component1());
                }
            } while((!kotlin.text.StringsKt.startsWith$default(v4_9, "wlan", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(v4_9, "ap", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v4_9, "swlan", 0, 2, 0))));
            kotlin.Pair v2_9 = ((kotlin.Pair) v2_8);
            if (v2_9 == null) {
                v2_9 = ((kotlin.Pair) kotlin.collections.CollectionsKt.firstOrNull(v0_3));
            }
            if (v2_9 != null) {
                v3_1 = ((String) v2_9.getSecond());
            }
            return v3_1;
        }
        while (v1_8.hasNext()) {
            kotlin.Pair v2_2 = ((java.net.NetworkInterface) v1_8.next());
            if (v2_2.isUp()) {
                if (!v2_2.isLoopback()) {
                    String v3_4 = v2_2.getInetAddresses();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getInetAddresses(...)");
                    String v3_5 = kotlin.collections.CollectionsKt.iterator(v3_4);
                    while (v3_5.hasNext()) {
                        kotlin.Pair v4_3 = ((java.net.InetAddress) v3_5.next());
                        if (!v4_3.isLoopbackAddress()) {
                            kotlin.Pair v4_4 = v4_3.getHostAddress();
                            if (v4_4 != null) {
                                if (new kotlin.text.Regex("\\d+\\.\\d+\\.\\d+\\.\\d+").matches(((CharSequence) v4_4))) {
                                    v0_3.add(kotlin.TuplesKt.to(v2_2.getName(), v4_4));
                                }
                            } else {
                            }
                        }
                    }
                } else {
                }
            }
        }
    }

    public static synthetic String start$default(io.basco.djiaoa.WebRtcBroadcaster p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 8888;
        }
        return p0.start(p1);
    }

    private final void teardown()
    {
        int v0_5 = ((java.util.Map) this.peers).entrySet().iterator();
        while (v0_5.hasNext()) {
            org.webrtc.EglBase v1_6 = ((java.util.Map$Entry) v0_5.next());
            io.basco.djiaoa.SignalingServer$ViewerSocket v2_1 = ((io.basco.djiaoa.SignalingServer$ViewerSocket) v1_6.getKey());
            try {
                ((org.webrtc.PeerConnection) v1_6.getValue()).close();
            } catch (Throwable) {
            }
            v2_1.closeQuietly();
        }
        this.peers.clear();
        try {
            int v0_2 = this.server;
        } catch (Throwable) {
            this.server = 0;
            org.webrtc.EglBase v1_0 = this.capturer;
            if (v1_0 != null) {
                v1_0.stop();
            }
            this.capturer = 0;
            org.webrtc.EglBase v1_1 = this.videoTrack;
            if (v1_1 != null) {
                v1_1.dispose();
            }
            this.videoTrack = 0;
            try {
                org.webrtc.EglBase v1_2 = this.videoSource;
            } catch (Throwable) {
                this.videoSource = 0;
                try {
                    org.webrtc.EglBase v1_3 = this.factory;
                } catch (Throwable) {
                    this.factory = 0;
                    try {
                        org.webrtc.EglBase v1_4 = this.eglBase;
                    } catch (Throwable) {
                        this.eglBase = 0;
                        this.url = 0;
                        return;
                    }
                    if (v1_4 == null) {
                        this.eglBase = 0;
                        this.url = 0;
                        return;
                    } else {
                        v1_4.release();
                        this.eglBase = 0;
                        this.url = 0;
                        return;
                    }
                }
                if (v1_3 == null) {
                } else {
                    v1_3.dispose();
                }
            }
            if (v1_2 == null) {
            } else {
                v1_2.dispose();
            }
        }
        if (v0_2 == 0) {
        } else {
            v0_2.stopServer();
        }
    }

    public final boolean getRunning()
    {
        return this.running;
    }

    public final kotlin.jvm.functions.Function1 getSink()
    {
        return this.sink;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final int getViewers()
    {
        return this.peers.size();
    }

    public void onViewerClosed(io.basco.djiaoa.SignalingServer$ViewerSocket p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "socket");
        this.exec.execute(new io.basco.djiaoa.WebRtcBroadcaster$$ExternalSyntheticLambda3(this, p3));
        return;
    }

    public void onViewerMessage(io.basco.djiaoa.SignalingServer$ViewerSocket p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        this.exec.execute(new io.basco.djiaoa.WebRtcBroadcaster$$ExternalSyntheticLambda0(this, p3, p4));
        return;
    }

    public boolean onViewerOpen(io.basco.djiaoa.SignalingServer$ViewerSocket p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "socket");
        if (this.running) {
            if (this.peers.size() < 1) {
                this.exec.execute(new io.basco.djiaoa.WebRtcBroadcaster$$ExternalSyntheticLambda2(this, p4));
                return 1;
            } else {
                android.util.Log.i("WebRtcBroadcaster", "viewer rejected \u2014 cap of 1 reached");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void resetDecoder()
    {
        io.basco.djiaoa.WebRtcDecodeCapturer v0 = this.capturer;
        if (v0 != null) {
            v0.resetDecoder();
        }
        return;
    }

    public final declared_synchronized String start(int p10)
    {
        try {
            if (!this.running) {
                io.basco.djiaoa.SignalingServer$Handler v5_12;
                org.webrtc.PeerConnectionFactory.initialize(org.webrtc.PeerConnectionFactory$InitializationOptions.builder(this.context.getApplicationContext()).createInitializationOptions());
                org.webrtc.Logging.enableLogToDebugOutput(org.webrtc.Logging$Severity.LS_INFO);
                StringBuilder v3_5 = org.webrtc.EglBase.create();
                this.eglBase = v3_5;
                StringBuilder v4_4 = org.webrtc.PeerConnectionFactory.builder().setVideoEncoderFactory(((org.webrtc.VideoEncoderFactory) new org.webrtc.DefaultVideoEncoderFactory(v3_5.getEglBaseContext(), 1, 0))).setVideoDecoderFactory(((org.webrtc.VideoDecoderFactory) new org.webrtc.DefaultVideoDecoderFactory(v3_5.getEglBaseContext())));
                io.basco.djiaoa.SignalingServer$Handler v5_7 = new org.webrtc.PeerConnectionFactory$Options();
                v5_7.disableNetworkMonitor = 1;
                v5_7.networkIgnoreMask = 0;
                StringBuilder v4_6 = v4_4.setOptions(v5_7).createPeerConnectionFactory();
                this.factory = v4_6;
                io.basco.djiaoa.SignalingServer$Handler v5_8 = v4_6.createVideoSource(0);
                this.videoSource = v5_8;
                this.videoTrack = v4_6.createVideoTrack("fpv-video", v5_8);
                StringBuilder v3_8 = v3_5.getEglBaseContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getEglBaseContext(...)");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                StringBuilder v4_9 = new io.basco.djiaoa.WebRtcDecodeCapturer(v3_8, v5_8);
                v4_9.start();
                this.capturer = v4_9;
                StringBuilder v3_11 = this.context.getAssets().open("webrtc-viewer.html");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "open(...)");
                io.basco.djiaoa.SignalingServer$Handler v5_11 = ((java.io.Reader) new java.io.InputStreamReader(v3_11, kotlin.text.Charsets.UTF_8));
                if (!(v5_11 instanceof java.io.BufferedReader)) {
                    v5_12 = new java.io.BufferedReader(v5_11, 8192);
                } else {
                    v5_12 = ((java.io.BufferedReader) v5_11);
                }
                io.basco.djiaoa.SignalingServer$Handler v5_13 = ((java.io.Closeable) v5_12);
                try {
                    StringBuilder v3_19 = kotlin.io.TextStreamsKt.readText(((java.io.Reader) ((java.io.BufferedReader) v5_13)));
                } catch (IllegalStateException v10_15) {
                    try {
                        throw v10_15;
                    } catch (String v0_4) {
                        kotlin.io.CloseableKt.closeFinally(v5_13, v10_15);
                        throw v0_4;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v5_13, 0);
                StringBuilder v4_16 = new io.basco.djiaoa.SignalingServer(p10, v3_19, ((io.basco.djiaoa.SignalingServer$Handler) this));
                v4_16.startServer();
                this.server = v4_16;
                StringBuilder v2_1 = this.pickLanIp();
                if (v2_1 == null) {
                    this.teardown();
                    throw new IllegalStateException("no LAN IPv4 address \u2014 is WiFi/hotspot on?");
                } else {
                    this.url = new StringBuilder("http://").append(v2_1).append(":").append(p10).append("/").toString();
                    this.running = 1;
                    this.emitState();
                    android.util.Log.i("WebRtcBroadcaster", new StringBuilder("broadcast up at ").append(this.url).toString());
                    IllegalStateException v10_13 = this.url;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_13);
                    return v10_13;
                }
            } else {
                IllegalStateException v10_14 = this.url;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_14);
                return v10_14;
            }
        } catch (IllegalStateException v10_8) {
            throw v10_8;
        }
    }

    public final declared_synchronized void stop()
    {
        if ((this.running) || (this.server != null)) {
            this.running = 0;
            this.teardown();
            this.emitState();
            return;
        } else {
            return;
        }
    }
}
