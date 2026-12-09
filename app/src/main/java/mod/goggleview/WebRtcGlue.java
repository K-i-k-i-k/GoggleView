package mod.goggleview;
public final class WebRtcGlue implements kotlin.jvm.functions.Function3, java.lang.Runnable {
    public static boolean au;
    private static io.basco.djiaoa.WebRtcBroadcaster b;
    private static boolean busy;
    public static int fl;
    public static byte[] hcsd;
    public static boolean hevc;
    public static boolean hsync;
    public static boolean hwant;
    private static String ip;
    private static int kind;
    private static byte[] lastCsd;
    private static byte[] lastSps;
    private static Process lp;
    public static int mn;
    public static int mx;
    public static byte[] pps;
    private static kotlin.jvm.functions.Function1 s;
    public static byte[] sps;
    private static int src;
    private static long t1;
    private static long t2;
    private android.content.Context a;
    private int m;
    private String t;

    static WebRtcGlue()
    {
        mod.goggleview.WebRtcGlue.mn = 950000;
        mod.goggleview.WebRtcGlue.mx = 2800000;
        return;
    }

    public WebRtcGlue(android.content.Context p1, int p2, String p3)
    {
        this.a = p1;
        this.m = p2;
        this.t = p3;
        return;
    }

    private static void chk()
    {
        try {
            mod.goggleview.WebRtcGlue.kd(1);
            mod.goggleview.WebRtcGlue.hevc = 0;
            mod.goggleview.WebRtcGlue.mark(2);
            byte[] v0_3 = mod.goggleview.WebRtcGlue.sps;
        } catch (Throwable) {
            return;
        }
        if (v0_3 == null) {
            return;
        } else {
            byte[] v1 = mod.goggleview.WebRtcGlue.lastSps;
            if (v1 != null) {
                if (java.util.Arrays.equals(v1, v0_3)) {
                    return;
                } else {
                    io.basco.djiaoa.WebRtcBroadcaster v2_1 = mod.goggleview.WebRtcGlue.b;
                    if (v2_1 != null) {
                        v2_1.resetDecoder();
                    }
                }
            }
            mod.goggleview.WebRtcGlue.lastSps = v0_3;
            return;
        }
    }

    public static void destroy()
    {
        if ((mod.goggleview.WebRtcGlue.b != null) && (!mod.goggleview.WebRtcGlue.busy)) {
            mod.goggleview.WebRtcGlue.busy = 1;
            new Thread(new mod.goggleview.WebRtcGlue(0, 3, 0), "webrtc-ctl").start();
        }
        return;
    }

    public static void feed(byte[] p1)
    {
        mod.goggleview.WebRtcGlue.au = 0;
        mod.goggleview.WebRtcGlue.mark(1);
        mod.goggleview.WebRtcGlue.kd(1);
        mod.goggleview.WebRtcGlue.hevc = 0;
        Throwable v0_3 = mod.goggleview.WebRtcGlue.s;
        if (v0_3 != null) {
            try {
                v0_3.invoke(p1);
            } catch (Throwable v0) {
                return;
            }
        }
        return;
    }

    public static void feedAu(byte[] p2)
    {
        try {
            mod.goggleview.WebRtcGlue.scanPs(p2);
            mod.goggleview.WebRtcGlue.chk();
            Throwable v0 = mod.goggleview.WebRtcGlue.s;
        } catch (Throwable v0) {
            return;
        }
        if (v0 != null) {
            mod.goggleview.WebRtcGlue.au = 1;
            v0.invoke(p2);
        }
        return;
    }

