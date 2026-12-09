package mod.goggleview;
public final class WifiSet {

    public static void show(android.app.Activity p6)
    {
        try {
            Throwable v0_1 = new android.webkit.WebView(p6);
            v0_1.getSettings().setJavaScriptEnabled(1);
            v0_1.addJavascriptInterface(new mod.goggleview.WifiPanel(p6), "G");
            v0_1.setBackgroundColor(-16777216);
            v0_1.setScrollbarFadingEnabled(0);
            v0_1.setMinimumHeight(((int) (p6.getResources().getDisplayMetrics().density * 1135869952)));
            v0_1.loadUrl("file:///android_asset/wifi-panel.html");
            android.widget.Toast v1_9 = new android.app.AlertDialog$Builder(p6);
            v1_9.setTitle("Wi-Fi Liveview");
            v1_9.setView(v0_1);
            v1_9.setPositiveButton("Close", 0);
            android.widget.Toast v1_11 = v1_9.create();
            v1_11.show();
            mod.goggleview.Sb.dlg(p6, v1_11);
            mod.goggleview.WebRtcPanel.liftTitle(v1_11);
            mod.goggleview.Sb.bold(v1_11);
            v1_11.getButton(-1).setTextColor(-23552);
            return;
        } catch (Throwable v0_2) {
            android.widget.Toast v1_13 = new StringBuilder();
            v1_13.append("Wi-Fi Liveview: ");
            v1_13.append(v0_2);
            android.widget.Toast.makeText(p6, v1_13.toString(), 1).show();
            return;
        }
    }
}
