package mod.goggleview;
public final class GvGogWifi {
    static byte[] buf;
    static volatile int cmd;
    static int n;
    static volatile String res;
    static volatile boolean waiting;

    private GvGogWifi()
    {
        return;
    }

    static String ask(mod.goggleview.I p6, int p7)
    {
        mod.goggleview.GvGogWifi.res = 0;
        mod.goggleview.GvGogWifi.n = 0;
        mod.goggleview.GvGogWifi.cmd = p7;
        mod.goggleview.GvGogWifi.waiting = 1;
        int v2 = 0;
        do {
            p6.l(mod.goggleview.GvGogWifi.frame(p7), 0);
            int v3_0 = 0;
            if (mod.goggleview.GvGogWifi.res != null) {
                break;
            }
            Thread.sleep(50);
            v3_0++;
            if (v3_0 >= 30) {
                v2++;
            } else {
                while (mod.goggleview.GvGogWifi.res == null) {
                }
            }
        } while(v2 < 2);
        mod.goggleview.GvGogWifi.waiting = 0;
        return mod.goggleview.GvGogWifi.res;
    }

    static CharSequence col(String p5, int p6)
    {
        android.text.SpannableString v0_1 = new android.text.SpannableString(p5);
        v0_1.setSpan(new android.text.style.ForegroundColorSpan(p6), 0, p5.length(), 33);
        return v0_1;
    }

    static byte[] frame(int p6)
    {
        byte[] v0_1 = new byte[13];
        v0_1[0] = 85;
        v0_1[1] = 13;
        v0_1[2] = 4;
        v0_1[3] = ((byte) mod.goggleview.DumlProbe.crc8(v0_1, 0, 3));
        v0_1[4] = 2;
        v0_1[5] = 27;
        v0_1[7] = ((byte) p6);
        v0_1[8] = 64;
        v0_1[9] = 7;
        v0_1[10] = ((byte) p6);
        byte v3_8 = mod.goggleview.DumlProbe.crc16(v0_1, 0, 11);
        v0_1[11] = ((byte) v3_8);
        v0_1[12] = ((byte) (v3_8 >> 8));
        return v0_1;
    }

    public static void hook(android.widget.TextView p2, android.app.Activity p3)
    {
        p2.setOnClickListener(new mod.goggleview.GvGogWifi$R(0, p3));
        return;
    }

    static String nz(String p1)
    {
        if (p1 == null) {
            return "?";
        } else {
            return p1;
        }
    }

    static String query(java.io.FileInputStream p8, java.io.FileOutputStream p9, int p10)
    {
        p9.write(mod.goggleview.GvGogWifi.frame(p10));
        p9.flush();
        byte[] v1_1 = new byte[8192];
        int v2 = 0;
        byte[] v3_1 = new byte[2048];
        do {
            int v4 = p8.read(v3_1);
            if (v4 < 0) {
                return 0;
            } else {
                int v5 = (v2 + v4);
                if (v5 > 8192) {
                    v2 = 0;
                    v5 = v4;
                }
                System.arraycopy(v3_1, 0, v1_1, v2, v4);
                v2 = v5;
                String v6_2 = mod.goggleview.GvGogWifi.scan(v1_1, v2, p10);
            }
        } while(v6_2 == null);
        return v6_2;
    }

    static void row(android.text.SpannableStringBuilder p4, String p5, CharSequence p6, int p7, boolean p8)
    {
        int v0 = p4.length();
        p4.append(p5);
        p4.append("\t: ");
        p4.append(p6);
        if (p8) {
            p4.append("\n");
        }
        p4.setSpan(new android.text.style.TabStopSpan$Standard(p7), v0, p4.length(), 33);
        return;
    }

    public static void rx(byte[] p5, int p6)
    {
        if (mod.goggleview.GvGogWifi.waiting) {
            try {
                byte[] v0_1 = mod.goggleview.GvGogWifi.buf;
            } catch (Throwable) {
                return;
            }
            if (v0_1 == null) {
                v0_1 = new byte[131072];
                mod.goggleview.GvGogWifi.buf = v0_1;
            }
            int v1 = mod.goggleview.GvGogWifi.n;
            int v2 = (v1 + p6);
            if (v2 > v0_1.length) {
                v1 = 0;
                v2 = p6;
            }
            if (p6 > v0_1.length) {
                return;
            } else {
                System.arraycopy(p5, 0, v0_1, v1, p6);
                mod.goggleview.GvGogWifi.n = v2;
                int v3_3 = mod.goggleview.GvGogWifi.scan(v0_1, v2, mod.goggleview.GvGogWifi.cmd);
                if (v3_3 == 0) {
                    return;
                } else {
                    mod.goggleview.GvGogWifi.res = v3_3;
                    mod.goggleview.GvGogWifi.waiting = 0;
                    return;
                }
            }
        } else {
            return;
        }
    }

    static String scan(byte[] p8, int p9, int p10)
    {
        int v0_0 = 0;
        while ((v0_0 + 13) <= p9) {
            if ((p8[v0_0] == 85) && (mod.goggleview.DumlProbe.crc8(p8, v0_0, 3) == (p8[(v0_0 + 3)] & 255))) {
                int v1_5 = (((p8[(v0_0 + 2)] & 3) << 8) | (p8[(v0_0 + 1)] & 255));
                if (v1_5 >= 13) {
                    int v2_4 = (v0_0 + v1_5);
                    if (v2_4 > p9) {
                        break;
                    }
                    if (mod.goggleview.DumlProbe.crc16(p8, v0_0, (v1_5 - 2)) == ((p8[(v2_4 - 2)] & 255) | ((p8[(v2_4 - 1)] & 255) << 8))) {
                        if (((p8[(v0_0 + 8)] & 128) == 0) || ((p8[(v0_0 + 9)] != 7) || (p8[(v0_0 + 10)] != p10))) {
                            v0_0 += v1_5;
                        } else {
                            int v3_11 = (v0_0 + 11);
                            int v4_5 = (v1_5 - 13);
                            if ((v4_5 < 2) || (p8[v3_11] != 0)) {
                                return "(unavailable)";
                            } else {
                                int v5_8 = (p8[(v3_11 + 1)] & 255);
                                int v4_6 = (v4_5 - 2);
                                if (v5_8 > v4_6) {
                                    v5_8 = v4_6;
                                }
                                return new String(p8, (v3_11 + 2), v5_8, "UTF-8");
                            }
                        }
                    }
                }
            }
            v0_0++;
        }
        return 0;
    }

    public static void start(android.app.Activity p2)
    {
        new Thread(new mod.goggleview.GvGogWifi$R(1, p2)).start();
        return;
    }

    static void toast(android.app.Activity p2, String p3)
    {
        mod.goggleview.GvGogWifi$R v0_1 = new mod.goggleview.GvGogWifi$R(4, p2);
        v0_1.a = p3;
        p2.runOnUiThread(v0_1);
        return;
    }
}
