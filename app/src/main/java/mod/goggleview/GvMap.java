package mod.goggleview;
public final class GvMap {
    public static android.content.Context c;
    public static boolean fsOn;
    private static android.view.ViewGroup p;
    private static int pi;
    private static android.webkit.WebView v;

    private GvMap()
    {
        return;
    }

    private static void apply(android.content.Context p4)
    {
        android.webkit.WebView v0 = mod.goggleview.GvMap.v;
        if (v0 != null) {
            int v2_0;
            android.content.SharedPreferences v1 = mod.goggleview.GvMap.prefs(p4);
            int v2_6 = v1.getBoolean("map_on", 0);
            mod.goggleview.PhoneLoc.overlay(p4, 1);
            v0.resumeTimers();
            if (v2_6 == 0) {
                v2_0 = 8;
            } else {
                v2_0 = 0;
            }
            v0.setVisibility(v2_0);
            v1.getInt("map_alpha", 100);
            v0.setAlpha(1065353216);
        }
        return;
    }

    public static boolean back()
    {
        if (mod.goggleview.GvMap.fsOn) {
            android.webkit.WebView v1 = mod.goggleview.GvMap.v;
            if (v1 != null) {
                v1.evaluateJavascript("window.gvBack&&window.gvBack()", 0);
                return 1;
            }
        }
        return 0;
    }

    public static android.view.View create(android.content.Context p8)
    {
        android.webkit.WebView v0_0 = mod.goggleview.GvMap.v;
        if (v0_0 == null) {
            mod.goggleview.WebRtcGlue.startLog(p8);
            android.util.Log.w("GVmap", "v0.3.2 (rbl slice-join-4): session logger started");
            android.webkit.WebView v0_2 = new android.webkit.WebView(p8);
            v0_2.setBackgroundColor(0);
            mod.goggleview.GvMapBridge v1_1 = v0_2.getSettings();
            v1_1.setJavaScriptEnabled(1);
            v1_1.setDomStorageEnabled(1);
            v0_2.addJavascriptInterface(new mod.goggleview.GvMapBridge(), "GVMap");
            mod.goggleview.GvRec.attach(p8, v0_2);
            try {
                String v3_1 = p8.getAssets().open("gvmap.html");
                String v4_2 = new byte[v3_1.available()];
                int v5_0 = 0;
            } catch (String v3) {
                mod.goggleview.GvMap.v = v0_2;
                mod.goggleview.GvMap.c = p8;
            }
            while(true) {
                String v6_1 = (v4_2.length - v5_0);
                if (v6_1 <= null) {
                    break;
                }
                int v7_0 = v3_1.read(v4_2, v5_0, v6_1);
                if (v7_0 < 0) {
                    break;
                }
                v5_0 += v7_0;
            }
            v3_1.close();
            v0_2.loadDataWithBaseURL("https://map.goggleview.local/", new String(v4_2, "UTF-8"), "text/html", "UTF-8", 0);
        } else {
            mod.goggleview.GvMap.detach(v0_0);
            if (mod.goggleview.GvMap.c != p8) {
                v0_0.destroy();
            }
        }
        mod.goggleview.GvMap.apply(p8);
        return mod.goggleview.GvMap.v;
    }

    public static void cycleAlpha(android.content.Context p4)
    {
        android.content.SharedPreferences$Editor v0_0 = mod.goggleview.GvMap.prefs(p4);
        int v3_1 = (v0_0.getInt("map_alpha", 100) - 25);
        if (v3_1 < 25) {
            v3_1 = 100;
        }
        v0_0.edit().putInt("map_alpha", v3_1).apply();
        mod.goggleview.GvMap.apply(p4);
        return;
    }

    private static void detach(android.view.View p2)
    {
        android.view.ViewGroup v0_0 = p2.getParent();
        if ((v0_0 instanceof android.view.ViewGroup)) {
            ((android.view.ViewGroup) v0_0).removeView(p2);
        }
        return;
    }

    public static void doFs(boolean p5)
    {
        android.webkit.WebView v0 = mod.goggleview.GvMap.v;
        if (v0 != null) {
            mod.goggleview.GvMap.fsOn = p5;
            mod.goggleview.WaitFx.fsHide(p5);
            android.view.ViewGroup v1_2 = v0.getContext();
            mod.goggleview.PhoneLoc.fsChanged(v1_2, p5);
            if ((v1_2 instanceof android.app.Activity)) {
                android.view.ViewGroup v1_3 = ((android.app.Activity) v1_2);
                mod.goggleview.Sb.set(v1_3, p5);
                android.view.ViewGroup v1_0 = v1_3.findViewById(16908290);
                if ((v1_0 instanceof android.view.ViewGroup)) {
                    android.view.ViewGroup v1_1 = ((android.view.ViewGroup) v1_0);
                    if (!p5) {
                        android.widget.FrameLayout$LayoutParams v2_2 = mod.goggleview.GvMap.p;
                        if (v2_2 != null) {
                            v1_1.removeView(v0);
                            v2_2.addView(v0, mod.goggleview.GvMap.pi, new android.widget.FrameLayout$LayoutParams(-1, -1));
                            v0.requestFocus();
                            v0.invalidate();
                            mod.goggleview.GvMap.p = 0;
                        }
                    } else {
                        android.widget.FrameLayout$LayoutParams v2_3 = v0.getParent();
                        if ((v2_3 != v1_1) && ((v2_3 instanceof android.view.ViewGroup))) {
                            android.widget.FrameLayout$LayoutParams v2_4 = ((android.view.ViewGroup) v2_3);
                            int v3_4 = v2_4.indexOfChild(v0);
                            mod.goggleview.GvMap.p = v2_4;
                            mod.goggleview.GvMap.pi = v3_4;
                            v2_4.removeView(v0);
                            v1_1.addView(v0, new android.widget.FrameLayout$LayoutParams(-1, -1));
                            v0.requestFocus();
                            v0.invalidate();
                        }
                    }
                }
            }
        }
        return;
    }

