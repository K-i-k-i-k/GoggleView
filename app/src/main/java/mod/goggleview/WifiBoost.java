package mod.goggleview;
public final class WifiBoost {
    private static android.net.wifi.WifiManager$WifiLock lock;

    private WifiBoost()
    {
        return;
    }

    public static void down()
    {
        try {
            int v0_0 = mod.goggleview.WifiBoost.lock;
        } catch (Throwable) {
            return;
        }
        if (v0_0 == 0) {
            return;
        } else {
            if (v0_0.isHeld()) {
                v0_0.release();
            }
            mod.goggleview.WifiBoost.lock = 0;
            return;
        }
    }

    public static void up(android.content.Context p4)
    {
        android.os.Process.setThreadPriority(-16);
        mod.goggleview.WifiBoost.down();
        if (mod.goggleview.WifiTune.boostOn()) {
            try {
                android.net.wifi.WifiManager$WifiLock v0_1 = p4.getApplicationContext().getSystemService("wifi");
                int v3 = 3;
            } catch (Throwable) {
                return;
            }
            if (android.os.Build$VERSION.SDK_INT >= 29) {
                v3 = 4;
            }
            android.net.wifi.WifiManager$WifiLock v0_3 = ((android.net.wifi.WifiManager) v0_1).createWifiLock(v3, "gv-wifi");
            v0_3.setReferenceCounted(0);
            v0_3.acquire();
            mod.goggleview.WifiBoost.lock = v0_3;
            return;
        } else {
            return;
        }
    }
}
