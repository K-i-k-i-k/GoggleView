package mod.goggleview;
public final class WifiPanel {
    private final android.content.Context ctx;

    public WifiPanel(android.content.Context p1)
    {
        this.ctx = p1;
        return;
    }

    public void apply()
    {
        try {
            int v0_0 = this.ctx;
            mod.goggleview.WifiTune.save(v0_0);
            android.content.Intent v1_1 = v0_0.getPackageManager().getLaunchIntentForPackage(v0_0.getPackageName());
            v1_1.addFlags(268468224);
            v0_0.startActivity(v1_1);
            Thread.sleep(300);
        } catch (Throwable) {
        }
        android.os.Process.killProcess(android.os.Process.myPid());
        return;
    }

    public int get(int p1)
    {
        return mod.goggleview.WifiTune.get(p1);
    }

    public void reset()
    {
        mod.goggleview.WifiTune.defaults();
        mod.goggleview.WifiTune.save(this.ctx);
        return;
    }

    public void set(int p2, int p3)
    {
        mod.goggleview.WifiTune.put(p2, p3);
        mod.goggleview.WifiTune.save(this.ctx);
        if ((p2 == 3) && (p3 == 0)) {
            mod.goggleview.WifiBoost.down();
        }
        return;
    }

    public String stat()
    {
        return mod.goggleview.WifiRx.liveStat();
    }
}
