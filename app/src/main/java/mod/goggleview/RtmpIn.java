package mod.goggleview;
public final class RtmpIn {
    private static final Object LOCK = None;
    public static final int PORT = 4321;
    private static final byte[] SC = None;
    private static final String TAG = "GvRtmp";
    private static volatile mod.goggleview.MainActivity act;
    private static mod.goggleview.RtmpIn$Conn active;
    private static boolean announced;
    private static volatile mod.goggleview.RtmpIn$Conn cur;
    private static volatile long lastVideoAt;
    private static volatile boolean running;
    private static java.net.ServerSocket server;
    public static boolean uiInit;
    public static boolean uiOn;

    static RtmpIn()
    {
        Object v0_1 = new byte[4];
        v0_1 = {0, 0, 0, 1};
        mod.goggleview.RtmpIn.SC = v0_1;
        mod.goggleview.RtmpIn.LOCK = new Object();
        return;
    }

    private RtmpIn()
    {
        return;
    }

    private static void acceptLoop()
    {
        while (mod.goggleview.RtmpIn.running) {
            try {
                java.io.IOException v1_1 = new java.net.ServerSocket();
                try {
                    v1_1.setReuseAddress(1);
                    java.io.IOException v0_1 = mod.goggleview.RtmpTune.bufBytes();
                } catch (java.io.IOException v0_11) {
                    if (mod.goggleview.RtmpIn.running) {
                        android.util.Log.w("GvRtmp", new StringBuilder().append("accept: ").append(v0_11).toString());
                        if (v1_1 == null) {
                            try {
                                Thread.sleep(2000);
                            } catch (java.io.IOException v0) {
                                break;
                            }
                        } else {
                            try {
                                v1_1.close();
                            } catch (java.io.IOException v0) {
                            }
                        }
                    } else {
                        if (v1_1 == null) {
                            break;
                        }
                        try {
                            v1_1.close();
                            break;
                        } catch (java.io.IOException v0) {
                            break;
                        }
                    }
                }
                if (v0_1 > null) {
                    v1_1.setReceiveBufferSize(v0_1);
                }
                v1_1.bind(new java.net.InetSocketAddress(mod.goggleview.RtmpTune.port()));
                if (mod.goggleview.RtmpIn.running) {
                    mod.goggleview.RtmpIn.server = v1_1;
                    android.util.Log.i("GvRtmp", mod.goggleview.RtmpTune.summary());
                    while (mod.goggleview.RtmpIn.running) {
                        java.io.IOException v0_8 = v1_1.accept();
                        if (mod.goggleview.IntegrityGuard.valid(mod.goggleview.RtmpIn.act)) {
                            mod.goggleview.RtmpIn$Conn v2_5 = mod.goggleview.RtmpIn.cur;
                            if ((v2_5 == null) || (v2_5.closed)) {
                                mod.goggleview.RtmpIn$Conn v2_7 = new mod.goggleview.RtmpIn$Conn(v0_8);
                                mod.goggleview.RtmpIn.cur = v2_7;
                                v2_7.start();
                                mod.goggleview.RtmpIn.lgo("connection accepted from ", v0_8.getRemoteSocketAddress());
                            } else {
                                mod.goggleview.RtmpIn.lgo("second client rejected (only 1 client allowed): ", v0_8.getRemoteSocketAddress());
                                v0_8.close();
                            }
                        } else {
                            mod.goggleview.RtmpIn.lgo("second client rejected (only 1 client allowed): ", v0_8.getRemoteSocketAddress());
                            v0_8.close();
                        }
                    }
                    if (v1_1 == null) {
                    } else {
                        try {
                            v1_1.close();
                        } catch (java.io.IOException v0) {
                        }
                    }
                } else {
                    v1_1.close();
                    if (v1_1 == null) {
                        break;
                    }
                    try {
                        v1_1.close();
                        break;
                    } catch (java.io.IOException v0) {
                        break;
                    }
                }
            } catch (java.io.IOException v0_11) {
                v1_1 = 0;
            } catch (java.io.IOException v0_10) {
                v1_1 = 0;
                if (v1_1 != null) {
                    try {
                        v1_1.close();
                    } catch (java.io.IOException v1) {
                    }
                }
                throw v0_10;
            } catch (java.io.IOException v0_10) {
            }
        }
        return;
    }