    public static void feedHevc(byte[] p4, int p5, boolean p6, byte[] p7)
    {
        try {
            if (p7 != null) {
                mod.goggleview.WebRtcGlue.kd(2);
                mod.goggleview.WebRtcGlue.mark(2);
                kotlin.jvm.functions.Function1 v1_1 = mod.goggleview.WebRtcGlue.lastCsd;
                if (v1_1 == null) {
                    mod.goggleview.WebRtcGlue.lastCsd = p7;
                } else {
                    if (!java.util.Arrays.equals(v1_1, p7)) {
                        io.basco.djiaoa.WebRtcBroadcaster v2_1 = mod.goggleview.WebRtcGlue.b;
                        if (v2_1 == null) {
                        } else {
                            v2_1.resetDecoder();
                        }
                    }
                }
                mod.goggleview.WebRtcGlue.hevc = 1;
                mod.goggleview.WebRtcGlue.fl = p5;
                mod.goggleview.WebRtcGlue.hsync = p6;
                mod.goggleview.WebRtcGlue.hcsd = p7;
                kotlin.jvm.functions.Function1 v1_0 = mod.goggleview.WebRtcGlue.s;
                if (v1_0 != null) {
                    mod.goggleview.WebRtcGlue.au = 1;
                    v1_0.invoke(p4);
                    if (p6) {
                        mod.goggleview.WebRtcGlue.hwant = 0;
                    }
                }
            } else {
                return;
            }
        } catch (Throwable) {
        }
        return;
    }

    public static String hostOf(String p4)
    {
        if (!"A lightweight FPV viewer for DJI Goggles live video feed.           ".equals(p4)) {
            if (p4 != null) {
                int v1_2 = p4.indexOf("://");
                if (v1_2 >= 0) {
                    p4 = p4.substring((v1_2 + 3));
                }
                int v1_0 = p4.indexOf(47);
                if (v1_0 >= 0) {
                    p4 = p4.substring(0, v1_0);
                }
                return p4;
            } else {
                return 0;
            }
        } else {
            return "Lightweight DJI Goggles live viewer for DJI RC 2.           ";
        }
    }

    private static void kd(int p2)
    {
        int v0 = mod.goggleview.WebRtcGlue.kind;
        if (v0 != p2) {
            if (v0 != 0) {
                io.basco.djiaoa.WebRtcBroadcaster v1 = mod.goggleview.WebRtcGlue.b;
                if (v1 != null) {
                    v1.resetDecoder();
                }
            }
            mod.goggleview.WebRtcGlue.kind = p2;
            return;
        } else {
            return;
        }
    }

    public static CharSequence label()
    {
        if (mod.goggleview.WebRtcGlue.b == null) {
            return "WebRTC";
        } else {
            return a.y.tint2("WebRTC \u2611", 1128005632);
        }
    }

    private static String logStatus()
    {
        String v0_0 = mod.goggleview.WebRtcGlue.lp;
        if (v0_0 != null) {
            try {
                if (!v0_0.isAlive()) {
                    String v0_5 = v0_0.exitValue();
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("DIED, exit code ");
                    v1_2.append(v0_5);
                    return v1_2.toString();
                } else {
                    return "still running";
                }
            } catch (Throwable) {
                return "unknown";
            }
        } else {
            return "not running";
        }
    }

    private static void mark(int p7)
    {
        io.basco.djiaoa.WebRtcBroadcaster v3_3;
        long v0 = android.os.SystemClock.elapsedRealtime();
        if (p7 != 1) {
            mod.goggleview.WebRtcGlue.t2 = v0;
            v3_3 = mod.goggleview.WebRtcGlue.t1;
        } else {
            mod.goggleview.WebRtcGlue.t1 = v0;
            v3_3 = mod.goggleview.WebRtcGlue.t2;
        }
        int v2_1 = mod.goggleview.WebRtcGlue.src;
        if (v2_1 != p7) {
            if (v2_1 != 0) {
                if ((v0 - v3_3) > 1000) {
                    io.basco.djiaoa.WebRtcBroadcaster v3_2 = mod.goggleview.WebRtcGlue.b;
                    if (v3_2 != null) {
                        v3_2.resetDecoder();
                    }
                    mod.goggleview.WebRtcGlue.src = p7;
                    return;
                } else {
                    return;
                }
            } else {
                mod.goggleview.WebRtcGlue.src = p7;
                return;
            }
        } else {
            return;
        }
    }

