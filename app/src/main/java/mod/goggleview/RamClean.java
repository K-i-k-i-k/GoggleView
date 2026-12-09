package mod.goggleview;
final class RamClean implements java.lang.Runnable {
    private final android.app.Activity a;

    RamClean(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    static void run(android.app.Activity p8)
    {
        try {
            android.app.ActivityManager v0_2 = ((android.app.ActivityManager) p8.getSystemService("activity"));
            android.os.Handler v1_4 = p8.getPackageManager().getInstalledApplications(0);
            mod.goggleview.RamClean v2_0 = p8.getPackageName();
            android.os.Handler v1_0 = v1_4.iterator();
        } catch (Throwable) {
            return;
        }
        while (v1_0.hasNext()) {
            long v3_3 = ((android.content.pm.ApplicationInfo) v1_0.next());
            String v4 = v3_3.packageName;
            if ((v4 != null) && ((!v4.equals(v2_0)) && (!mod.goggleview.RamClean.skip(p8, v3_3)))) {
                v0_2.killBackgroundProcesses(v4);
            }
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new mod.goggleview.RamClean(p8), 1500);
        return;
    }

    static boolean skip(android.app.Activity p4, android.content.pm.ApplicationInfo p5)
    {
        int v0_3 = p5.packageName.toLowerCase();
        if ((!v0_3.equals("me.hisn.mygesture")) && ((!v0_3.contains("record")) && ((!v0_3.contains("screencast")) && ((!v0_3.contains("mobizen")) && ((!v0_3.contains("rekam")) && ((!v0_3.contains("systemui")) && ((!v0_3.contains("providers.media")) && ((!v0_3.contains("mediaprovider")) && ((!v0_3.contains("externalstorage")) && ((!v0_3.contains("documentsui")) && ((!v0_3.contains("gallery")) && ((!v0_3.contains("screenshot")) && ((!v0_3.contains("screen_shot")) && ((!v0_3.contains("smartshot")) && ((!v0_3.contains("capture")) && ((!v0_3.contains("screengrab")) && ((!v0_3.contains("snip")) && (!v0_3.contains("tangkap"))))))))))))))))))) {
            String v1_3 = p4.getPackageManager().getApplicationLabel(p5).toString().toLowerCase();
            if ((!v1_3.contains("record")) && ((!v1_3.contains("rekam")) && ((!v1_3.contains("screencast")) && ((!v1_3.contains("screenshot")) && ((!v1_3.contains("screen shot")) && ((!v1_3.contains("capture")) && ((!v1_3.contains("screengrab")) && ((!v1_3.contains("snip")) && (!v1_3.contains("tangkap")))))))))) {
                return 0;
            }
        }
        return 1;
    }

    public void run()
    {
        try {
            android.app.Activity v0 = this.a;
        } catch (Throwable) {
            return;
        }
        if (v0.isFinishing()) {
            return;
        } else {
            android.app.ActivityManager v1_3 = ((android.app.ActivityManager) v0.getSystemService("activity"));
            long v2_3 = new android.app.ActivityManager$MemoryInfo();
            v1_3.getMemoryInfo(v2_3);
            long v2_1 = (v2_3.availMem >> 20);
            android.widget.Toast v4_2 = new StringBuilder();
            v4_2.append("RAM cleaned. Free RAM: ");
            v4_2.append(v2_1);
            v4_2.append(" MB");
            android.widget.Toast.makeText(v0, v4_2.toString(), 0);
            return;
        }
    }
}
