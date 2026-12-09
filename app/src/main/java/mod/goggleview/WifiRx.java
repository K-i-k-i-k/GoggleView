package mod.goggleview;
public final class WifiRx implements java.lang.Runnable {
    private static long gvB;
    private static double gvM;
    private static long gvT;
    private static mod.goggleview.WifiRx inst;
    private final mod.goggleview.MainActivity act;
    private int cBad;
    private int cDrop;
    private int cFrm;
    private int cIdr;
    private int cOth;
    private int cPkt;
    private int cPps;
    private int cProbe;
    private int cRaw;
    private int cReq;
    private int cSl;
    private int cSps;
    private java.net.DatagramPacket dp;
    private int[] fmTick;
    private long[] fmTime;
    private int gs;
    private boolean haveDel;
    private boolean haveSeq;
    private boolean haveSess;
    private int hi;
    private long lastAck;
    private int lastDel;
    private long lastForce;
    private long lastIdr;
    private long lastLog;
    private long lastProbe;
    private long lastStatus;
    private long lastVideo;
    private final int mode;
    private byte[] rbuf;
    private boolean receiving;
    private java.net.InetSocketAddress remote;
    private java.util.Random rnd;
    private volatile boolean run;
    private int[] sCnt;
    private byte[][][] sFr;
    private int[] sGot;
    private int[] sId;
    private long[] sTime;
    private long sessStart;
    private int session;
    private java.net.DatagramSocket sock;
    private int spsHash;
    private boolean spsSeen;
    private byte[] st;
    private int[] t1Tick;
    private int tick;
    private byte[] tier;

    public WifiRx(mod.goggleview.MainActivity p2)
    {
        this(p2, 0);
        return;
    }

    public WifiRx(mod.goggleview.MainActivity p4, int p5)
    {
        this.act = p4;
        this.mode = p5;
        if (p5 == 0) {
            byte[][][] v1_9 = new byte[4096];
            this.rbuf = v1_9;
            byte[][][] v1_10 = new byte[8192];
            this.st = v1_10;
            byte[][][] v1_0 = new int[8192];
            this.fmTick = v1_0;
            byte[][][] v1_1 = new long[8192];
            this.fmTime = v1_1;
            byte[][][] v1_2 = new byte[8192];
            this.tier = v1_2;
            byte[][][] v1_3 = new int[8192];
            this.t1Tick = v1_3;
            byte[][][] v1_4 = new int[8];
            this.sId = v1_4;
            byte[][][] v1_5 = new int[8];
            this.sCnt = v1_5;
            byte[][][] v1_6 = new int[8];
            this.sGot = v1_6;
            byte[][][] v1_7 = new long[8];
            this.sTime = v1_7;
            byte[][][] v1_8 = new byte[][][8];
            this.sFr = v1_8;
            return;
        } else {
            return;
        }
    }

    private byte[] ack0()
    {
        byte[] v0_1 = new byte[34];
        v0_1[0] = 34;
        v0_1[1] = 128;
        byte v1_11 = this.gs;
        v0_1[2] = ((byte) v1_11);
        v0_1[3] = ((byte) (v1_11 >> 8));
        v0_1[6] = 4;
        byte v1_4 = (this.hi << 3);
        byte v2_0 = ((byte) v1_4);
        v0_1[8] = v2_0;
        v0_1[10] = v2_0;
        byte v1_6 = ((byte) (v1_4 >> 8));
        v0_1[9] = v1_6;
        v0_1[11] = v1_6;
        v0_1[7] = ((byte) mod.goggleview.WifiRx.xor(v0_1));
        return v0_1;
    }

