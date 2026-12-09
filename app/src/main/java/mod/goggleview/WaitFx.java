package mod.goggleview;
final class WaitFx {
    static android.animation.ObjectAnimator anim;
    static android.view.View animT;
    static android.animation.ObjectAnimator flick;
    static android.widget.FrameLayout fxv;
    static mod.goggleview.WaitFx$G gl;
    static mod.goggleview.WaitFx$V gv;
    static int origColor;
    static android.animation.ObjectAnimator roll;

    static void apply(android.widget.TextView p8, int p9)
    {
        try {
            android.content.Context v0 = p8.getContext();
            int v1 = mod.goggleview.WaitFx.fx(v0);
            int v2 = mod.goggleview.WaitFeed.mode(v0);
            int v3 = 0;
        } catch (Throwable) {
            return;
        }
        if ((p9 == 0) && (v2 != 2)) {
            v3 = 1;
        }
        android.view.View v5 = 0;
        if ((v3 != 0) && (v1 == 1)) {
            if (v2 != 0) {
                android.widget.FrameLayout v4_1 = mod.goggleview.WaitFeed.ov;
                if (v4_1 != null) {
                    android.view.View v6_1 = v4_1.getChildAt(0);
                    if ((v6_1 instanceof android.widget.ImageView)) {
                        v5 = v6_1;
                    }
                }
            } else {
                v5 = p8;
            }
        }
        mod.goggleview.WaitFx.blink(v5);
        if ((v3 == 0) || (v1 != 2)) {
            mod.goggleview.WaitFx.retroOff();
            return;
        } else {
            mod.goggleview.WaitFx.retroOn(p8);
            return;
        }
    }

