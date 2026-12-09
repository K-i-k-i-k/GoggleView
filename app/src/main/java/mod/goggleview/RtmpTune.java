package mod.goggleview;
public final class RtmpTune {
    static int auto;
    static int boost;
    static int buf;
    static int delay;
    static int lBuf;
    static int lPort;
    static int lTmo;
    static int lWin;
    static int note;
    static int open;
    static volatile String peer;
    static int port;
    static int repl;
    static int tmo;
    static volatile long vBytes;
    static volatile long vFrames;
    static int win;

    static RtmpTune()
    {
        mod.goggleview.RtmpTune.defaults();
        mod.goggleview.RtmpTune.latch();
        mod.goggleview.RtmpTune.peer = "-";
        return;
    }

    public static boolean boostOn()
    {
        if (mod.goggleview.RtmpTune.boost == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int bufBytes()
    {
        return (mod.goggleview.RtmpTune.lBuf * 1024);
    }

    static void defaults()
    {
        mod.goggleview.RtmpTune.buf = 0;
        mod.goggleview.RtmpTune.tmo = 2;
        mod.goggleview.RtmpTune.win = 2500;
        mod.goggleview.RtmpTune.boost = 1;
        mod.goggleview.RtmpTune.port = 4321;
        mod.goggleview.RtmpTune.delay = 250;
        mod.goggleview.RtmpTune.repl = 1;
        mod.goggleview.RtmpTune.open = 1;
        mod.goggleview.RtmpTune.note = 1;
        mod.goggleview.RtmpTune.auto = 0;
        return;
    }

    public static int delayMs()
    {
        return mod.goggleview.RtmpTune.delay;
    }

    public static void frame(int p4)
    {
        mod.goggleview.RtmpTune.vBytes = (mod.goggleview.RtmpTune.vBytes + ((long) p4));
        mod.goggleview.RtmpTune.vFrames = (mod.goggleview.RtmpTune.vFrames + 1);
        return;
    }

    static int get(int p1)
    {
        switch (p1) {
            case 0:
                return mod.goggleview.RtmpTune.buf;
            case 1:
                return mod.goggleview.RtmpTune.tmo;
            case 2:
                return mod.goggleview.RtmpTune.win;
            case 3:
                return mod.goggleview.RtmpTune.boost;
            case 4:
                return mod.goggleview.RtmpTune.port;
            case 5:
                return mod.goggleview.RtmpTune.delay;
            case 6:
                return mod.goggleview.RtmpTune.repl;
            case 7:
                return mod.goggleview.RtmpTune.open;
            case 8:
                return mod.goggleview.RtmpTune.note;
            case 9:
                return mod.goggleview.RtmpTune.auto;
            default:
                return -1;
        }
    }

    static void latch()
    {
        mod.goggleview.RtmpTune.lBuf = mod.goggleview.RtmpTune.buf;
        mod.goggleview.RtmpTune.lTmo = mod.goggleview.RtmpTune.tmo;
        mod.goggleview.RtmpTune.lWin = mod.goggleview.RtmpTune.win;
        mod.goggleview.RtmpTune.lPort = 4321;
        return;
    }

    public static void load(android.content.Context p4)
    {
        try {
            android.content.SharedPreferences v0_1 = p4.getSharedPreferences("goggleview_prefs", 0);
            mod.goggleview.RtmpTune.buf = v0_1.getInt("rt_buf", mod.goggleview.RtmpTune.buf);
            mod.goggleview.RtmpTune.tmo = v0_1.getInt("rt_tmo", mod.goggleview.RtmpTune.tmo);
        } catch (Throwable) {
            return;
        }
        if (!v0_1.getBoolean("rt_tmo2", 0)) {
            mod.goggleview.RtmpTune.tmo = 2;
            v0_1.edit().putBoolean("rt_tmo2", 1).putInt("rt_tmo", 2).apply();
        }
        mod.goggleview.RtmpTune.win = v0_1.getInt("rt_win", mod.goggleview.RtmpTune.win);
        mod.goggleview.RtmpTune.boost = v0_1.getInt("rt_boost", mod.goggleview.RtmpTune.boost);
        mod.goggleview.RtmpTune.port = v0_1.getInt("rt_port", mod.goggleview.RtmpTune.port);
        mod.goggleview.RtmpTune.delay = v0_1.getInt("rt_delay", mod.goggleview.RtmpTune.delay);
        mod.goggleview.RtmpTune.repl = v0_1.getInt("rt_repl", mod.goggleview.RtmpTune.repl);
        mod.goggleview.RtmpTune.open = v0_1.getInt("rt_open", mod.goggleview.RtmpTune.open);
        mod.goggleview.RtmpTune.note = v0_1.getInt("rt_note", mod.goggleview.RtmpTune.note);
        mod.goggleview.RtmpTune.auto = v0_1.getInt("rt_auto", mod.goggleview.RtmpTune.auto);
        if (v0_1.getBoolean("rt_auto2", 0)) {
            return;
        } else {
            mod.goggleview.RtmpTune.auto = 0;
            v0_1.edit().putBoolean("rt_auto2", 1).putInt("rt_auto", 0).putBoolean("rtmp_on", 0).apply();
            return;
        }
    }

    public static boolean noteOn()
    {
        return 1;
    }

    public static boolean openOn()
    {
        return 0;
    }

    public static int port()
    {
        return mod.goggleview.RtmpTune.lPort;
    }

    public static void prio()
    {
        try {
            if (mod.goggleview.RtmpTune.boostOn()) {
                android.os.Process.setThreadPriority(-16);
            }
        } catch (Throwable) {
        }
        return;
    }

    static void put(int p3, int p4)
    {
        switch (p3) {
            case 0:
                mod.goggleview.RtmpTune.buf = p4;
                break;
            case 1:
                mod.goggleview.RtmpTune.tmo = p4;
                break;
            case 2:
                mod.goggleview.RtmpTune.win = p4;
                break;
            case 3:
                mod.goggleview.RtmpTune.boost = p4;
                break;
            case 4:
                mod.goggleview.RtmpTune.port = p4;
                break;
            case 5:
                mod.goggleview.RtmpTune.delay = p4;
                break;
            case 6:
                mod.goggleview.RtmpTune.repl = p4;
                break;
            case 7:
                mod.goggleview.RtmpTune.open = p4;
                break;
            case 8:
                mod.goggleview.RtmpTune.note = p4;
                break;
            case 9:
                mod.goggleview.RtmpTune.auto = p4;
                break;
            default:
        }
        try {
            android.util.Log.i("GvRtmp", new StringBuilder().append("setting ").append(p3).append(" = ").append(p4).toString());
        } catch (Throwable) {
        }
        return;
    }

    public static int rcvBuf()
    {
        int v0_0 = mod.goggleview.RtmpTune.lBuf;
        if (v0_0 > 0) {
            return (v0_0 * 1024);
        } else {
            return 65536;
        }
    }

    public static boolean replOn()
    {
        return 0;
    }

    public static void save(android.content.Context p3)
    {
        try {
            p3.getSharedPreferences("goggleview_prefs", 0).edit().putInt("rt_buf", mod.goggleview.RtmpTune.buf).putInt("rt_tmo", mod.goggleview.RtmpTune.tmo).putInt("rt_win", mod.goggleview.RtmpTune.win).putInt("rt_boost", mod.goggleview.RtmpTune.boost).putInt("rt_port", mod.goggleview.RtmpTune.port).putInt("rt_delay", mod.goggleview.RtmpTune.delay).putInt("rt_repl", mod.goggleview.RtmpTune.repl).putInt("rt_open", mod.goggleview.RtmpTune.open).putInt("rt_note", mod.goggleview.RtmpTune.note).putInt("rt_auto", mod.goggleview.RtmpTune.auto).commit();
        } catch (Throwable) {
        }
        return;
    }

    public static void setPeer(java.net.Socket p2)
    {
        try {
            mod.goggleview.RtmpTune.peer = p2.getInetAddress().getHostAddress();
        } catch (Throwable) {
        }
        return;
    }

    public static String stat()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(mod.goggleview.RtmpTune.vBytes);
        v0_1.append("|");
        v0_1.append(mod.goggleview.RtmpTune.vFrames);
        v0_1.append("|");
        v0_1.append(mod.goggleview.RtmpTune.peer);
        v0_1.append("|");
        v0_1.append(mod.goggleview.RtmpIn.decStat());
        return v0_1.toString();
    }

    public static String summary()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("listening on ");
        v0_1.append(mod.goggleview.RtmpTune.lPort);
        v0_1.append(" (buffer KB ");
        v0_1.append(mod.goggleview.RtmpTune.lBuf);
        v0_1.append(", timeout s ");
        v0_1.append(mod.goggleview.RtmpTune.lTmo);
        v0_1.append(", window kB ");
        v0_1.append(mod.goggleview.RtmpTune.lWin);
        v0_1.append(", catch-up ms ");
        v0_1.append(mod.goggleview.RtmpTune.delay);
        v0_1.append(", wifi perf ");
        v0_1.append(mod.goggleview.RtmpTune.boost);
        v0_1.append(", replace ");
        v0_1.append(mod.goggleview.RtmpTune.repl);
        v0_1.append(", auto-open ");
        v0_1.append(mod.goggleview.RtmpTune.open);
        v0_1.append(", notices ");
        v0_1.append(mod.goggleview.RtmpTune.note);
        v0_1.append(")");
        return v0_1.toString();
    }

    public static int tmoMs()
    {
        return (mod.goggleview.RtmpTune.lTmo * 1000);
    }

    public static int winBytes()
    {
        return (mod.goggleview.RtmpTune.lWin * 1000);
    }
}