    public static void file(String p7)
    {
        try {
            if (p7 != null) {
                java.io.FileWriter v0_0 = mod.goggleview.GvMap.c;
                if (v0_0 != null) {
                    String v1_4 = new java.io.File(v0_0.getFilesDir(), "gv_probe.log");
                    if (v1_4.length() > 200000) {
                        v1_4.delete();
                    }
                    java.io.FileWriter v0_2 = new java.io.FileWriter(v1_4, 1);
                    String v1_1 = new StringBuilder();
                    v1_1.append(new java.util.Date().toString());
                    v1_1.append("  ");
                    v1_1.append(p7);
                    v1_1.append("\n");
                    v0_2.write(v1_1.toString());
                    v0_2.close();
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    public static boolean isFsOn()
    {
        if (mod.goggleview.GvMap.fsOn) {
            android.webkit.WebView v1 = mod.goggleview.GvMap.v;
            if (v1 != null) {
                return v1.isAttachedToWindow();
            }
        }
        return 0;
    }

    public static boolean isOn(android.content.Context p3)
    {
        return mod.goggleview.GvMap.prefs(p3).getBoolean("map_on", 0);
    }

    public static String labelAlpha(android.content.Context p4)
    {
        String v0_3 = (100 - mod.goggleview.GvMap.prefs(p4).getInt("map_alpha", 100));
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("Map transparency: ");
        v1_2.append(v0_3);
        v1_2.append(37);
        return v1_2.toString();
    }

    public static String labelOverlay(android.content.Context p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("Map Overlay");
        if (mod.goggleview.GvMap.isOn(p3)) {
            v0_1.append(32);
            v0_1.append(9745);
        }
        return v0_1.toString();
    }

    public static String loadMap()
    {
        String v1 = "";
        android.content.SharedPreferences v0_0 = mod.goggleview.GvMap.v;
        if (v0_0 != null) {
            v1 = mod.goggleview.GvMap.prefs(v0_0.getContext()).getString("saved_map", "");
        }
        return v1;
    }

    public static void log(String p2)
    {
        if (p2 != null) {
            try {
                android.util.Log.i("GVusb", p2);
            } catch (Throwable) {
            }
            mod.goggleview.GvMap.file(p2);
        }
        return;
    }

    private static android.content.SharedPreferences prefs(android.content.Context p2)
    {
        return p2.getSharedPreferences("goggleview_prefs", 0);
    }

    public static void saveMap(String p3)
    {
        if ((p3 == null) || (p3.length() == 0)) {
            mod.goggleview.DumlProbe.clear();
            mod.goggleview.PhoneLoc.clear();
            mod.goggleview.RblDl.reset();
        }
        mod.goggleview.GvRec.onMap(p3);
        android.content.SharedPreferences$Editor v0_5 = mod.goggleview.GvMap.v;
        if (v0_5 != null) {
            mod.goggleview.GvMap.prefs(v0_5.getContext()).edit().putString("saved_map", p3).commit();
        }
        return;
    }

    public static void setFs(boolean p2)
    {
        android.webkit.WebView v0 = mod.goggleview.GvMap.v;
        if (v0 != null) {
            v0.post(new mod.goggleview.GvMapFs(p2));
        }
        return;
    }

    public static void toggle(android.content.Context p4)
    {
        android.webkit.WebView v0_0 = mod.goggleview.GvMap.prefs(p4);
        int v3_1 = (v0_0.getBoolean("map_on", 0) ^ 1);
        v0_0.edit().putBoolean("map_on", v3_1).apply();
        mod.goggleview.GvMap.apply(p4);
        if (v3_1 != 0) {
            android.webkit.WebView v0_2 = mod.goggleview.GvMap.v;
            if (v0_2 != null) {
                v0_2.evaluateJavascript("window.gvActivate&&window.gvActivate()", 0);
            }
        }
        return;
    }

    public static void unsave()
    {
        mod.goggleview.GvRec.unpin();
        mod.goggleview.GvRec.keep();
        android.content.SharedPreferences$Editor v0_1 = mod.goggleview.GvMap.v;
        if (v0_1 != null) {
            mod.goggleview.GvMap.prefs(v0_1.getContext()).edit().remove("saved_map").commit();
        }
        return;
    }
}
