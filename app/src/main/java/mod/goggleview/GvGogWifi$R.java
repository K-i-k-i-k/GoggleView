package mod.goggleview;
final class GvGogWifi$R implements java.lang.Runnable, android.view.View$OnClickListener, android.content.DialogInterface$OnClickListener {
    String a;
    final android.app.Activity act;
    String b;
    int cnt;
    long last;
    final int mode;
    android.os.ParcelFileDescriptor pfd;

    GvGogWifi$R(int p1, android.app.Activity p2)
    {
        this.mode = p1;
        this.act = p2;
        return;
    }

    private void closeFd()
    {
        android.os.ParcelFileDescriptor v0 = this.pfd;
        try {
            if (v0 != null) {
                v0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    private void dialog()
    {
        android.content.res.Resources v1_0 = this.act;
        android.app.AlertDialog v0_5 = new android.app.AlertDialog$Builder(v1_0).setTitle("WARNING").setMessage(" ").setPositiveButton("Copy password", 0).setNegativeButton("OKAY", 0).setCancelable(0).show();
        android.widget.TextView v2_3 = v0_5.getButton(-1);
        if (v2_3 != null) {
            v2_3.setTextColor(-23552);
            android.view.View v3_3 = new mod.goggleview.GvGogWifi$R(5, v1_0);
            v3_3.b = this.b;
            v2_3.setOnClickListener(v3_3);
        }
        android.widget.TextView v2_6 = v0_5.getButton(-2);
        if (v2_6 != null) {
            v2_6.setTextColor(-1);
            v2_6.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        }
        android.widget.TextView v2_8 = v0_5.getContext().getResources().getIdentifier("alertTitle", "id", "android");
        if (v2_8 != null) {
            android.widget.TextView v2_9 = v0_5.findViewById(v2_8);
            if ((v2_9 instanceof android.widget.TextView)) {
                android.widget.TextView v2_10 = ((android.widget.TextView) v2_9);
                v2_10.setTextColor(-47872);
                v2_10.setTextAlignment(4);
                v2_10.setGravity(17);
            }
        }
        mod.goggleview.Sb.bold(v0_5);
        android.widget.TextView v2_13 = v0_5.findViewById(16908299);
        if ((v2_13 instanceof android.widget.TextView)) {
            android.widget.TextView v2_14 = ((android.widget.TextView) v2_13);
            this.msg(v2_14);
            v2_14.setBackgroundColor(-16777216);
            v2_14.setPadding(((int) (v2_14.getResources().getDisplayMetrics().density * 1098907648)), ((int) (v2_14.getResources().getDisplayMetrics().density * 1098907648)), ((int) (v2_14.getResources().getDisplayMetrics().density * 1098907648)), ((int) (v2_14.getResources().getDisplayMetrics().density * 1098907648)));
        }
        android.view.View v3_20 = v0_5.getContext().getResources().getIdentifier("contentPanel", "id", "android");
        if (v3_20 != null) {
            android.view.View v3_21 = v0_5.findViewById(v3_20);
            if (v3_21 != null) {
                v3_21.setBackgroundColor(-16777216);
            }
        }
        return;
    }

    private void msg(android.widget.TextView p8)
    {
        android.text.TextPaint v0 = p8.getPaint();
        int v1_2 = ((int) v0.measureText("Replay Before Loss "));
        int v2_2 = ((int) v0.measureText("Password "));
        android.text.SpannableStringBuilder v3_1 = new android.text.SpannableStringBuilder();
        v3_1.append("While using Goggles\' Share Liveview to Mobile Device via Wi-Fi, some features won\'t work\n\n");
        mod.goggleview.GvGogWifi.row(v3_1, "Statistics Details", mod.goggleview.GvGogWifi.col("NONE", -47872), v1_2, 1);
        mod.goggleview.GvGogWifi.row(v3_1, "WebRTC", mod.goggleview.GvGogWifi.col("NONE", -47872), v1_2, 1);
        mod.goggleview.GvGogWifi.row(v3_1, "Map Overlay", mod.goggleview.GvGogWifi.col("NONE", -47872), v1_2, 1);
        mod.goggleview.GvGogWifi.row(v3_1, "Replay Before Loss", mod.goggleview.GvGogWifi.col("POSSIBLE", -11751600), v1_2, 1);
        v3_1.append("\n");
        mod.goggleview.GvGogWifi.row(v3_1, "SSID", mod.goggleview.GvGogWifi.nz(this.a), v2_2, 1);
        mod.goggleview.GvGogWifi.row(v3_1, "Password", mod.goggleview.GvGogWifi.nz(this.b), v2_2, 0);
        p8.setText(v3_1);
        return;
    }

    private void work()
    {
        android.app.Activity v0 = this.act;
        try {
            if ((v0 instanceof mod.goggleview.MainActivity)) {
                String v1_10 = mod.goggleview.MainActivity.C(((mod.goggleview.MainActivity) v0));
                if ((v1_10 != null) && (v1_10.isOpen())) {
                    String v8_1 = mod.goggleview.GvGogWifi.ask(v1_10, 7);
                    String v9_1 = mod.goggleview.GvGogWifi.ask(v1_10, 14);
                    if ((v8_1 != null) || (v9_1 != null)) {
                        mod.goggleview.GvGogWifi$R v2_9 = new mod.goggleview.GvGogWifi$R(2, v0);
                        v2_9.a = v8_1;
                        v2_9.b = v9_1;
                        v0.runOnUiThread(v2_9);
                        return;
                    } else {
                        mod.goggleview.GvGogWifi.toast(v0, "The goggles did not answer the Wi-Fi request.");
                        return;
                    }
                }
            }
        } catch (String v1) {
            this.closeFd();
            mod.goggleview.GvGogWifi.toast(v0, "Could not read the goggles Wi-Fi settings.");
            return;
        }
        String v1_3 = ((android.hardware.usb.UsbManager) v0.getSystemService("usb"));
        mod.goggleview.GvGogWifi$R v2_0 = v1_3.getAccessoryList();
        if ((v2_0 == null) || (v2_0.length == 0)) {
            mod.goggleview.GvGogWifi.toast(v0, "Goggles USB accessory not found. Check the USB cable.");
            return;
        } else {
            mod.goggleview.GvGogWifi$R v2_1 = v2_0[0];
            if (!v1_3.hasPermission(v2_1)) {
                mod.goggleview.GvGogWifi.toast(v0, "No USB permission for the goggles. Replug the cable and allow access.");
                return;
            } else {
                String v1_7 = v1_3.openAccessory(v2_1);
                if (v1_7 == null) {
                    mod.goggleview.GvGogWifi.toast(v0, "Could not open the goggles USB link (already in use?).");
                    return;
                } else {
                    this.pfd = v1_7;
                    mod.goggleview.GvGogWifi$R v2_3 = new mod.goggleview.GvGogWifi$R(3, v0);
                    v2_3.pfd = v1_7;
                    int v3_5 = new android.os.Handler(android.os.Looper.getMainLooper());
                    v3_5.postDelayed(v2_3, 5000);
                    java.io.FileDescriptor v4_2 = v1_7.getFileDescriptor();
                    java.io.FileInputStream v5_1 = new java.io.FileInputStream(v4_2);
                    java.io.FileOutputStream v6_1 = new java.io.FileOutputStream(v4_2);
                    String v8_0 = mod.goggleview.GvGogWifi.query(v5_1, v6_1, 7);
                    String v9_0 = mod.goggleview.GvGogWifi.query(v5_1, v6_1, 14);
                    v3_5.removeCallbacks(v2_3);
                    v1_7.close();
                    mod.goggleview.GvGogWifi$R v2_5 = new mod.goggleview.GvGogWifi$R(2, v0);
                    v2_5.a = v8_0;
                    v2_5.b = v9_0;
                    v0.runOnUiThread(v2_5);
                    return;
                }
            }
        }
    }

    public void onClick(android.content.DialogInterface p5, int p6)
    {
        String v0 = this.b;
        if (v0 != null) {
            android.widget.Toast v1_1 = this.act;
            ((android.content.ClipboardManager) v1_1.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText("Goggles Wi-Fi password", v0));
            android.widget.Toast.makeText(v1_1, "Password copied", 0).show();
        }
        return;
    }

    public void onClick(android.view.View p7)
    {
        if (this.mode != 5) {
            if (((android.widget.TextView) p7).getText().toString().equals("Source: DJI Goggles 3")) {
                long v0_2 = android.os.SystemClock.elapsedRealtime();
                if ((v0_2 - this.last) > 1500) {
                    this.cnt = 0;
                }
                this.last = v0_2;
                android.app.Activity v2_5 = (this.cnt + 1);
                this.cnt = v2_5;
                if (v2_5 >= 5) {
                    this.cnt = 0;
                    mod.goggleview.GvGogWifi.start(this.act);
                }
                return;
            } else {
                this.cnt = 0;
                return;
            }
        } else {
            this.onClick(0, 0);
            return;
        }
    }

    public void run()
    {
        android.widget.Toast v0_0 = this.mode;
        if (v0_0 != 1) {
            if (v0_0 != 2) {
                if (v0_0 != 3) {
                    if (v0_0 == 4) {
                        android.widget.Toast.makeText(this.act, this.a, 1).show();
                    }
                    return;
                } else {
                    this.closeFd();
                    return;
                }
            } else {
                this.dialog();
                return;
            }
        } else {
            this.work();
            return;
        }
    }
}
