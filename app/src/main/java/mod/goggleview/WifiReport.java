package mod.goggleview;
public final class WifiReport {

    public static String build(android.content.Context p2)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("==== GoggleView report ====\n");
        mod.goggleview.WifiReport.dev(v0_1);
        mod.goggleview.WifiReport.tune(v0_1);
        mod.goggleview.WifiReport.wifi(p2, v0_1);
        mod.goggleview.WifiReport.nets(p2, v0_1);
        mod.goggleview.WifiReport.stat(v0_1);
        v0_1.append("\n");
        return v0_1.toString();
    }

    private static void dev(StringBuilder p3)
    {
        try {
            mod.goggleview.WifiReport.kv(p3, "Time", new java.util.Date());
            mod.goggleview.WifiReport.kv(p3, "App", "GoggleView v0.3.2 (build 49)");
            mod.goggleview.WifiReport.kv(p3, "Phone manufacturer", android.os.Build.MANUFACTURER);
            mod.goggleview.WifiReport.kv(p3, "Phone model", android.os.Build.MODEL);
            mod.goggleview.WifiReport.kv(p3, "Phone device", android.os.Build.DEVICE);
            mod.goggleview.WifiReport.kv(p3, "Android", android.os.Build$VERSION.RELEASE);
            mod.goggleview.WifiReport.kv(p3, "Android SDK", String.valueOf(android.os.Build$VERSION.SDK_INT));
            mod.goggleview.WifiReport.kv(p3, "Build fingerprint", android.os.Build.FINGERPRINT);
            return;
        } catch (Throwable v0_6) {
            mod.goggleview.WifiReport.err(p3, v0_6);
            return;
        }
    }

    private static void err(StringBuilder p1, Throwable p2)
    {
        p1.append("  (section failed) ");
        p1.append(p2);
        p1.append(10);
        return;
    }

    private static void kv(StringBuilder p1, String p2, Object p3)
    {
        p1.append(p2);
        p1.append(": ");
        p1.append(p3);
        p1.append(10);
        return;
    }

    private static void nets(android.content.Context p8, StringBuilder p9)
    {
        try {
            p9.append("\n==== Android networks (is the goggles Wi-Fi validated / preferred?) ====\n");
            android.net.ConnectivityManager v1_2 = ((android.net.ConnectivityManager) p8.getApplicationContext().getSystemService("connectivity"));
            mod.goggleview.WifiReport.kv(p9, "Default network", v1_2.getActiveNetwork());
            android.net.Network[] v2_0 = v1_2.getAllNetworks();
            int v3_1 = v2_0.length;
            int v4 = 0;
        } catch (Throwable v0_1) {
            mod.goggleview.WifiReport.err(p9, v0_1);
            return;
        }
        while (v4 < v3_1) {
            android.net.Network v5 = v2_0[v4];
            mod.goggleview.WifiReport.kv(p9, "Network", v5);
            mod.goggleview.WifiReport.kv(p9, "  capabilities", v1_2.getNetworkCapabilities(v5));
            mod.goggleview.WifiReport.kv(p9, "  link", v1_2.getLinkProperties(v5));
            v4++;
        }
        return;
    }

    private static void stat(StringBuilder p2)
    {
        try {
            p2.append("\n==== Live Wi-Fi receive counters (since app launch) ====\n");
            mod.goggleview.WifiReport.kv(p2, "Summary", mod.goggleview.WifiRx.liveStat());
            return;
        } catch (Throwable v0_2) {
            mod.goggleview.WifiReport.err(p2, v0_2);
            return;
        }
    }

    private static void tune(StringBuilder p4)
    {
        try {
            Throwable v0_1 = new StringBuilder();
            v0_1.append("recvBufferMB=");
            v0_1.append(mod.goggleview.WifiTune.get(0));
            v0_1.append(" lossWaitMs=");
            v0_1.append(mod.goggleview.WifiTune.get(1));
            v0_1.append(" resendMs=");
            v0_1.append(mod.goggleview.WifiTune.get(2));
            v0_1.append(" perfMode=");
            v0_1.append(mod.goggleview.WifiTune.get(3));
            v0_1.append(" frameWaitMs=");
            v0_1.append(mod.goggleview.WifiTune.get(4));
            mod.goggleview.WifiReport.kv(p4, "Wi-Fi Liveview settings", v0_1);
            return;
        } catch (Throwable v0_2) {
            mod.goggleview.WifiReport.err(p4, v0_2);
            return;
        }
    }

    private static void wifi(android.content.Context p4, StringBuilder p5)
    {
        try {
            p5.append("\n==== Phone Wi-Fi link (goggles access point) ====\n");
            android.net.wifi.WifiManager v1_2 = ((android.net.wifi.WifiManager) p4.getApplicationContext().getSystemService("wifi"));
            mod.goggleview.WifiReport.kv(p5, "Wi-Fi enabled", Boolean.valueOf(v1_2.isWifiEnabled()));
            mod.goggleview.WifiReport.kv(p5, "Connection (SSID, RSSI, link speed, frequency)", v1_2.getConnectionInfo());
            mod.goggleview.WifiReport.kv(p5, "DHCP", v1_2.getDhcpInfo());
            return;
        } catch (Throwable v0_1) {
            mod.goggleview.WifiReport.err(p5, v0_1);
            return;
        }
    }
}