    static synthetic boolean access$000()
    {
        return mod.goggleview.RtmpIn.running;
    }

    static synthetic String access$100()
    {
        return mod.goggleview.RtmpIn.status();
    }

    static synthetic void access$1000()
    {
        mod.goggleview.RtmpIn.bringToFront();
        return;
    }

    static synthetic void access$1100(byte[] p0)
    {
        mod.goggleview.RtmpIn.push(p0);
        return;
    }

    static synthetic byte[] access$1200()
    {
        return mod.goggleview.RtmpIn.SC;
    }

    static synthetic void access$200(android.content.Context p0, boolean p1)
    {
        mod.goggleview.RtmpIn.setEnabled(p0, p1);
        return;
    }

    static synthetic void access$300()
    {
        mod.goggleview.RtmpIn.acceptLoop();
        return;
    }

    static synthetic Object access$400()
    {
        return mod.goggleview.RtmpIn.LOCK;
    }

    static synthetic mod.goggleview.RtmpIn$Conn access$500()
    {
        return mod.goggleview.RtmpIn.active;
    }

    static synthetic mod.goggleview.RtmpIn$Conn access$502(mod.goggleview.RtmpIn$Conn p0)
    {
        mod.goggleview.RtmpIn.active = p0;
        return p0;
    }

    static synthetic void access$700(byte[] p0, int p1, int p2)
    {
        mod.goggleview.RtmpIn.putBe32(p0, p1, p2);
        return;
    }

    static synthetic void access$900(String p0, boolean p1)
    {
        mod.goggleview.RtmpIn.toast(p0, p1);
        return;
    }

    private static void bringToFront()
    {
        mod.goggleview.MainActivity v0 = mod.goggleview.RtmpIn.act;
        if (v0 != null) {
            v0.runOnUiThread(new mod.goggleview.RtmpIn$3(v0));
        }
        return;
    }

    public static String decStat()
    {
        String v0_0 = mod.goggleview.RtmpIn.act;
        if (v0_0 == null) {
            return "-";
        } else {
            return v0_0.wifiDec();
        }
    }

