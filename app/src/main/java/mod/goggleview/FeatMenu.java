package mod.goggleview;
public class FeatMenu implements java.lang.Runnable, android.widget.AdapterView$OnItemClickListener, android.widget.AdapterView$OnItemLongClickListener, android.view.View$OnTouchListener {
    private mod.goggleview.MainActivity act;
    private mod.goggleview.FeatAdp adp;
    private int drag;
    private java.util.ArrayList keys;
    private java.util.ArrayList labels;
    private android.widget.ListView lv;
    private android.widget.ListPopupWindow pop;
    private boolean swallow;

    public FeatMenu(mod.goggleview.MainActivity p2)
    {
        this.act = p2;
        this.drag = -1;
        return;
    }

    private void commit()
    {
        java.util.ArrayList v0 = this.order();
        java.util.ArrayList v1 = this.keys;
        int v2 = v0.size();
        int v3 = 0;
        int v4 = 0;
        while (v3 < v2) {
            if ((this.visible(((String) v0.get(v3)))) && (v4 < v1.size())) {
                v0.set(v3, v1.get(v4));
                v4++;
            }
            v3++;
        }
        this.save(v0);
        return;
    }

    private void go(String p3)
    {
        mod.goggleview.MainActivity v0 = this.act;
        if (!"Goggles Wi-Fi".equals(p3)) {
            if (!"WebRTC".equals(p3)) {
                if (!"Map Overlay".equals(p3)) {
                    if (!"Replay Before Loss".equals(p3)) {
                        if (!"RTMP Server".equals(p3)) {
                            if (!"Waiting Feed".equals(p3)) {
                                mod.goggleview.WifiSet.show(v0);
                                return;
                            } else {
                                mod.goggleview.WaitFeed.show(v0);
                                return;
                            }
                        } else {
                            mod.goggleview.RtmpIn.showPanel(v0);
                            return;
                        }
                    } else {
                        mod.goggleview.GvRec.toggleRbl(v0);
                        return;
                    }
                } else {
                    mod.goggleview.GvMap.toggle(v0);
                    return;
                }
            } else {
                mod.goggleview.WebRtcPanel.show(v0);
                return;
            }
        } else {
            mod.goggleview.GvGogWifi.start(v0);
            return;
        }
    }

    private CharSequence label(String p4)
    {
        mod.goggleview.MainActivity v0 = this.act;
        if (!"Goggles Wi-Fi".equals(p4)) {
            if (!"WebRTC".equals(p4)) {
                if (!"Map Overlay".equals(p4)) {
                    if (!"Replay Before Loss".equals(p4)) {
                        if (!"RTMP Server".equals(p4)) {
                            if (!"Waiting Feed".equals(p4)) {
                                return a.y.tint2("Wi-Fi Liveview \u2611", 1128005632);
                            } else {
                                if ((mod.goggleview.WaitFeed.mode(v0) == 0) && (mod.goggleview.WaitFx.fx(v0) == 0)) {
                                    CharSequence v1_13 = "Waiting Feed";
                                } else {
                                    v1_13 = "Waiting Feed \u2611";
                                }
                                return a.y.tint2(v1_13, 1128005632);
                            }
                        } else {
                            return a.y.tint2(mod.goggleview.RtmpIn.label(), 1128005632);
                        }
                    } else {
                        return a.y.tint2(mod.goggleview.GvRec.labelRbl(v0), 1128005632);
                    }
                } else {
                    return a.y.tint2(mod.goggleview.GvMap.labelOverlay(v0), 1128005632);
                }
            } else {
                return mod.goggleview.WebRtcGlue.label();
            }
        } else {
            return a.y.tint2("Goggles Wi-Fi", 1128005632);
        }
    }

    private void open()
    {
        android.view.View v0 = a.y.lastAnchor;
        if (v0 != null) {
            mod.goggleview.MainActivity v1 = this.act;
            int v2_1 = new java.util.ArrayList();
            int v3_2 = new java.util.ArrayList();
            v3_2.add("\u25c2  Back");
            android.widget.ListPopupWindow v4_0 = this.order();
            android.widget.ListView v5_0 = v4_0.size();
            mod.goggleview.FeatAdp v6_0 = 0;
            while (v6_0 < v5_0) {
                android.graphics.drawable.ColorDrawable v7_3 = ((String) v4_0.get(v6_0));
                if (this.visible(v7_3)) {
                    v2_1.add(v7_3);
                    v3_2.add(this.label(v7_3));
                }
                v6_0++;
            }
            this.keys = v2_1;
            this.labels = v3_2;
            android.widget.ListPopupWindow v4_2 = new android.widget.ListPopupWindow(v1, 0, 16843520);
            this.pop = v4_2;
            android.widget.ListView v5_3 = new mod.goggleview.FeatAdp(v1, 17367043, v3_2);
            this.adp = v5_3;
            v4_2.setAdapter(v5_3);
            v4_2.setAnchorView(v0);
            v4_2.setContentWidth(v5_3.wid());
            v4_2.setModal(1);
            v4_2.setOnItemClickListener(this);
            v4_2.show();
            v4_2.clearListSelection();
            android.widget.ListView v5_6 = v4_2.getListView();
            if (v5_6 != null) {
                this.lv = v5_6;
                mod.goggleview.FeatAdp v6_4 = new android.graphics.drawable.StateListDrawable();
                android.graphics.drawable.ColorDrawable v7_1 = new android.graphics.drawable.ColorDrawable(587202559);
                int[] v8_2 = new int[1];
                v8_2[0] = 16842919;
                v6_4.addState(v8_2, v7_1);
                v5_6.setSelector(v6_4);
                v5_6.setOnItemLongClickListener(this);
                v5_6.setOnTouchListener(this);
                mod.goggleview.FeatHint.start(v1, v4_2, this.adp, v5_6, this);
            }
            return;
        } else {
            return;
        }
    }

