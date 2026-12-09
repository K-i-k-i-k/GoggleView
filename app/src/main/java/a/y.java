package a;
public final class y implements android.view.View$OnClickListener {
    public static android.view.View lastAnchor;
    public static android.widget.PopupMenu lastPopup;
    static a.y lastY;
    mod.goggleview.MainActivity a;
    int n;
    android.widget.TextView row;

    public y(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    private static void addIcon(android.content.Context p4, android.view.MenuItem p5, android.widget.PopupMenu p6, String p7)
    {
        try {
            int v1_3 = p4.getResources().getIdentifier(p7, "drawable", p4.getPackageName());
        } catch (Throwable) {
            return;
        }
        if (v1_3 == 0) {
            return;
        } else {
            p5.setIcon(p4.getDrawable(v1_3));
            if (android.os.Build$VERSION.SDK_INT < 29) {
                return;
            } else {
                p6.setForceShowIcon(1);
                return;
            }
        }
    }

    public static void back()
    {
        android.view.View v0 = a.y.lastAnchor;
        if (v0 != null) {
            v0.postDelayed(new a.GvBack(), 200);
        }
        return;
    }

    private static CharSequence features()
    {
        return a.y.tabsAt("Features\t\u25b8", 1124859904);
    }

    private void install(android.view.ViewGroup p7)
    {
        mod.goggleview.MainActivity v0 = this.a;
        android.widget.TextView v1_1 = new android.widget.TextView(v0);
        android.widget.LinearLayout$LayoutParams v2_8 = v0.getString(a.z.a);
        v2_8.substring((v2_8.indexOf(32) + 1));
        int v3_1 = new StringBuilder();
        v3_1.append("Build ");
        v3_1.append("v0.3.2");
        v1_1.setText(v3_1.toString());
        v1_1.setTextColor(-5592406);
        v1_1.setTextSize(1096810496);
        v1_1.setPadding(0, 8, 0, 8);
        v1_1.setGravity(16);
        p7.addView(v1_1, new android.widget.LinearLayout$LayoutParams(0, -2, 1065353216));
        v1_1.setOnClickListener(this);
        this.row = v1_1;
        return;
    }

    private boolean logOn()
    {
        return this.prefs().getBoolean("dev_log", 0);
    }

    private void menu(android.view.View p7)
    {
        a.y.lastAnchor = p7;
        a.y.lastY = this;
        mod.goggleview.MainActivity v0_0 = a.y.lastPopup;
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        mod.goggleview.MainActivity v0_1 = this.a;
        android.widget.PopupMenu v1_1 = new android.widget.PopupMenu(v0_1, p7);
        a.y.lastPopup = v1_1;
        android.view.Menu v2 = v1_1.getMenu();
        a.w v3_1 = new StringBuilder();
        v3_1.append("Statistics Details");
        if (this.shown()) {
            v3_1.append(32);
            v3_1.append(9745);
        }
        a.y.addIcon(v0_1, v2.add(a.y.tint2(v3_1.toString(), 1124859904)), v1_1, "gv_ic_stats");
        a.y.addIcon(v0_1, v2.add(a.y.features()), v1_1, "gv_ic_features");
        if (this.logOn()) {
            a.y.addIcon(v0_1, v2.add("Log (save) "), v1_1, "gv_ic_log");
        }
        a.y.addIcon(v0_1, v2.add("About"), v1_1, "gv_ic_info");
        a.y.addIcon(v0_1, v2.add("Exit"), v1_1, "gv_ic_exit");
        v1_1.setOnMenuItemClickListener(new a.w(v0_1));
        v1_1.show();
        return;
    }

    private android.content.SharedPreferences prefs()
    {
        return this.a.getSharedPreferences("goggleview_prefs", 0);
    }

    public static void reopen()
    {
        void v0 = a.y.lastY;
        android.view.View v1 = a.y.lastAnchor;
        if ((v0 != 0) && (v1 != null)) {
            v0.menu(v1);
        }
        return;
    }

    private boolean shown()
    {
        int v0_7 = this.a.getClass().getDeclaredField("w");
        v0_7.setAccessible(1);
        int v0_1 = v0_7.get(this.a);
        if (v0_1 == 0) {
            return 1;
        } else {
            return "CONNECTION".contentEquals(((android.widget.TextView) v0_1).getText());
        }
    }

    public static CharSequence tabs(String p1)
    {
        return a.y.tabsAt(p1, 1126170624);
    }

    public static CharSequence tabsAt(String p6, float p7)
    {
        android.text.SpannableString v0_1 = new android.text.SpannableString(p6);
        v0_1.setSpan(new android.text.style.TabStopSpan$Standard(((int) (android.content.res.Resources.getSystem().getDisplayMetrics().density * p7))), 0, v0_1.length(), 33);
        return v0_1;
    }

    private void tap()
    {
        android.widget.Toast v0_1 = (this.n + 1);
        this.n = v0_1;
        if (v0_1 >= 10) {
            String v1_0;
            String v1_3 = this.prefs();
            if (v1_3.getBoolean("dev_log", 0)) {
                v1_0 = "Log menu is already enabled";
            } else {
                String v1_1 = v1_3.edit();
                v1_1.putBoolean("dev_log", 1);
                v1_1.apply();
                v1_0 = "Log menu enabled";
            }
            android.widget.Toast.makeText(this.a, v1_0, 0).show();
        }
        return;
    }

    public static CharSequence tint(String p1)
    {
        return a.y.tint2(p1, 1130102784);
    }

    public static CharSequence tint2(String p5, float p6)
    {
        if (p5.indexOf(9745) >= 0) {
            String v5_1 = p5.replace(" \u2611", "\t\u2611");
            android.text.Spannable v1_0 = ((android.text.Spannable) a.y.tabsAt(v5_1, p6));
            int v0_2 = v5_1.indexOf(9745);
            v1_0.setSpan(new android.text.style.ForegroundColorSpan(-23552), v0_2, (v0_2 + 1), 33);
            return v1_0;
        } else {
            return p5;
        }
    }

    public void onClick(android.view.View p2)
    {
        if (!(p2 instanceof android.view.ViewGroup)) {
            if (p2 != this.row) {
                this.menu(p2);
                return;
            } else {
                this.tap();
                return;
            }
        } else {
            this.install(((android.view.ViewGroup) p2));
            return;
        }
    }
}