    static android.graphics.drawable.Drawable band(android.content.Context p6)
    {
        return new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable$Orientation.TOP_BOTTOM, new int[] {16777215, 452984831, 16777215}));
    }

    static void blink(android.view.View p6)
    {
        android.widget.TextView v0_0 = mod.goggleview.WaitFx.animT;
        if (v0_0 != p6) {
            android.animation.ObjectAnimator v1_3 = mod.goggleview.WaitFx.anim;
            if (v1_3 != null) {
                v1_3.cancel();
            }
            if (v0_0 != null) {
                v0_0.setAlpha(1065353216);
                if ((v0_0 instanceof android.widget.TextView)) {
                    ((android.widget.TextView) v0_0).setTextColor(mod.goggleview.WaitFx.origColor);
                }
            }
            mod.goggleview.WaitFx.anim = 0;
            mod.goggleview.WaitFx.animT = p6;
            if (p6 != null) {
                android.animation.ObjectAnimator v1_4;
                if (!(p6 instanceof android.widget.TextView)) {
                    int v2_2 = new float[2];
                    v2_2[0] = 1065353216;
                    v2_2[1] = 1041865114;
                    v1_4 = android.animation.ObjectAnimator.ofFloat(p6, "alpha", v2_2);
                } else {
                    android.animation.ObjectAnimator v1_5 = ((android.widget.TextView) p6).getCurrentTextColor();
                    mod.goggleview.WaitFx.origColor = v1_5;
                    int v2_5 = ((16777215 & v1_5) | 637534208);
                    int v4_3 = new int[2];
                    v4_3[0] = v1_5;
                    v4_3[1] = v2_5;
                    v1_4 = android.animation.ObjectAnimator.ofArgb(((android.widget.TextView) p6), "textColor", v4_3);
                }
                v1_4.setDuration(3500);
                v1_4.setRepeatCount(-1);
                v1_4.setRepeatMode(2);
                v1_4.start();
                mod.goggleview.WaitFx.anim = v1_4;
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    static void box(android.widget.Button p9, boolean p10)
    {
        int v2_3;
        android.graphics.drawable.InsetDrawable v3_0;
        android.content.Context v0 = p9.getContext();
        int v1_4 = ((float) mod.goggleview.WaitFeed.dp(v0, 5));
        if (!p10) {
            v2_3 = -10856101;
            v3_0 = -8684932;
        } else {
            v2_3 = -23552;
            v3_0 = -23552;
        }
        android.graphics.drawable.StateListDrawable v4_1 = new android.graphics.drawable.GradientDrawable();
        v4_1.setColor(v2_3);
        v4_1.setCornerRadius(v1_4);
        int v5_1 = new android.graphics.drawable.GradientDrawable();
        v5_1.setColor(v3_0);
        v5_1.setCornerRadius(v1_4);
        int v6_1 = new android.graphics.drawable.StateListDrawable();
        int v7_1 = new int[1];
        v7_1[0] = 16842919;
        v6_1.addState(v7_1, v5_1);
        int v7_2 = new int[0];
        v6_1.addState(v7_2, v4_1);
        if (!p10) {
            int v1_2 = mod.goggleview.WaitFeed.dp(v0, 4);
            int v2_2 = mod.goggleview.WaitFeed.dp(v0, 6);
            p9.setBackground(new android.graphics.drawable.InsetDrawable(v6_1, v1_2, v2_2, v1_2, v2_2));
            return;
        } else {
            p9.setBackground(v6_1);
            return;
        }
    }

    static android.graphics.drawable.Drawable crt(android.content.Context p10)
    {
        android.graphics.drawable.GradientDrawable v0_1 = new android.graphics.drawable.GradientDrawable();
        v0_1.setGradientType(1);
        v0_1.setColors(new int[] {0, 335544320, -1342177280}));
        android.content.res.Resources v6 = p10.getResources();
        android.util.DisplayMetrics v7 = v6.getDisplayMetrics();
        v0_1.setGradientRadius((((float) Math.max(v7.widthPixels, v7.heightPixels)) * 1058642330));
        android.graphics.Bitmap v2_2 = android.graphics.Bitmap.createBitmap(new int[] {0, 603979776, 1879048192, 603979776}), 1, 4, android.graphics.Bitmap$Config.ARGB_8888);
        v2_2.setDensity(0);
        android.graphics.drawable.BitmapDrawable v3_4 = new android.graphics.drawable.BitmapDrawable(v6, v2_2);
        v3_4.setTileModeXY(android.graphics.Shader$TileMode.REPEAT, android.graphics.Shader$TileMode.REPEAT);
        android.graphics.drawable.Drawable[] v4_4 = new android.graphics.drawable.Drawable[2];
        v4_4[0] = v0_1;
        v4_4[1] = v3_4;
        return new android.graphics.drawable.LayerDrawable(v4_4);
    }

    static void fsHide(boolean p2)
    {
        android.widget.FrameLayout v0 = mod.goggleview.WaitFx.fxv;
        if (v0 != null) {
            int v1;
            if (!p2) {
                v1 = 0;
            } else {
                v1 = 8;
            }
            v0.setVisibility(v1);
            return;
        } else {
            if (!p2) {
                mod.goggleview.WaitFeed.refresh();
            }
            return;
        }
    }

    static int fx(android.content.Context p3)
    {
        int v0_2 = p3.getSharedPreferences("goggleview_prefs", 0).getInt("wait_fx", 0);
        if (v0_2 == 3) {
            v0_2 = 0;
        }
        return v0_2;
    }

    static android.widget.Button mk(android.content.Context p5, String p6)
    {
        android.widget.Button v0_1 = new android.widget.Button(p5);
        v0_1.setText(p6);
        v0_1.setAllCaps(0);
        v0_1.setTextSize(1094713344);
        v0_1.setTypeface(0, 1);
        v0_1.setGravity(17);
        v0_1.setIncludeFontPadding(0);
        v0_1.setTextAlignment(4);
        v0_1.setMinHeight(0);
        v0_1.setMinimumHeight(0);
        v0_1.setMinWidth(0);
        v0_1.setMinimumWidth(0);
        v0_1.setStateListAnimator(0);
        v0_1.setPadding(mod.goggleview.WaitFeed.dp(p5, 14), mod.goggleview.WaitFeed.dp(p5, 0), mod.goggleview.WaitFeed.dp(p5, 14), mod.goggleview.WaitFeed.dp(p5, 8));
        return v0_1;
    }

    static void reapply()
    {
        mod.goggleview.HdmiWait.refresh();
        try {
            android.widget.TextView v0 = mod.goggleview.WaitFeed.tv;
        } catch (Throwable) {
            return;
        }
        if (v0 == null) {
            return;
        } else {
            mod.goggleview.WaitFx.apply(v0, v0.getVisibility());
            return;
        }
    }

    static void retroOff()
    {
        try {
            int v4_0 = mod.goggleview.WaitFx.gl;
        } catch (Throwable) {
            return;
        }
        if (v4_0 != 0) {
            mod.goggleview.WaitFx.gl = 0;
            android.view.View v5_1 = v4_0.t;
            v5_1.removeCallbacks(v4_0);
            v5_1.setTranslationX(0);
        }
        mod.goggleview.WaitFx.gv = 0;
        boolean v0_0 = mod.goggleview.WaitFx.roll;
        android.animation.ObjectAnimator v1 = mod.goggleview.WaitFx.flick;
        android.widget.FrameLayout v2 = mod.goggleview.WaitFx.fxv;
        mod.goggleview.WaitFx.roll = 0;
        mod.goggleview.WaitFx.flick = 0;
        mod.goggleview.WaitFx.fxv = 0;
        if (v0_0) {
            v0_0.cancel();
        }
        if (v1 != null) {
            v1.cancel();
        }
        if (v2 == null) {
            return;
        } else {
            android.view.ViewGroup v3_1 = v2.getParent();
            if (!(v3_1 instanceof android.view.ViewGroup)) {
                return;
            } else {
                ((android.view.ViewGroup) v3_1).removeView(v2);
                return;
            }
        }
    }

    static void retroOn(android.view.View p12)
    {
        if (!mod.goggleview.GvMap.fsOn) {
            android.app.Activity v0_1 = p12.getContext();
            if ((v0_1 instanceof android.app.Activity)) {
                android.app.Activity v0_2 = ((android.app.Activity) v0_1);
                android.view.ViewGroup v1_0 = v0_2.getWindow().getDecorView();
                if ((v1_0 instanceof android.view.ViewGroup)) {
                    android.view.ViewGroup v1_1 = ((android.view.ViewGroup) v1_0);
                    android.widget.FrameLayout v2_1 = mod.goggleview.WaitFx.fxv;
                    if (v2_1 != null) {
                        if (v2_1.getParent() != v1_1) {
                            mod.goggleview.WaitFx.retroOff();
                        } else {
                            return;
                        }
                    }
                    android.widget.FrameLayout v3_2 = new android.widget.FrameLayout(v0_2);
                    android.view.View v9_3 = new mod.goggleview.WaitFx$V(v0_2);
                    v9_3.setVisibility(4);
                    v3_2.addView(v9_3, new android.widget.FrameLayout$LayoutParams(-1, -1));
                    mod.goggleview.WaitFx.gv = v9_3;
                    android.animation.ObjectAnimator v4_1 = new android.view.View(v0_2);
                    v4_1.setBackground(mod.goggleview.WaitFx.crt(v0_2));
                    v3_2.addView(v4_1, new android.widget.FrameLayout$LayoutParams(-1, -1));
                    android.animation.ObjectAnimator v4_3 = mod.goggleview.WaitFeed.dp(v0_2, 140);
                    android.animation.ObjectAnimator v5_4 = new android.view.View(v0_2);
                    v5_4.setBackground(mod.goggleview.WaitFx.band(v0_2));
                    v3_2.addView(v5_4, new android.widget.FrameLayout$LayoutParams(-1, v4_3));
                    long v6_8 = v0_2.getResources().getDisplayMetrics();
                    long v6_11 = ((float) Math.max(v6_8.widthPixels, v6_8.heightPixels));
                    int v7_3 = new float[2];
                    v7_3[0] = ((float) (- v4_3));
                    v7_3[1] = v6_11;
                    android.animation.ObjectAnimator v4_6 = android.animation.ObjectAnimator.ofFloat(v5_4, "translationY", v7_3);
                    v4_6.setDuration(5000);
                    v4_6.setInterpolator(new android.view.animation.LinearInterpolator());
                    v4_6.setRepeatCount(-1);
                    v4_6.start();
                    long v6_18 = new float[2];
                    v6_18[0] = 1065353216;
                    v6_18[1] = 1064011039;
                    android.animation.ObjectAnimator v5_6 = android.animation.ObjectAnimator.ofFloat(v3_2, "alpha", v6_18);
                    v5_6.setDuration(140);
                    v5_6.setRepeatCount(-1);
                    v5_6.setRepeatMode(2);
                    v5_6.start();
                    v1_1.addView(v3_2, new android.widget.FrameLayout$LayoutParams(-1, -1));
                    mod.goggleview.WaitFx.fxv = v3_2;
                    mod.goggleview.WaitFx.roll = v4_6;
                    mod.goggleview.WaitFx.flick = v5_6;
                    android.view.View v9_1 = v0_2.findViewById(16908290);
                    if (v9_1 != null) {
                        mod.goggleview.WaitFx$G v10_1 = new mod.goggleview.WaitFx$G(v9_1);
                        mod.goggleview.WaitFx.gl = v10_1;
                        v9_1.postDelayed(v10_1, 400);
                    }
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    static void row(android.app.Activity p11, android.widget.LinearLayout p12)
    {
        try {
            if (mod.goggleview.WaitFeed.mode(p11) != 2) {
                int v2 = mod.goggleview.WaitFx.fx(p11);
                android.widget.LinearLayout v3_1 = new android.widget.LinearLayout(p11);
                v3_1.setOrientation(0);
                v3_1.setGravity(17);
                android.widget.Button v4 = mod.goggleview.WaitFx.mk(p11, "BLINK");
                android.widget.Button v5 = mod.goggleview.WaitFx.mk(p11, "RETRO");
                android.widget.LinearLayout$LayoutParams v6_0 = 0;
                if (v2 == 1) {
                    v6_0 = 1;
                }
                mod.goggleview.WaitFx.style(v4, v6_0);
                android.widget.LinearLayout$LayoutParams v6_1 = 0;
                if (v2 == 2) {
                    v6_1 = 1;
                }
                mod.goggleview.WaitFx.style(v5, v6_1);
                v4.setOnClickListener(new mod.goggleview.WaitFx$K(p11, 1, v4, v5));
                v5.setOnClickListener(new mod.goggleview.WaitFx$K(p11, 2, v4, v5));
                int v7_3 = mod.goggleview.WaitFeed.dp(p11, 6);
                int v8_1 = mod.goggleview.WaitFeed.dp(p11, 14);
                android.widget.LinearLayout$LayoutParams v6_7 = new android.widget.LinearLayout$LayoutParams(-2, mod.goggleview.WaitFeed.dp(p11, 40));
                v6_7.setMargins(v7_3, v8_1, v7_3, 0);
                v3_1.addView(v4, v6_7);
                android.widget.LinearLayout$LayoutParams v6_9 = new android.widget.LinearLayout$LayoutParams(-2, mod.goggleview.WaitFeed.dp(p11, 40));
                v6_9.setMargins(v7_3, v8_1, v7_3, 0);
                v3_1.addView(v5, v6_9);
                p12.addView(v3_1);
                return;
            } else {
                return;
            }
        } catch (Throwable) {
            return;
        }
    }

    static void style(android.widget.Button p8, boolean p9)
    {
        android.graphics.drawable.StateListDrawable v0_0;
        if (!p9) {
            v0_0 = -1;
        } else {
            v0_0 = -5018880;
        }
        int v2_6 = ((float) mod.goggleview.WaitFeed.dp(p8.getContext(), 5));
        int v3_0 = new android.graphics.drawable.GradientDrawable();
        v3_0.setColor(v0_0);
        v3_0.setCornerRadius(v2_6);
        int v4_1 = new android.graphics.drawable.GradientDrawable();
        v4_1.setColor(-5197648);
        v4_1.setCornerRadius(v2_6);
        android.graphics.drawable.StateListDrawable v0_2 = new android.graphics.drawable.StateListDrawable();
        int v1_1 = new int[1];
        v1_1[0] = 16842919;
        v0_2.addState(v1_1, v4_1);
        int v1_2 = new int[0];
        v0_2.addState(v1_2, v3_0);
        p8.setBackground(new android.graphics.drawable.InsetDrawable(v0_2, 0, 0, 0, mod.goggleview.WaitFeed.dp(p8.getContext(), 4)));
        android.content.Context v6_2 = p8.getContext();
        p8.setPadding(mod.goggleview.WaitFeed.dp(v6_2, 14), 0, mod.goggleview.WaitFeed.dp(v6_2, 14), mod.goggleview.WaitFeed.dp(v6_2, 4));
        p8.setTextColor(-16777216);
        return;
    }

    static void whiteOnPress(android.widget.TextView p5)
    {
        int[][] v0_1 = new int[][2];
        android.content.res.ColorStateList v2_4 = new int[1];
        v2_4[0] = 16842919;
        v0_1[0] = v2_4;
        android.content.res.ColorStateList v2_5 = new int[0];
        v0_1[1] = v2_5;
        int[] v1_1 = new int[2];
        v1_1[0] = -1;
        v1_1[1] = -16777216;
        p5.setTextColor(new android.content.res.ColorStateList(v0_1, v1_1));
        return;
    }
}
