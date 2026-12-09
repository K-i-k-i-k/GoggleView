package mod.goggleview;
public class UpdRx extends android.content.BroadcastReceiver {

    public UpdRx()
    {
        return;
    }

    public void onReceive(android.content.Context p5, android.content.Intent p6)
    {
        try {
            int v0_1 = p6.getIntExtra("android.content.pm.extra.STATUS", -999);
        } catch (Exception) {
            return;
        }
        if (v0_1 != -1) {
            if ((v0_1 == 0) || (v0_1 == 3)) {
                return;
            } else {
                android.widget.Toast v1_1 = p6.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                if (v1_1 == null) {
                    v1_1 = "Update failed";
                }
                android.widget.Toast.makeText(p5, v1_1, 1).show();
                return;
            }
        } else {
            android.widget.Toast v1_5 = ((android.content.Intent) p6.getParcelableExtra("android.intent.extra.INTENT"));
            v1_5.addFlags(268435456);
            p5.startActivity(v1_5);
            return;
        }
    }
}
