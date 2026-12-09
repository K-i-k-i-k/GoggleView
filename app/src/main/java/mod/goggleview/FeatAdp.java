package mod.goggleview;
public class FeatAdp extends android.widget.ArrayAdapter {
    public boolean grey;
    public int hl;

    public FeatAdp(android.content.Context p2, int p3, java.util.List p4)
    {
        super(p2, p3, p4);
        super.hl = -1;
        return;
    }

    public static void fix(android.widget.TextView p2)
    {
        CharSequence v0_2 = p2.getText().toString();
        if (v0_2.indexOf(9) >= 0) {
            p2.setText(a.y.tint2(v0_2, mod.goggleview.FeatAdp.tab(p2)));
            return;
        } else {
            return;
        }
    }

    public static float tab(android.widget.TextView p4)
    {
        return ((p4.getPaint().measureText("Replay Before Loss") / p4.getResources().getDisplayMetrics().density) + 1096810496);
    }

    public android.view.View getView(int p9, android.view.View p10, android.view.ViewGroup p11)
    {
        android.view.View v0 = super.getView(p9, p10, p11);
        try {
            android.widget.TextView v2_1 = ((android.widget.TextView) v0);
            android.content.Context v3_2 = v2_1.getText().toString();
            String v5_0 = "gv_ic_hourglass";
        } catch (Throwable) {
            if (this.hl != p9) {
                v0.setBackgroundColor(0);
                return v0;
            } else {
                if (!this.grey) {
                    int v1_3 = -285239296;
                } else {
                    v1_3 = -293568384;
                }
                v0.setBackgroundColor(v1_3);
                return v0;
            }
        }
        if (v3_2.startsWith("Waiting Feed")) {
            android.content.Context v3_0 = v2_1.getContext();
            boolean v4_13 = v3_0.getResources();
            String v5_1 = v4_13.getIdentifier(v5_0, "drawable", v3_0.getPackageName());
            if (v5_1 != null) {
                v2_1.setCompoundDrawablesRelativeWithIntrinsicBounds(v3_0.getDrawable(v5_1), 0, 0, 0);
                v2_1.setCompoundDrawablePadding(((int) (v4_13.getDisplayMetrics().density * 1092616192)));
                mod.goggleview.FeatAdp.fix(v2_1);
            }
        } else {
            v5_0 = "gv_ic_replay";
            if (!v3_2.startsWith("Replay Before Loss")) {
                v5_0 = "gv_ic_pin";
                if (v3_2.startsWith("Map Overlay")) {
                } else {
                    v5_0 = "gv_ic_cast";
                    if (v3_2.startsWith("WebRTC")) {
                    } else {
                        v5_0 = "gv_ic_rtmp";
                        if (v3_2.startsWith("RTMP Server")) {
                        } else {
                            v5_0 = "gv_ic_wifi";
                            if (v3_2.startsWith("Wi-Fi Liveview")) {
                            } else {
                                v5_0 = "gv_ic_wifi";
                                if (v3_2.startsWith("Goggles Wi-Fi")) {
                                }
                            }
                        }
                    }
                }
            }
        }
        v2_1.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }

    public int wid()
    {
        android.widget.TextView v0_2 = ((android.widget.TextView) super.getView(0, 0, 0));
        return ((int) ((((mod.goggleview.FeatAdp.tab(v0_2) + 1108869120) * v0_2.getResources().getDisplayMetrics().density) + ((float) (v0_2.getPaddingLeft() + v0_2.getPaddingRight()))) + v0_2.getPaint().measureText("\u2611")));
    }
}
