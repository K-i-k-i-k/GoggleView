package mod.goggleview;
public final class RelNotes implements java.lang.Runnable, android.view.View$OnClickListener, android.content.DialogInterface$OnClickListener {
    private final android.app.Activity a;

    public RelNotes(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    private void show()
    {
        try {
            android.app.AlertDialog v3_2 = new android.app.AlertDialog$Builder(this.a);
            v3_2.setTitle("Release Notes");
            v3_2.setMessage("GoggleView v0.3.2\n\nWhat\'s new:\n\u2022 LINKED UP : Stats, RTMP Server, and Map Overlay are all synced with app GoggleView-R");
            v3_2.setPositiveButton("CLOSE", 0);
            android.app.AlertDialog v3_1 = v3_2.create();
            v3_1.show();
            mod.goggleview.Sb.bold(v3_1);
            v3_1.getButton(-1).setTextColor(-23552);
        } catch (Throwable) {
        }
        return;
    }

    public void onClick(android.content.DialogInterface p1, int p2)
    {
        this.show();
        return;
    }

    public void onClick(android.view.View p1)
    {
        this.show();
        return;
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
            android.content.SharedPreferences$Editor v1_3 = v0.getSharedPreferences("goggleview_prefs", 0);
            if ("0.3.2".equals(v1_3.getString("rn_seen", ""))) {
                return;
            } else {
                this.show();
                android.content.SharedPreferences$Editor v1_0 = v1_3.edit();
                v1_0.putString("rn_seen", "0.3.2");
                v1_0.apply();
                return;
            }
        }
    }
}