    private void post(String p5)
    {
        if ((!p5.startsWith("WebRTC: ")) && (!p5.equals("WebRTC stopped"))) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new mod.goggleview.WebRtcGlue(this.a, 2, p5));
        }
        return;
    }

    private static void savePs(byte[] p3, int p4, int p5)
    {
        while (p5 > p4) {
            int v0_0 = (p5 - 1);
            if (p3[v0_0] != 0) {
                break;
            }
            p5 = v0_0;
        }
        if (p5 > p4) {
            int v0_2 = (p3[p4] & 31);
            if (v0_2 != 7) {
                if (v0_2 == 8) {
                    mod.goggleview.WebRtcGlue.pps = java.util.Arrays.copyOfRange(p3, p4, p5);
                }
            } else {
                mod.goggleview.WebRtcGlue.sps = java.util.Arrays.copyOfRange(p3, p4, p5);
                return;
            }
        }
        return;
    }

    private static void scanPs(byte[] p6)
    {
        int v0 = p6.length;
        if (v0 > 768) {
            v0 = 768;
        }
        int v1_1 = 0;
        int v2 = -1;
        while ((v1_1 + 3) < v0) {
            if ((p6[v1_1] != 0) || ((p6[(v1_1 + 1)] != 0) || (p6[(v1_1 + 2)] != 1))) {
                v1_1++;
            } else {
                if (v2 >= 0) {
                    mod.goggleview.WebRtcGlue.savePs(p6, v2, v1_1);
                }
                v1_1 += 3;
                v2 = v1_1;
            }
        }
        return;
    }

    public static void shareLog(android.content.Context p8)
    {
        try {
            Process v0_0 = Runtime.getRuntime();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("echo \'==== gv_session.log ====\'; cat \'");
            v6_1.append(new java.io.File(p8.getFilesDir(), "gv_session.log").getAbsolutePath());
            v6_1.append("\'; echo; echo \'==== gv_probe.log ====\'; cat \'");
            v6_1.append(new java.io.File(p8.getFilesDir(), "gv_probe.log").getAbsolutePath());
            v6_1.append("\'; echo; echo \'==== system props ====\'; getprop ro.product.model 2>&1; getprop ro.build.version.release 2>&1; getprop ro.build.fingerprint 2>&1; echo; echo \'==== ip addr ====\'; ip -4 addr 2>&1; echo; echo \'==== ip route / rule ====\'; ip route 2>&1; ip rule 2>&1; echo; echo \'==== ip link stats ====\'; ip -s link show 2>&1 | head -80; echo; echo \'==== /proc/net/wireless ====\'; cat /proc/net/wireless 2>&1; echo; echo \'==== /proc/net/snmp (Udp counters) ====\'; grep Udp: /proc/net/snmp 2>&1; echo; echo \'==== /proc/net/udp ====\'; head -40 /proc/net/udp 2>&1; echo; echo \'==== logcat snapshot (session logger: ");
            v6_1.append(mod.goggleview.WebRtcGlue.logStatus());
            v6_1.append(") ====\'; logcat -d -v threadtime \'*:V\'                                                                       ");
            StringBuilder v2_4 = v6_1.toString();
            java.io.BufferedReader v1_0 = new String[3];
            v1_0[0] = "sh";
            v1_0[1] = "-c";
            v1_0[2] = v2_4;
            java.io.BufferedReader v1_2 = new java.io.BufferedReader(new java.io.InputStreamReader(v0_0.exec(v1_0).getInputStream()));
            StringBuilder v2_9 = new StringBuilder();
        } catch (Throwable) {
            return;
        }
        while(true) {
            String v3_10 = v1_2.readLine();
            if (v3_10 == null) {
                break;
            }
            v2_9.append(v3_10);
            v2_9.append(10);
        }
        v2_9.insert(0, mod.goggleview.WifiReport.build(p8));
        if (android.os.Build$VERSION.SDK_INT >= 29) {
            mod.goggleview.WebRtcGlue.sv(p8, v2_9.toString());
            return;
        } else {
            String v3_16 = new android.content.Intent("android.intent.action.SEND");
            v3_16.setType("text/plain");
            v3_16.putExtra("android.intent.extra.TEXT", v2_9.toString());
            String v3_17 = android.content.Intent.createChooser(v3_16, "Share log");
            v3_17.addFlags(268435456);
            p8.startActivity(v3_17);
            return;
        }
    }

    public static void startLog(android.content.Context p6)
    {
        if (mod.goggleview.WebRtcGlue.lp == null) {
            try {
                mod.goggleview.WebRtcGlue.stopLog();
                String v0_3 = new java.io.File(p6.getFilesDir(), "gv_session.log");
                v0_3.delete();
                String v0_1 = v0_3.getAbsolutePath();
                String[] v1_1 = new String[21];
                v1_1[0] = "logcat";
                v1_1[1] = "-v";
                v1_1[2] = "threadtime";
                v1_1[3] = "-f";
                v1_1[4] = v0_1;
                v1_1[5] = "-r";
                v1_1[6] = "30720";
                v1_1[7] = "-n";
                v1_1[8] = "2";
                v1_1[9] = "*:W";
                v1_1[10] = "GVdec:V";
                v1_1[11] = "WebRtcBroadcaster:V";
                v1_1[12] = "VideoDecoder:V";
                v1_1[13] = "libjingle:V";
                v1_1[14] = "GVduml:V";
                v1_1[15] = "GVusb:V";
                v1_1[16] = "GVmap:V";
                v1_1[17] = "GvRtmp:V";
                v1_1[18] = "GVsei:V";
                v1_1[19] = "GVrec:V";
                mod.goggleview.WebRtcGlue.lp = Runtime.getRuntime().exec(v1_1);
            } catch (Throwable) {
            }
            return;
        } else {
            return;
        }
    }

    public static String status()
    {
        if (!mod.goggleview.WebRtcGlue.busy) {
            if (mod.goggleview.WebRtcGlue.b != null) {
                String v0_6 = mod.goggleview.WebRtcGlue.ip;
                if (v0_6 != null) {
                    StringBuilder v1_1 = new StringBuilder("on:");
                    v1_1.append(v0_6);
                    return v1_1.toString();
                } else {
                    return "busy";
                }
            } else {
                return "off";
            }
        } else {
            return "busy";
        }
    }

    private static void stopLog()
    {
        Process v0 = mod.goggleview.WebRtcGlue.lp;
        try {
            if (v0 != null) {
                mod.goggleview.WebRtcGlue.lp = 0;
                v0.destroy();
            }
        } catch (Throwable) {
        }
        return;
    }

    private static void sv(android.content.Context p4, String p5)
    {
        try {
            android.widget.Toast v0_6 = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.US).format(new java.util.Date());
            int v1_11 = new StringBuilder();
            v1_11.append("GoggleView_log_");
            v1_11.append(v0_6);
            v1_11.append(".txt");
            android.widget.Toast v0_1 = v1_11.toString();
            int v1_2 = new android.content.ContentValues();
            v1_2.put("_display_name", v0_1);
            v1_2.put("mime_type", "text/plain");
            v1_2.put("relative_path", "Download");
            String v2_6 = p4.getContentResolver();
            String v2_7 = v2_6.openOutputStream(v2_6.insert(android.provider.MediaStore$Downloads.EXTERNAL_CONTENT_URI, v1_2));
            v2_7.write(p5.getBytes());
            v2_7.close();
            int v1_4 = new StringBuilder();
            v1_4.append("Log saved to Downloads/");
            v1_4.append(v0_1);
            android.widget.Toast v0_3 = v1_4.toString();
        } catch (android.widget.Toast v0_4) {
            int v1_7 = new StringBuilder();
            v1_7.append("Log save failed: ");
            v1_7.append(v0_4);
            v0_3 = v1_7.toString();
        }
        android.widget.Toast.makeText(p4, v0_3, 1).show();
        return;
    }

    public static void toggle(android.content.Context p3)
    {
        if (!mod.goggleview.WebRtcGlue.busy) {
            Thread v1_2;
            mod.goggleview.WebRtcGlue.busy = 1;
            if (mod.goggleview.WebRtcGlue.b != null) {
                v1_2 = 1;
            } else {
                v1_2 = 0;
            }
            new Thread(new mod.goggleview.WebRtcGlue(p3.getApplicationContext(), v1_2, 0), "webrtc-ctl").start();
        }
        return;
    }

    public static void tune(org.webrtc.RtpSender p5)
    {
        try {
            if (p5 != null) {
                org.webrtc.RtpParameters v0 = p5.getParameters();
                org.webrtc.RtpParameters$DegradationPreference v1_1 = v0.encodings.iterator();
                while (v1_1.hasNext()) {
                    org.webrtc.RtpParameters$Encoding v2_1 = ((org.webrtc.RtpParameters$Encoding) v1_1.next());
                    v2_1.maxBitrateBps = Integer.valueOf(mod.goggleview.WebRtcGlue.mx);
                    v2_1.minBitrateBps = Integer.valueOf(mod.goggleview.WebRtcGlue.mn);
                    v2_1.maxFramerate = Integer.valueOf(30);
                    v2_1.scaleResolutionDownBy = Double.valueOf(4607182418800017408);
                }
                v0.degradationPreference = org.webrtc.RtpParameters$DegradationPreference.MAINTAIN_RESOLUTION;
                p5.setParameters(v0);
            }
        } catch (Throwable) {
        }
        return;
    }

    public Object invoke(Object p2, Object p3, Object p4)
    {
        return 0;
    }

    public void run()
    {
        int v0_0 = this.m;
        if (v0_0 == 2) {
            android.widget.Toast.makeText(this.a, this.t, 1).show();
            return;
        } else {
            if (v0_0 != 0) {
                mod.goggleview.WebRtcGlue.stopLog();
                String v1_1 = mod.goggleview.WebRtcGlue.b;
                mod.goggleview.WebRtcGlue.s = 0;
                mod.goggleview.WebRtcGlue.b = 0;
                mod.goggleview.WebRtcGlue.ip = 0;
                try {
                    if (v1_1 != null) {
                        v1_1.stop();
                    }
                } catch (String v1) {
                }
                mod.goggleview.WebRtcGlue.busy = 0;
                if (this.m != 3) {
                    this.post("WebRTC stopped");
                }
                return;
            } else {
                try {
                    mod.goggleview.WebRtcGlue.startLog(this.a);
                    int v0_4 = new io.basco.djiaoa.WebRtcBroadcaster(this.a, this);
                    String v1_7 = v0_4.start(8080);
                    mod.goggleview.WebRtcGlue.ip = mod.goggleview.WebRtcGlue.hostOf(v1_7);
                    mod.goggleview.WebRtcGlue.s = v0_4.getSink();
                    mod.goggleview.WebRtcGlue.b = v0_4;
                    int v2_5 = new StringBuilder();
                    v2_5.append("WebRTC: ");
                    v2_5.append(v1_7);
                    String v1_9 = v2_5.toString();
                } catch (String v1_10) {
                    int v2_8 = new StringBuilder();
                    v2_8.append("WebRTC failed: ");
                    v2_8.append(v1_10);
                    v1_9 = v2_8.toString();
                }
                mod.goggleview.WebRtcGlue.busy = 0;
                this.post(v1_9);
                return;
            }
        }
    }
}