    private java.util.ArrayList order()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.List v1_2 = new String[7];
        v1_2[0] = "Map Overlay";
        v1_2[1] = "Replay Before Loss";
        v1_2[2] = "WebRTC";
        v1_2[3] = "RTMP Server";
        v1_2[4] = "Waiting Feed";
        v1_2[5] = "Wi-Fi Liveview";
        v1_2[6] = "Goggles Wi-Fi";
        java.util.List v1_1 = java.util.Arrays.asList(v1_2);
        int v2_8 = this.act.getSharedPreferences("goggleview_prefs", 0).getString("feat_order2", "").split(",");
        int v3_8 = v2_8.length;
        int v4_2 = 0;
        while (v4_2 < v3_8) {
            Object v5_1 = v2_8[v4_2];
            if ((v1_1.contains(v5_1)) && (!v0_1.contains(v5_1))) {
                v0_1.add(v5_1);
            }
            v4_2++;
        }
        int v2_10 = v1_1.size();
        int v4_3 = 0;
        while (v4_3 < v2_10) {
            Object v5_0 = v1_1.get(v4_3);
            if (!v0_1.contains(v5_0)) {
                v0_1.add(v5_0);
            }
            v4_3++;
        }
        return v0_1;
    }

    private void save(java.util.ArrayList p5)
    {
        android.content.SharedPreferences$Editor v0_2 = this.act.getSharedPreferences("goggleview_prefs", 0).edit();
        if (p5 != null) {
            v0_2.putString("feat_order2", android.text.TextUtils.join(",", p5));
        } else {
            v0_2.remove("feat_order2");
        }
        v0_2.apply();
        return;
    }

    public static void show(mod.goggleview.MainActivity p4)
    {
        android.view.View v0 = a.y.lastAnchor;
        if (v0 != null) {
            mod.goggleview.FeatMenu v1_0 = a.y.lastPopup;
            if (v1_0 != null) {
                v1_0.dismiss();
            }
            v0.postDelayed(new mod.goggleview.FeatMenu(p4), 120);
        }
        return;
    }

    private boolean visible(String p3)
    {
        if (!"Goggles Wi-Fi".equals(p3)) {
            if (!"Wi-Fi Liveview".equals(p3)) {
                return 1;
            } else {
                return this.act.wifiLive();
            }
        } else {
            return this.act.gogglesLive();
        }
    }

    public void hintSwap(int p4, int p5)
    {
        java.util.Collections.swap(this.labels, p4, p5);
        java.util.Collections.swap(this.keys, (p4 - 1), (p5 - 1));
        return;
    }

    public void onItemClick(android.widget.AdapterView p3, android.view.View p4, int p5, long p6)
    {
        mod.goggleview.FeatHint.stopNow();
        this.pop.dismiss();
        if (p5 != 0) {
            int v0_1 = (p5 - 1);
            if (v0_1 < this.keys.size()) {
                this.go(((String) this.keys.get(v0_1)));
            }
            return;
        } else {
            a.y.back();
            return;
        }
    }

    public boolean onItemLongClick(android.widget.AdapterView p4, android.view.View p5, int p6, long p7)
    {
        mod.goggleview.FeatHint.stopNow();
        if (p6 != 0) {
            this.drag = p6;
            this.lv.requestDisallowInterceptTouchEvent(1);
            int v2_0 = this.adp;
            v2_0.hl = p6;
            v2_0.notifyDataSetChanged();
            p5.performHapticFeedback(0);
            return 1;
        } else {
            return 1;
        }
    }

    public boolean onTouch(android.view.View p8, android.view.MotionEvent p9)
    {
        int v0_0 = mod.goggleview.FeatHint.blocked();
        if (v0_0 == 0) {
            int v0_1 = mod.goggleview.FeatHint.stopNow();
            if (v0_1 == 0) {
                if (!this.swallow) {
                    int v0_5 = this.drag;
                    if (v0_5 >= 1) {
                        mod.goggleview.FeatAdp v2_0 = p9.getActionMasked();
                        if (v2_0 != 2) {
                            if ((v2_0 == 1) || (v2_0 == 3)) {
                                this.drag = -1;
                                mod.goggleview.FeatAdp v2_2 = this.adp;
                                v2_2.hl = -1;
                                v2_2.notifyDataSetChanged();
                                android.view.MotionEvent v4_0 = android.view.MotionEvent.obtain(p9);
                                v4_0.setAction(3);
                                this.lv.onTouchEvent(v4_0);
                                v4_0.recycle();
                                this.commit();
                            }
                            return 1;
                        } else {
                            mod.goggleview.FeatAdp v2_5 = this.lv.pointToPosition(((int) p9.getX()), ((int) p9.getY()));
                            if ((v2_5 >= 1) && ((v2_5 != v0_5) && (v2_5 < this.labels.size()))) {
                                java.util.Collections.swap(this.labels, v0_5, v2_5);
                                java.util.Collections.swap(this.keys, (v0_5 - 1), (v2_5 - 1));
                                mod.goggleview.FeatAdp v3_11 = this.adp;
                                v3_11.hl = v2_5;
                                v3_11.notifyDataSetChanged();
                                this.drag = v2_5;
                            }
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    int v1_0 = p9.getActionMasked();
                    if ((v1_0 == 1) || (v1_0 == 3)) {
                        this.swallow = 0;
                    }
                    return 1;
                }
            } else {
                this.swallow = v0_1;
                return v0_1;
            }
        } else {
            return v0_0;
        }
    }

    public void run()
    {
        this.open();
        return;
    }
}