    private byte[] ackMap(int p15)
    {
        int v0 = (p15 + 1);
        if (v0 < 32) {
            v0 = 32;
        }
        if (v0 > 98) {
            v0 = 98;
        }
        int v1_1 = (v0 - this.newK());
        if (v1_1 < 64) {
            v1_1 = 64;
        }
        if (v1_1 > 98) {
            v1_1 = 98;
        }
        int v2_2;
        if (v1_1 > v0) {
            v2_2 = v0;
        } else {
            v2_2 = v1_1;
        }
        int v3_1 = (this.hi - v0);
        byte[] v4 = new byte[v2_2];
        byte[] v5 = new byte[v2_2];
        byte[] v6 = this.st;
        int v7 = this.tick;
        int v8_1 = 0;
        while (v8_1 < v2_2) {
            byte[] v9_2 = (((v3_1 + v8_1) + 1) & 8191);
            int v10_3 = v6[v9_2];
            if (v10_3 != 1) {
                if ((v10_3 == 2) && ((((v0 - v8_1) - 1) >= 4) && ((v7 - this.fmTick[v9_2]) >= 1))) {
                    int v10_10 = this.tier[v9_2];
                    if (v10_10 < 2) {
                        if (v10_10 == 1) {
                            if ((v7 - this.t1Tick[v9_2]) < 2) {
                                v4[v8_1] = 1;
                                v8_1++;
                            }
                        } else {
                            v4[v8_1] = 1;
                        }
                    }
                    v4[v8_1] = 2;
                }
            } else {
                v5[v8_1] = 3;
            }
        }
        int v8_0 = 0;
        byte[] v9_3 = 2;
        do {
            int v10_1 = 0;
            if ((v10_1 < v2_2) && (v8_0 < 24)) {
                if (v4[v10_1] == v9_3) {
                    v5[v10_1] = v9_3;
                    v8_0++;
                    byte v11_4 = (((v3_1 + v10_1) + 1) & 8191);
                    int[] v12_3 = this.tier;
                    if (v9_3 != 1) {
                        v12_3[v11_4] = v9_3;
                    } else {
                        if (v12_3[v11_4] == 0) {
                            v12_3[v11_4] = 1;
                            this.t1Tick[v11_4] = this.tick;
                        }
                    }
                }
                v10_1++;
                while ((v10_1 >= v2_2) || (v8_0 >= 24)) {
                }
            }
            v9_3--;
        } while(v9_3 > null);
        this.cReq = (this.cReq + v8_0);
        byte[] v9_4 = new byte[(((v2_2 + 3) >> 2) + 34)];
        int v10_0 = 0;
        while (v10_0 < v2_2) {
            int[] v12_1 = ((v10_0 >> 2) + 16);
            v9_4[v12_1] = (((v5[v10_0] & 3) << ((v10_0 & 3) << 1)) | v9_4[v12_1]);
            v10_0++;
        }
        int v10_21 = (v9_4.length | 32768);
        v9_4[0] = ((byte) v10_21);
        v9_4[1] = ((byte) (v10_21 >> 8));
        int v10_24 = this.gs;
        v9_4[2] = ((byte) v10_24);
        v9_4[3] = ((byte) (v10_24 >> 8));
        v9_4[6] = 4;
        int v10_28 = (v3_1 << 3);
        v9_4[8] = ((byte) v10_28);
        v9_4[9] = ((byte) (v10_28 >> 8));
        int v10_32 = (this.hi << 3);
        v9_4[10] = ((byte) v10_32);
        v9_4[11] = ((byte) (v10_32 >> 8));
        v9_4[12] = ((byte) v2_2);
        v9_4[14] = 1;
        v9_4[7] = ((byte) mod.goggleview.WifiRx.xor(v9_4));
        return v9_4;
    }

