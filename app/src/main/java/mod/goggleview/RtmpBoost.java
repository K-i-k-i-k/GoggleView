package mod.goggleview;
public final class RtmpBoost {
    private static android.net.wifi.WifiManager$WifiLock lock;

    public static void down()
    {
        try {
            int v0_0 = mod.goggleview.RtmpBoost.lock;
        } catch (Throwable) {
            return;
        }
        if (v0_0 == 0) {
            return;
        } else {
            if (v0_0.isHeld()) {
                v0_0.release();
            }
            mod.goggleview.RtmpBoost.lock = 0;
            return;
        }
    }

    public static void up(android.content.Context p4)
    {
        mod.goggleview.RtmpBoost.down();
        if (mod.goggleview.RtmpTune.boostOn()) {
            try {
                int v1_1;
                android.net.wifi.WifiManager$WifiLock v0_3 = p4.getApplicationContext().getSystemService("wifi");
            } catch (Throwable) {
                return;
            }
            if (android.os.Build$VERSION.SDK_INT < 29) {
                v1_1 = 3;
            } else {
                v1_1 = 4;
            }
            android.net.wifi.WifiManager$WifiLock v0_0 = ((android.net.wifi.WifiManager) v0_3).createWifiLock(v1_1, "gv-rtmp");
            v0_0.setReferenceCounted(0);
            v0_0.acquire();
            mod.goggleview.RtmpBoost.lock = v0_0;
            return;
        } else {
            return;
        }
    }
}