    private static boolean enabled(android.content.Context p4)
    {
        if (mod.goggleview.RtmpTune.get(9) != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    static void ended()
    {
        mod.goggleview.MainActivity v0 = mod.goggleview.RtmpIn.act;
        if (v0 != null) {
            v0.rtmpEnd();
        }
        return;
    }

    public static void gvCam(String p1)
    {
        mod.goggleview.MainActivity v0 = mod.goggleview.RtmpIn.act;
        if (v0 != null) {
            v0.rtmpCam(p1);
        }
        return;
    }

    public static String label()
    {
        String v0_1;
        if (!mod.goggleview.RtmpIn.uiOn) {
            v0_1 = "RTMP Server";
        } else {
            v0_1 = "RTMP Server \u2611";
        }
        return v0_1;
    }

    private static void lgo(String p2, Object p3)
    {
        try {
            android.util.Log.i("GvRtmp", new StringBuilder().append(p2).append(p3).toString());
        } catch (Throwable) {
        }
        return;
    }

    private static void lgz(String p2, boolean p3)
    {
        try {
            android.util.Log.i("GvRtmp", new StringBuilder().append(p2).append(p3).toString());
        } catch (Throwable) {
        }
        return;
    }

    private static String localIp()
    {
        String v3 = 0;
        String v2_0 = -1;
        try {
            int v0_0;
            java.util.Iterator v4 = java.util.Collections.list(java.net.NetworkInterface.getNetworkInterfaces()).iterator();
        } catch (int v0) {
            v0_0 = v3;
            if (v0_0 == 0) {
                v0_0 = "PHONE_IP";
            }
            return v0_0;
        }
        while (v4.hasNext()) {
            int v0_2 = ((java.net.NetworkInterface) v4.next());
            if ((v0_2.isUp()) && (!v0_2.isLoopback())) {
                boolean v5_0 = v0_2.getName();
                int v1_2 = 1;
                if ((!v5_0.startsWith("wlan")) && ((!v5_0.startsWith("swlan")) && ((!v5_0.startsWith("ap")) && (!v5_0.startsWith("eth"))))) {
                    if ((v5_0.startsWith("rmnet")) || ((v5_0.startsWith("ccmni")) || (v5_0.startsWith("dummy")))) {
                        v1_2 = 0;
                    }
                } else {
                    v1_2 = 3;
                }
                boolean v5_2 = java.util.Collections.list(v0_2.getInetAddresses()).iterator();
                while (v5_2.hasNext()) {
                    int v0_10;
                    int v0_9 = ((java.net.InetAddress) v5_2.next());
                    if ((!(v0_9 instanceof java.net.Inet4Address)) || ((v0_9.isLoopbackAddress()) || (v1_2 <= v2_0))) {
                        v0_10 = v2_0;
                    } else {
                        v0_10 = v1_2;
                        v3 = v0_9.getHostAddress();
                    }
                    v2_0 = v0_10;
                }
            }
        }
        v0_0 = v3;
    }

    public static void offAll(android.content.Context p2)
    {
        mod.goggleview.RtmpIn.uiOn = 0;
        mod.goggleview.RtmpIn.uiInit = 0;
        mod.goggleview.RtmpIn.setEnabled(p2, 0);
        mod.goggleview.RtmpIn.stop();
        return;
    }

    private static void push(byte[] p4)
    {
        mod.goggleview.MainActivity v0 = mod.goggleview.RtmpIn.act;
        if (v0 != null) {
            mod.goggleview.RtmpIn.lastVideoAt = System.currentTimeMillis();
            v0.rtmpNal(p4);
        }
        return;
    }

    private static void putBe32(byte[] p2, int p3, int p4)
    {
        p2[p3] = ((byte) (p4 >> 24));
        p2[(p3 + 1)] = ((byte) (p4 >> 16));
        p2[(p3 + 2)] = ((byte) (p4 >> 8));
        p2[(p3 + 3)] = ((byte) p4);
        return;
    }

    private static void setEnabled(android.content.Context p2, boolean p3)
    {
        mod.goggleview.RtmpIn.lgz("RTMP server switch set to: ", p3);
        try {
            p2.getSharedPreferences("goggleview_prefs", 0).edit().putBoolean("rtmp_on", p3).apply();
        } catch (Throwable v0) {
        }
        return;
    }

    public static void showPanel(android.app.Activity p3)
    {
        mod.goggleview.RtmpIn.lgo("RTMP Server panel opened", "");
        android.widget.Button v0_4 = new android.webkit.WebView(p3);
        v0_4.getSettings().setJavaScriptEnabled(1);
        android.graphics.Typeface v1_1 = new mod.goggleview.RtmpIn$Panel(p3);
        v1_1.bind(v0_4);
        v0_4.addJavascriptInterface(v1_1, "G");
        v0_4.setBackgroundColor(-16777216);
        v0_4.setScrollbarFadingEnabled(0);
        v0_4.setMinimumHeight(((int) (p3.getResources().getDisplayMetrics().density * 1135869952)));
        v0_4.loadUrl("file:///android_asset/rtmp-panel.html");
        android.graphics.Typeface v1_11 = new android.app.AlertDialog$Builder(p3);
        v1_11.setTitle("RTMP Server");
        v1_11.setView(v0_4);
        v1_11.setPositiveButton("Close", 0);
        android.widget.Button v0_3 = v1_11.create();
        v0_3.show();
        mod.goggleview.Sb.dlg(p3, v0_3);
        mod.goggleview.WebRtcPanel.liftTitle(v0_3);
        mod.goggleview.WebRtcPanel.addHotspotBtn(v0_3, p3);
        mod.goggleview.Sb.bold(v0_3);
        v0_3.getWindow().clearFlags(131080);
        android.widget.Button v0_5 = v0_3.getButton(-1);
        if (v0_5 != null) {
            v0_5.setTextColor(-23552);
            v0_5.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        }
        return;
    }

    public static void start(mod.goggleview.MainActivity p4)
    {
        try {
            mod.goggleview.RtmpIn.act = p4;
            mod.goggleview.RtmpTune.load(p4);
        } catch (Thread v0_7) {
            throw v0_7;
        }
        if (mod.goggleview.RtmpIn.running) {
        } else {
            if (!mod.goggleview.RtmpIn.uiInit) {
                mod.goggleview.RtmpIn.uiInit = 1;
                mod.goggleview.RtmpIn.uiOn = mod.goggleview.RtmpIn.enabled(p4);
            }
            if (mod.goggleview.RtmpIn.uiOn) {
                if (mod.goggleview.IntegrityGuard.valid(p4)) {
                    mod.goggleview.RtmpTune.latch();
                    mod.goggleview.RtmpBoost.up(p4);
                    mod.goggleview.RtmpIn.running = 1;
                    Thread v0_5 = new Thread(new mod.goggleview.RtmpIn$1(), "gv-rtmp-accept");
                    v0_5.setDaemon(1);
                    v0_5.start();
                } else {
                }
            } else {
            }
        }
        return;
    }

    private static String status()
    {
        String v0_1;
        if (mod.goggleview.RtmpIn.running) {
            if ((System.currentTimeMillis() - mod.goggleview.RtmpIn.lastVideoAt) >= 3000) {
                if (mod.goggleview.RtmpIn.active == null) {
                    v0_1 = "Listening, waiting for stream";
                } else {
                    v0_1 = "Publisher connected (no video yet)";
                }
            } else {
                v0_1 = "Receiving stream";
            }
        } else {
            v0_1 = "Stopped";
        }
        return v0_1;
    }

    public static void stop()
    {
        mod.goggleview.RtmpIn.lgo("server stop", "");
        mod.goggleview.RtmpBoost.down();
        mod.goggleview.RtmpIn.running = 0;
        mod.goggleview.RtmpIn.act = 0;
        mod.goggleview.RtmpIn.announced = 0;
        java.io.IOException v0_1 = mod.goggleview.RtmpIn.active;
        mod.goggleview.RtmpIn.active = 0;
        java.net.ServerSocket v2_2 = mod.goggleview.RtmpIn.server;
        mod.goggleview.RtmpIn.server = 0;
        if (v0_1 != null) {
            v0_1.close();
        }
        if (v2_2 != null) {
            try {
                v2_2.close();
            } catch (java.io.IOException v0) {
            }
        }
        return;
    }

    private static void toast(String p3, boolean p4)
    {
        mod.goggleview.RtmpIn.lgo("notice: ", p3);
        if (mod.goggleview.RtmpTune.noteOn()) {
            Throwable v0_3 = mod.goggleview.RtmpIn.act;
            if (v0_3 != null) {
                if (p4) {
                    try {
                        if (!mod.goggleview.RtmpIn.announced) {
                            mod.goggleview.RtmpIn.announced = 1;
                        } else {
                            return;
                        }
                    } catch (Throwable v0_1) {
                        throw v0_1;
                    }
                }
                v0_3.runOnUiThread(new mod.goggleview.RtmpIn$2(v0_3, p3));
            }
            return;
        } else {
            return;
        }
    }

    private static void toast0(android.content.Context p1, String p2)
    {
        try {
            android.widget.Toast.makeText(p1, p2, 1).show();
        } catch (Throwable v0) {
        }
        return;
    }

    public static String url()
    {
        return new StringBuilder().append("rtmp://").append(mod.goggleview.RtmpIn.localIp()).append(":").append(mod.goggleview.RtmpTune.port()).append("/view").toString();
    }
}