    private boolean anyComplete()
    {
        int v3 = 0;
        while (v3 < 8) {
            if ((this.sId[v3] < 0) || (this.sGot[v3] != this.sCnt[v3])) {
                v3++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    private void closeSock()
    {
        java.net.DatagramSocket v0 = this.sock;
        this.sock = 0;
        try {
            if (v0 != null) {
                v0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    private void deliverSlot(int p12)
    {
        int[] v0_1 = this.sFr[p12];
        int v1_4 = this.sCnt[p12];
        int v2_4 = 0;
        int v3 = 0;
        while (v2_4 < v1_4) {
            v3 += v0_1[v2_4].length;
            v2_4++;
        }
        byte[] v4_2 = new byte[v3];
        int v2_3 = 0;
        int v5 = 0;
        while (v2_3 < v1_4) {
            long v6_2 = v0_1[v2_3];
            int v7 = v6_2.length;
            System.arraycopy(v6_2, 0, v4_2, v5, v7);
            v5 += v7;
            v2_3++;
        }
        int[] v0_2 = this.sId;
        this.lastDel = v0_2[p12];
        v0_2[p12] = -1;
        this.cFrm = (this.cFrm + 1);
        this.scan(v4_2, v3);
        this.act.wifiFeed(v4_2, v3);
        mod.goggleview.WifiRx.gvCount(v3);
        long v6_1 = android.os.SystemClock.elapsedRealtime();
        this.lastVideo = v6_1;
        if (!this.receiving) {
            this.receiving = 1;
            this.lastStatus = v6_1;
            this.post(1);
        }
        return;
    }

    private void dropSlot(int p4)
    {
        int[] v0 = this.sId;
        this.lastDel = v0[p4];
        v0[p4] = -1;
        this.cDrop = (this.cDrop + 1);
        return;
    }

    private void expire()
    {
        this.tick = (this.tick + 1);
        long v1 = android.os.SystemClock.elapsedRealtime();
        int v3 = this.hi;
        byte[] v4 = this.st;
        long[] v5 = this.fmTime;
        int v6 = 0;
        long v12 = mod.goggleview.WifiTune.expireMs();
        while (v6 < 200) {
            int v8_1 = ((v3 - v6) & 8191);
            if ((v4[v8_1] == 2) && ((v1 - v5[v8_1]) > v12)) {
                v4[v8_1] = 3;
            }
            v6++;
        }
        return;
    }

    private int findSlot(int p5)
    {
        int v1_0 = 0;
        while (v1_0 < 8) {
            if (this.sId[v1_0] == p5) {
                return v1_0;
            } else {
                v1_0++;
            }
        }
        return -1;
    }

    private int freeSlot()
    {
        int v1_0 = 0;
        while (v1_0 < 8) {
            if (this.sId[v1_0] < 0) {
                return v1_0;
            } else {
                v1_0++;
            }
        }
        return -1;
    }

    public static declared_synchronized void gvCount(int p4)
    {
        mod.goggleview.WifiRx.gvB = (mod.goggleview.WifiRx.gvB + ((long) p4));
        return;
    }

    public static declared_synchronized double gvRate()
    {
        double v0_0 = android.os.SystemClock.elapsedRealtime();
        double v2_2 = mod.goggleview.WifiRx.gvT;
        if (v2_2 != 0) {
            double v2_7 = (- (v2_2 - v0_0));
            if (v2_7 >= 1000) {
                double v2_5;
                double v10_4 = (((((double) mod.goggleview.WifiRx.gvB) * 4620693217682128896) / 4696837146684686336) / (((double) v2_7) / 4652007308841189376));
                double v2_3 = mod.goggleview.WifiRx.gvM;
                if (v2_3 > 0) {
                    v2_5 = ((v2_3 * 4604930618986332160) + (v10_4 * 4598175219545276416));
                } else {
                    v2_5 = v10_4;
                }
                mod.goggleview.WifiRx.gvM = v2_5;
                mod.goggleview.WifiRx.gvT = v0_0;
                mod.goggleview.WifiRx.gvB = 0;
            }
        } else {
            mod.goggleview.WifiRx.gvT = v0_0;
            mod.goggleview.WifiRx.gvB = 0;
        }
        return mod.goggleview.WifiRx.gvM;
    }

    public static declared_synchronized void gvReset()
    {
        mod.goggleview.WifiRx.gvB = 0;
        mod.goggleview.WifiRx.gvT = 0;
        mod.goggleview.WifiRx.gvM = 0;
        return;
    }

    public static String liveStat()
    {
        String v0_0 = mod.goggleview.WifiRx.inst;
        if (v0_0 != null) {
            int v2 = v0_0.cDrop;
            int v3 = v0_0.cReq;
            String v4_6 = (v0_0.cFrm + v2);
            if (v4_6 == null) {
                v4_6 = 1;
            }
            int v5_1 = ((v2 * 1000) / v4_6);
            String v0_2 = new StringBuilder();
            v0_2.append("Dropped ");
            v0_2.append(v2);
            v0_2.append(" frames (");
            v0_2.append((v5_1 / 10));
            v0_2.append(".");
            v0_2.append((v5_1 % 10));
            v0_2.append("%), resend requests ");
            v0_2.append(v3);
            return v0_2.toString();
        } else {
            return "No Wi-Fi link yet";
        }
    }

    private void logFirst(int p7)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("Wi-Fi first datagram len=");
        v0_1.append(p7);
        v0_1.append(" hdr=");
        int v3 = 0;
        if (p7 > 24) {
            p7 = 24;
        }
        while (v3 < p7) {
            v0_1.append(Integer.toHexString((this.rbuf[v3] & 255)));
            v0_1.append(" ");
            v3++;
        }
        mod.goggleview.GvMap.log(v0_1.toString());
        return;
    }

    private void logStats()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("Wi-Fi stats raw=");
        v0_1.append(this.cRaw);
        v0_1.append(" bad=");
        v0_1.append(this.cBad);
        v0_1.append(" pkt=");
        v0_1.append(this.cPkt);
        v0_1.append(" frames=");
        v0_1.append(this.cFrm);
        v0_1.append(" dropped=");
        v0_1.append(this.cDrop);
        v0_1.append(" rtxReq=");
        v0_1.append(this.cReq);
        v0_1.append(" probes=");
        v0_1.append(this.cProbe);
        v0_1.append(" nalSps=");
        v0_1.append(this.cSps);
        v0_1.append(" nalPps=");
        v0_1.append(this.cPps);
        v0_1.append(" nalIdr=");
        v0_1.append(this.cIdr);
        v0_1.append(" nalSlice=");
        v0_1.append(this.cSl);
        v0_1.append(" nalOther=");
        v0_1.append(this.cOth);
        mod.goggleview.GvMap.log(v0_1.toString());
        mod.goggleview.GvMap.log(this.act.wifiDec());
        return;
    }

    private void loop()
    {
        this.rnd = new java.util.Random();
        this.resetState();
        while (this.run) {
            try {
                if ((this.sock != null) || (this.open())) {
                    long v2_0 = android.os.SystemClock.elapsedRealtime();
                    if (!this.receiving) {
                        if ((v2_0 - this.lastProbe) >= 1000) {
                            this.sendProbe();
                            this.lastProbe = v2_0;
                            if ((v2_0 - this.sessStart) >= 5000) {
                                this.newSession();
                            }
                        }
                    } else {
                        if ((v2_0 - this.lastVideo) > 3000) {
                            this.post(2);
                            this.resetState();
                        }
                    }
                    this.recvOnce();
                    this.pump();
                    long v2_1 = android.os.SystemClock.elapsedRealtime();
                    if ((this.haveSess) && ((v2_1 - this.lastAck) >= mod.goggleview.WifiTune.ackMs())) {
                        this.sendAck();
                        this.lastAck = v2_1;
                    }
                    if ((v2_1 - this.lastLog) >= 2000) {
                        this.lastLog = v2_1;
                        this.logStats();
                    }
                    if ((this.receiving) && ((v2_1 - this.lastStatus) >= 1000)) {
                        this.post(1);
                        this.lastStatus = v2_1;
                    }
                } else {
                    this.nap();
                }
            } catch (int v0_15) {
                if (!this.run) {
                    break;
                }
                long v2_3 = new StringBuilder();
                v2_3.append("Wi-Fi: error ");
                v2_3.append(v0_15);
                mod.goggleview.GvMap.log(v2_3.toString());
                if (this.receiving) {
                    this.post(2);
                }
                this.resetState();
                this.nap();
            }
        }
        this.closeSock();
        return;
    }

    private void markGap(int p13)
    {
        int v0 = this.hi;
        byte[] v1 = this.st;
        int[] v2 = this.fmTick;
        long[] v3 = this.fmTime;
        byte[] v4 = this.tier;
        int v5 = this.tick;
        long v6 = android.os.SystemClock.elapsedRealtime();
        int v8 = 1;
        while (v8 < p13) {
            if (((p13 - v8) - 1) < 200) {
                int v9_3 = ((v0 + v8) & 8191);
                v1[v9_3] = 2;
                v2[v9_3] = v5;
                v3[v9_3] = v6;
                v4[v9_3] = 0;
            }
            v8++;
        }
        return;
    }

    private void nap()
    {
        try {
            Thread.sleep(1000);
        } catch (Throwable) {
        }
        return;
    }

    private int newK()
    {
        int v2_0 = 0;
        while (v2_0 < 200) {
            if (this.st[((this.hi - v2_0) & 8191)] == 2) {
                return v2_0;
            } else {
                v2_0++;
            }
        }
        return 0;
    }

    private void newSession()
    {
        this.session = ((this.rnd.nextInt() & 65535) | 1);
        this.sessStart = android.os.SystemClock.elapsedRealtime();
        return;
    }

    private int newSlot(int p8, int p9)
    {
        int v0 = this.freeSlot();
        if (v0 < 0) {
            v0 = this.oldestSlot();
            this.dropSlot(v0);
        }
        this.sId[v0] = p8;
        this.sCnt[v0] = p9;
        this.sGot[v0] = 0;
        this.sTime[v0] = android.os.SystemClock.elapsedRealtime();
        byte[][][] v1_2 = this.sFr;
        byte[][] v2_1 = v1_2[v0];
        if (v2_1 != null) {
            java.util.Arrays.fill(v2_1, 0);
        } else {
            byte[][] v2_2 = new byte[][128];
            v1_2[v0] = v2_2;
        }
        return v0;
    }

    private int oldK()
    {
        int v2_0 = 199;
        while (v2_0 >= 0) {
            if (this.st[((this.hi - v2_0) & 8191)] == 2) {
                return v2_0;
            } else {
                v2_0--;
            }
        }
        return -1;
    }

    private int oldestSlot()
    {
        int[] v0 = this.sId;
        int v1 = 256;
        int v2 = -1;
        int v3 = 0;
        while (v3 < 8) {
            int v4_2 = v0[v3];
            if (v4_2 >= 0) {
                int v4_0 = this.ordOf(v4_2);
                if (v4_0 < v1) {
                    v1 = v4_0;
                    v2 = v3;
                }
            }
            v3++;
        }
        return v2;
    }

    private void onPacket(int p7)
    {
        int v1_5 = (this.cRaw + 1);
        this.cRaw = v1_5;
        if (v1_5 == 1) {
            this.logFirst(p7);
        }
        if (p7 < 8) {
            this.cBad = (this.cBad + 1);
        } else {
            byte[] v0_1 = this.rbuf;
            if ((!this.dp.getAddress().equals(this.remote.getAddress())) || (((((v0_1[0] & 255) | ((v0_1[1] & 255) << 8)) & 32767) != p7) || (mod.goggleview.WifiRx.xor(v0_1) != (v0_1[7] & 255)))) {
            } else {
                if ((v0_1[6] & 255) == 2) {
                    this.gs = ((v0_1[2] & 255) | ((v0_1[3] & 255) << 8));
                    this.haveSess = 1;
                    this.cPkt = (this.cPkt + 1);
                    this.track(((((v0_1[4] & 255) | ((v0_1[5] & 255) << 8)) >> 3) & 8191));
                    this.onVideo(p7);
                    return;
                }
            }
        }
        return;
    }

    private void onVideo(int p11)
    {
        if (p11 >= 20) {
            byte[] v0_1 = this.rbuf;
            int v1_2 = (v0_1[16] & 255);
            int v2_3 = (v0_1[17] & 255);
            int v3 = (v2_3 & 127);
            int v2_0 = (v2_3 >> 7);
            int v4_2 = (v0_1[18] & 255);
            int v5_6 = (((((v0_1[19] & 255) << 8) | v4_2) << 1) | v2_0);
            if (v3 > 0) {
                if (v5_6 >= v3) {
                    v5_6 = (((v4_2 & 31) << 1) | v2_0);
                }
                if ((v5_6 >= 0) && (v5_6 < v3)) {
                    if (!this.haveDel) {
                        this.lastDel = ((v1_2 - 1) & 255);
                        this.haveDel = 1;
                    }
                    if (this.ordOf(v1_2) < 128) {
                        int v6_7 = this.findSlot(v1_2);
                        if (v6_7 >= 0) {
                            if (this.sCnt[v6_7] != v3) {
                                return;
                            }
                        } else {
                            v6_7 = this.newSlot(v1_2, v3);
                        }
                        int[] v7_4 = this.sFr[v6_7];
                        if (v7_4[v5_6] == 0) {
                            v7_4[v5_6] = java.util.Arrays.copyOfRange(v0_1, 20, p11);
                            int[] v7_5 = this.sGot;
                            v7_5[v6_7] = (v7_5[v6_7] + 1);
                        }
                        this.pump();
                    }
                }
            }
        }
        return;
    }

    private boolean open()
    {
        mod.goggleview.MainActivity v0 = this.act;
        if (mod.goggleview.IntegrityGuard.valid(v0)) {
            android.net.ConnectivityManager v1_2 = ((android.net.ConnectivityManager) v0.getSystemService("connectivity"));
            if (v1_2 != null) {
                android.net.Network[] v2 = v1_2.getAllNetworks();
                if (v2 != null) {
                    int v3 = v2.length;
                    int v4 = 0;
                    while (v4 < v3) {
                        android.net.Network v5 = v2[v4];
                        v4++;
                        java.net.DatagramSocket v6_0 = v1_2.getLinkProperties(v5);
                        if (v6_0 != null) {
                            java.net.DatagramSocket v6_2 = v6_0.getLinkAddresses().iterator();
                            while (v6_2.hasNext()) {
                                java.net.InetAddress v7_3 = ((android.net.LinkAddress) v6_2.next()).getAddress();
                                if ((v7_3 instanceof java.net.Inet4Address)) {
                                    int v8_2 = v7_3.getHostAddress();
                                    if ((v8_2.startsWith("192.168.2.")) && (!v8_2.equals("192.168.2.1"))) {
                                        java.net.DatagramSocket v6_4 = new java.net.DatagramSocket(0);
                                        v6_4.setReuseAddress(1);
                                        v5.bindSocket(v6_4);
                                        v6_4.setReceiveBufferSize(mod.goggleview.WifiTune.bufBytes());
                                        v6_4.bind(new java.net.InetSocketAddress(v7_3, 12346));
                                        v6_4.setSoTimeout(20);
                                        this.remote = new java.net.InetSocketAddress(java.net.InetAddress.getByName("192.168.2.1"), 9003);
                                        this.dp = new java.net.DatagramPacket(this.rbuf, 4096);
                                        this.sock = v6_4;
                                        int v8_14 = new StringBuilder();
                                        v8_14.append("Wi-Fi: goggles socket bound ");
                                        v8_14.append(v7_3);
                                        mod.goggleview.GvMap.log(v8_14.toString());
                                        return 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    private int ordOf(int p2)
    {
        return (((p2 - this.lastDel) - 1) & 255);
    }

    private void post(int p3)
    {
        mod.goggleview.MainActivity v1 = this.act;
        v1.wifiPost(new mod.goggleview.WifiRx(v1, p3));
        return;
    }

    private void pump()
    {
        while(true) {
            long v0 = android.os.SystemClock.elapsedRealtime();
            int v2 = this.oldestSlot();
            if (v2 < 0) {
                break;
            }
            if (this.sGot[v2] != this.sCnt[v2]) {
                long v3_2 = (v0 - this.sTime[v2]);
                if ((v3_2 <= 300) && ((v3_2 <= mod.goggleview.WifiTune.frameWaitMs()) || (!this.anyComplete()))) {
                    break;
                }
                this.dropSlot(v2);
            } else {
                this.deliverSlot(v2);
            }
        }
        return;
    }

    private void recvOnce()
    {
        try {
            java.net.DatagramSocket v0 = this.sock;
        } catch (java.net.SocketTimeoutException) {
            return;
        }
        if (v0 == null) {
            return;
        } else {
            java.net.DatagramPacket v1 = this.dp;
            v1.setLength(4096);
            v0.receive(v1);
            this.onPacket(v1.getLength());
            return;
        }
    }

    private void resetState()
    {
        mod.goggleview.WifiRx.gvReset();
        this.closeSock();
        this.receiving = 0;
        this.haveSess = 0;
        this.haveSeq = 0;
        this.haveDel = 0;
        this.hi = 0;
        this.tick = 0;
        this.lastDel = 0;
        this.cRaw = 0;
        this.spsSeen = 0;
        this.spsHash = 0;
        this.lastIdr = 0;
        this.lastForce = 0;
        this.lastProbe = 0;
        this.lastAck = 0;
        java.util.Arrays.fill(this.st, 0);
        java.util.Arrays.fill(this.sId, -1);
        this.newSession();
        return;
    }

    private void scan(byte[] p13, int p14)
    {
        long v8 = android.os.SystemClock.elapsedRealtime();
        int v0 = 0;
        int v1 = (p14 - 4);
        while (v0 < v1) {
            if ((p13[v0] != 0) || ((p13[(v0 + 1)] != 0) || (p13[(v0 + 2)] != 1))) {
                v0++;
            } else {
                int v3_2 = (v0 + 3);
                mod.goggleview.MainActivity v2_7 = (p13[v3_2] & 31);
                if (v2_7 != 5) {
                    if (v2_7 != 7) {
                        if (v2_7 != 8) {
                            if (v2_7 != 1) {
                                this.cOth = (this.cOth + 1);
                            } else {
                                this.cSl = (this.cSl + 1);
                            }
                        } else {
                            this.cPps = (this.cPps + 1);
                        }
                    } else {
                        this.cSps = (this.cSps + 1);
                        this.spsSeen = 1;
                        if (this.lastIdr == 0) {
                            this.lastIdr = v8;
                        }
                        this.spsCheck(p13, v3_2, p14);
                    }
                } else {
                    this.cIdr = (this.cIdr + 1);
                    this.lastIdr = v8;
                }
                v0 += 3;
            }
        }
        if ((this.spsSeen) && (((v8 - this.lastIdr) > 1500) && ((v8 - this.lastForce) > 500))) {
            this.lastForce = v8;
            this.act.wifiForce();
        }
        return;
    }

    private void sendAck()
    {
        byte[] v1;
        this.expire();
        int v0 = this.oldK();
        if (v0 < 0) {
            v1 = this.ack0();
        } else {
            v1 = this.ackMap(v0);
        }
        this.tx(v1);
        return;
    }

    private void sendProbe()
    {
        this.cProbe = (this.cProbe + 1);
        byte[] v0_3 = new byte[48];
        v0_3 = {48, -128, 58, -35, 0, 0, 0, 87, -48, -23, 100, 0, 100, 0, -64, 5, 20, 0, 0, 10, 0, 100, 0, 100, 0, -64, 5, 20, 0, 0, 100, 0, 20, 0, 100, 0, -64, 5, 20, 0, 0, 100, 0, 1, 1, 4, 10, 2};
        byte v1_4 = this.session;
        v0_3[2] = ((byte) v1_4);
        v0_3[3] = ((byte) (v1_4 >> 8));
        v0_3[7] = ((byte) mod.goggleview.WifiRx.xor(v0_3));
        this.tx(v0_3);
        return;
    }

    public static void shutdown()
    {
        void v0 = mod.goggleview.WifiRx.inst;
        if (v0 != 0) {
            v0.run = 0;
            v0.closeSock();
            mod.goggleview.WifiRx.inst = 0;
        }
        return;
    }

    private void spsCheck(byte[] p10, int p11, int p12)
    {
        int v0_0 = 0;
        int v1_0 = 0;
        while (v1_0 < 40) {
            int v3_1 = (p11 + v1_0);
            if (v3_1 >= p12) {
                break;
            }
            v0_0 = ((v0_0 * 31) + p10[v3_1]);
            v1_0++;
        }
        if (v0_0 != this.spsHash) {
            this.spsHash = v0_0;
            String v4_0 = new StringBuilder();
            v4_0.append("Wi-Fi SPS changed hash=");
            v4_0.append(v0_0);
            v4_0.append(" hex=");
            int v1_1 = 0;
            while (v1_1 < 24) {
                int v3_0 = (p11 + v1_1);
                if (v3_0 >= p12) {
                    break;
                }
                v4_0.append(Integer.toHexString((p10[v3_0] & 255)));
                v4_0.append(" ");
                v1_1++;
            }
            mod.goggleview.GvMap.log(v4_0.toString());
        }
        return;
    }

    private void track(int p7)
    {
        if (this.haveSeq) {
            int v0_1 = this.hi;
            int v1_4 = ((p7 - v0_1) & 8191);
            byte[] v3 = this.st;
            if (v1_4 != 0) {
                if (v1_4 >= 4096) {
                    if (((v0_1 - p7) & 8191) < 200) {
                        v3[p7] = 1;
                    }
                    return;
                } else {
                    this.markGap(v1_4);
                    v3[p7] = 1;
                    this.hi = p7;
                    return;
                }
            } else {
                v3[p7] = 1;
                return;
            }
        } else {
            this.hi = p7;
            this.haveSeq = 1;
            this.st[p7] = 1;
            return;
        }
    }

    private void tx(byte[] p4)
    {
        java.net.DatagramSocket v1 = this.sock;
        if (v1 != null) {
            v1.send(new java.net.DatagramPacket(p4, p4.length, this.remote));
        }
        return;
    }

    private static int xor(byte[] p3)
    {
        int v0_0 = 0;
        int v1 = 0;
        while (v1 < 7) {
            v0_0 ^= (p3[v1] & 255);
            v1++;
        }
        return (v0_0 & 255);
    }

    public void run()
    {
        int v0 = this.mode;
        if (v0 != 0) {
            this.act.wifiUi(v0);
            return;
        } else {
            mod.goggleview.WifiBoost.up(this.act);
            this.loop();
            mod.goggleview.WifiBoost.down();
            return;
        }
    }

    public void start()
    {
        mod.goggleview.WifiRx.inst = this;
        this.run = 1;
        Thread v0_2 = new Thread(this, "wifi-rx");
        v0_2.setDaemon(1);
        v0_2.start();
        return;
    }
}
