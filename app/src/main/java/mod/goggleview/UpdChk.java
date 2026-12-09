package mod.goggleview;
public class UpdChk implements android.view.View$OnClickListener, java.lang.Runnable, android.content.DialogInterface$OnClickListener {
    private final android.app.Activity a;
    public int b;
    public String c;
    public String d;
    public boolean e;
    public String g;
    public android.app.ProgressDialog h;
    public boolean s;

    public UpdChk(android.app.Activity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    private static int cmp(String p10, String p11)
    {
        try {
            String[] v1_1 = p10.indexOf(45);
        } catch (Exception) {
            return 0;
        }
        if (v1_1 >= null) {
            p10 = p10.substring(0, v1_1);
        }
        String[] v1_2 = p11.indexOf(45);
        if (v1_2 >= null) {
            p11 = p11.substring(0, v1_2);
        }
        String[] v1_0 = p10.split("\\.");
        String[] v2_1 = p11.split("\\.");
        int v3 = 0;
        int v4 = v1_0.length;
        int v5 = v2_1.length;
        int v6 = v4;
        if (v6 < v5) {
            v6 = v5;
        }
        while (v3 < v6) {
            int v7 = 0;
            if (v3 < v4) {
                v7 = Integer.parseInt(v1_0[v3]);
            }
            int v8 = 0;
            if (v3 < v5) {
                v8 = Integer.parseInt(v2_1[v3]);
            }
            if (v7 == v8) {
                v3++;
            } else {
                if (v7 < v8) {
                    return -1;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    private void dl()
    {
        this.c = 0;
        try {
            android.app.Activity v0_0 = this.a;
            android.content.pm.PackageInstaller v1_1 = v0_0.getPackageManager().getPackageInstaller();
            int v2_0 = v1_1.createSession(new android.content.pm.PackageInstaller$SessionParams(1));
            android.content.pm.PackageInstaller$Session v3_0 = v1_1.openSession(v2_0);
            java.net.HttpURLConnection v4_3 = ((java.net.HttpURLConnection) new java.net.URL(this.g).openConnection());
            v4_3.setConnectTimeout(15000);
            v4_3.setReadTimeout(15000);
            v4_3.setRequestProperty("User-Agent", "GoggleView-UpdateCheck");
        } catch (Exception) {
            this.c = "Download failed. Please check your connection and try again.";
            this.b = 5;
            this.a.runOnUiThread(this);
            return;
        }
        if (v4_3.getResponseCode() == 200) {
            long v5_5 = ((long) v4_3.getContentLength());
            java.io.InputStream v7 = v4_3.getInputStream();
            java.io.OutputStream v8_1 = v3_0.openWrite("update.apk", 0, v5_5);
            android.content.IntentSender v9_3 = new byte[32768];
            int v11_0 = 0;
            do {
                int v10_1 = v7.read(v9_3);
                if (v10_1 < 0) {
                    v3_0.fsync(v8_1);
                    v8_1.close();
                    v7.close();
                    v0_0.getApplicationContext().registerReceiver(new mod.goggleview.UpdRx(), new android.content.IntentFilter("mod.goggleview.UPDATE_DONE"), 4);
                    android.content.IntentSender v9_7 = new android.content.Intent("mod.goggleview.UPDATE_DONE");
                    v9_7.setPackage(v0_0.getPackageName());
                    v3_0.commit(android.app.PendingIntent.getBroadcast(v0_0, v2_0, v9_7, 167772160).getIntentSender());
                    this.b = 5;
                    this.a.runOnUiThread(this);
                    return;
                } else {
                    v8_1.write(v9_3, 0, v10_1);
                    v11_0 += ((long) v10_1);
                }
            } while(v5_5 <= 0);
            this.h.setProgress(((int) ((100 * v11_0) / v5_5)));
        } else {
            throw new java.io.IOException("HTTP error");
        }
    }

    private String f(String p7)
    {
        String v0_4 = ((java.net.HttpURLConnection) new java.net.URL(p7).openConnection());
        v0_4.setConnectTimeout(10000);
        v0_4.setReadTimeout(10000);
        v0_4.setRequestProperty("User-Agent", "GoggleView-UpdateCheck");
        v0_4.setRequestProperty("Accept", "application/json");
        if (v0_4.getResponseCode() == 200) {
            java.io.BufferedReader v2_4 = new java.io.BufferedReader(new java.io.InputStreamReader(v0_4.getInputStream(), "UTF-8"));
            StringBuilder v4_1 = new StringBuilder();
            while(true) {
                String v5 = v2_4.readLine();
                if (v5 == null) {
                    break;
                }
                v4_1.append(v5);
            }
            v2_4.close();
            return v4_1.toString();
        } else {
            throw new java.io.IOException("HTTP error");
        }
    }

    private void fin()
    {
        try {
            android.widget.Toast v0_0 = this.h;
        } catch (Exception) {
            return;
        }
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        android.widget.Toast v0_1 = this.c;
        if (v0_1 == null) {
            return;
        } else {
            android.widget.Toast.makeText(this.a, v0_1, 1).show();
            return;
        }
    }

    private void n()
    {
        this.e = 0;
        this.d = "https://doi.org/10.5281/zenodo.24010665";
        try {
            String v0_1 = this.f("https://zenodo.org/api/records/24010665/versions/latest");
        } catch (String v0) {
            v0_1 = this.f("https://zenodo.org/api/records/24273088/versions/latest");
        } catch (Exception) {
            this.c = "Could not check for updates.\nPlease check your internet connection and try again.";
            this.e = 0;
            if (this.s) {
                if (!this.e) {
                    String v0_12 = this.a;
                    v0_12.runOnUiThread(new mod.goggleview.RelNotes(v0_12));
                    return;
                }
            }
            this.b = 2;
            this.a.runOnUiThread(this);
            return;
        }
        String v5 = new org.json.JSONObject(v0_1).getString("id");
        String v2_1 = v0_1.indexOf("GoggleView_v");
        if (v2_1 < null) {
        } else {
            String v2_2 = (v2_1 + 12);
            String v3_0 = v0_1.indexOf(".apk", v2_2);
            if (v3_0 < null) {
            } else {
                String v0_3 = v0_1.substring(v2_2, v3_0);
                if (v5 != null) {
                    int v1_5 = new StringBuilder();
                    v1_5.append("https://zenodo.org/records/");
                    v1_5.append(v5);
                    v1_5.append("/files/GoggleView_v");
                    v1_5.append(v0_3);
                    v1_5.append(".apk?download=1");
                    this.g = v1_5.toString();
                }
                String v0_5 = v0_3.replace(95, 46);
                int v1_9 = mod.goggleview.UpdChk.cmp(v0_5, "0.3.2");
                String v2_8 = new StringBuilder();
                if (v1_9 <= 0) {
                    v2_8.append("You are up to date.\nInstalled: v0.3.2\nLatest published: v");
                    v2_8.append(v0_5);
                } else {
                    v2_8.append("New version available: v");
                    v2_8.append(v0_5);
                    v2_8.append("\nInstalled: v0.3.2");
                    this.e = 1;
                }
                this.c = v2_8.toString();
            }
        }
    }

    private static boolean perm(android.app.Activity p4)
    {
        try {
            if ((android.os.Build$VERSION.SDK_INT < 26) || (p4.getPackageManager().canRequestPackageInstalls())) {
                return 0;
            } else {
                int v2_1 = new StringBuilder();
                v2_1.append("package:");
                v2_1.append(p4.getPackageName());
                int v0_2 = new android.content.Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", android.net.Uri.parse(v2_1.toString()));
                android.widget.Toast.makeText(p4, "Allow GoggleView to install apps, then tap Check Updates again", 1).show();
                p4.startActivity(v0_2);
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }

    private void u()
    {
        try {
            android.app.AlertDialog v0_1 = new android.app.AlertDialog$Builder(this.a).setTitle("Check Updates").setMessage(this.c).setPositiveButton("CLOSE", 0);
        } catch (Exception) {
            return;
        }
        if (this.e) {
            v0_1 = v0_1.setNegativeButton("DOWNLOAD", this);
        }
        if (!this.s) {
            v0_1 = v0_1.setNeutralButton("RELEASE NOTES", new mod.goggleview.RelNotes(this.a));
        }
        android.app.AlertDialog v0_3 = v0_1.create();
        v0_3.show();
        android.app.Activity v1_7 = v0_3.getButton(-1);
        v1_7.setTextColor(-1);
        android.graphics.Typeface v3_1 = android.graphics.Typeface.DEFAULT;
        v1_7.setTypeface(v3_1, 1);
        int v2_5 = v0_3.getButton(-2);
        if (v2_5 != 0) {
            v2_5.setTypeface(v3_1, 1);
        }
        android.app.Activity v1_9 = v0_3.getButton(-3);
        if (v1_9 != null) {
            v1_9.setTextColor(-4795061);
            v1_9.setTypeface(v3_1, 1);
        }
        mod.goggleview.Sb.dlg(this.a, v0_3);
        return;
    }

    public void onClick(android.content.DialogInterface p6, int p7)
    {
        if (!mod.goggleview.UpdChk.perm(this.a)) {
            android.app.Activity v0_3 = this.g;
            try {
                if (v0_3 == null) {
                    this.a.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(this.d)));
                    return;
                } else {
                    android.content.Intent v1_2 = new android.app.ProgressDialog(this.a);
                    v1_2.setMessage("Downloading update...");
                    v1_2.setProgressStyle(1);
                    v1_2.setMax(100);
                    v1_2.setCancelable(0);
                    v1_2.setProgressNumberFormat(0);
                    v1_2.show();
                    this.h = v1_2;
                    String v2_8 = new mod.goggleview.UpdChk(this.a, 3);
                    v2_8.g = v0_3;
                    v2_8.h = v1_2;
                    new Thread(v2_8).start();
                    return;
                }
            } catch (Exception) {
                return;
            }
        } else {
            return;
        }
    }

    public void onClick(android.view.View p4)
    {
        Thread v0_0 = this.a;
        if (!mod.goggleview.UpdChk.perm(v0_0)) {
            android.widget.Toast.makeText(v0_0, "Checking for updates...", 0).show();
            new Thread(new mod.goggleview.UpdChk(v0_0, 1)).start();
            return;
        } else {
            return;
        }
    }

    public void run()
    {
        mod.goggleview.UpdChk v0_0 = this.b;
        if (v0_0 != 1) {
            if (v0_0 != 7) {
                if (v0_0 != 3) {
                    if (v0_0 != 5) {
                        this.u();
                        return;
                    } else {
                        this.fin();
                        return;
                    }
                } else {
                    this.dl();
                    return;
                }
            } else {
                mod.goggleview.UpdChk v0_2 = new mod.goggleview.UpdChk(this.a, 1);
                v0_2.s = 1;
                new Thread(v0_2).start();
                return;
            }
        } else {
            this.n();
            return;
        }
    }
}
