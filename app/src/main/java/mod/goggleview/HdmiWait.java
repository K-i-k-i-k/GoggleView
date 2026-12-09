package mod.goggleview;
public final class HdmiWait {
    static android.animation.ObjectAnimator anim;
    static android.view.View cover;
    static android.animation.ObjectAnimator flick;
    static mod.goggleview.HdmiWait$G gl;
    static mod.goggleview.WaitFx$V gv;
    static boolean hidden;
    static android.animation.ObjectAnimator roll;

    static void blink(android.view.View p4)
    {
        android.animation.ObjectAnimator v0_0 = mod.goggleview.HdmiWait.anim;
        if (v0_0 != null) {
            v0_0.cancel();
        }
        int v1_3 = new float[2];
        v1_3 = {1065353216, 1041865114};
        android.animation.ObjectAnimator v0_2 = android.animation.ObjectAnimator.ofFloat(p4, "alpha", v1_3);
        v0_2.setDuration(3500);
        v0_2.setRepeatCount(-1);
        v0_2.setRepeatMode(2);
        v0_2.start();
        mod.goggleview.HdmiWait.anim = v0_2;
        return;
    }

    static android.widget.FrameLayout build(android.content.Context p4)
    {
        try {
            int v0_0 = mod.goggleview.WaitFeed.mode(p4);
            android.widget.FrameLayout v1 = 0;
        } catch (int v0) {
            return 0;
        }
        if (v0_0 != 0) {
            v1 = mod.goggleview.WaitFeed.make(p4, v0_0);
        }
        if (v1 == null) {
            v1 = mod.goggleview.HdmiWait.textFrame(p4);
        }
        if ((mod.goggleview.WaitFx.fx(p4) == 1) && (v0_0 != 2)) {
            android.view.View v2_3 = v1.getChildAt(0);
            if (v2_3 != null) {
                mod.goggleview.HdmiWait.blink(v2_3);
            }
        }
        return v1;
    }

    static void fxOff(android.view.ViewGroup p3)
    {
        try {
            android.view.View v0_0 = mod.goggleview.HdmiWait.gl;
        } catch (Throwable) {
            return;
        }
        if (v0_0 != null) {
            mod.goggleview.HdmiWait.gl = 0;
            android.view.View v1_1 = v0_0.t;
            v1_1.removeCallbacks(v0_0);
            v1_1.setTranslationX(0);
        }
        mod.goggleview.HdmiWait.gv = 0;
        android.view.View v0_1 = mod.goggleview.HdmiWait.roll;
        if (v0_1 != null) {
            v0_1.cancel();
            mod.goggleview.HdmiWait.roll = 0;
        }
        android.view.View v0_3 = mod.goggleview.HdmiWait.flick;
        if (v0_3 != null) {
            v0_3.cancel();
            mod.goggleview.HdmiWait.flick = 0;
        }
        android.view.View v0_6 = p3.findViewWithTag("gv_hdmi_fx");
        if (v0_6 == null) {
            return;
        } else {
            p3.removeView(v0_6);
            return;
        }
    }

    static void fxOn(android.view.ViewGroup p9, android.view.View p10)
    {
        try {
            android.content.Context v0 = p10.getContext();
        } catch (Throwable) {
            return;
        }
        if ((mod.goggleview.WaitFx.fx(v0) != 2) || (mod.goggleview.WaitFeed.mode(v0) == 2)) {
            return;
        } else {
            android.widget.FrameLayout v1_0 = new android.widget.FrameLayout(v0);
            v1_0.setTag("gv_hdmi_fx");
            mod.goggleview.HdmiWait$G v2_2 = new mod.goggleview.WaitFx$V(v0);
            v2_2.setVisibility(4);
            v1_0.addView(v2_2, new android.widget.FrameLayout$LayoutParams(-1, -1));
            mod.goggleview.HdmiWait.gv = v2_2;
            mod.goggleview.HdmiWait$G v2_4 = new android.view.View(v0);
            v2_4.setBackground(mod.goggleview.WaitFx.crt(v0));
            v1_0.addView(v2_4, new android.widget.FrameLayout$LayoutParams(-1, -1));
            int v5_1 = mod.goggleview.WaitFeed.dp(v0, 140);
            mod.goggleview.HdmiWait$G v2_6 = new android.view.View(v0);
            v2_6.setBackground(mod.goggleview.WaitFx.band(v0));
            v1_0.addView(v2_6, new android.widget.FrameLayout$LayoutParams(-1, v5_1));
            float v6_1 = v0.getResources().getDisplayMetrics();
            float v6_4 = ((float) Math.max(v6_1.widthPixels, v6_1.heightPixels));
            float[] v7_2 = new float[2];
            v7_2[0] = ((float) (- v5_1));
            v7_2[1] = v6_4;
            mod.goggleview.HdmiWait$G v2_8 = android.animation.ObjectAnimator.ofFloat(v2_6, "translationY", v7_2);
            v2_8.setDuration(5000);
            v2_8.setInterpolator(new android.view.animation.LinearInterpolator());
            v2_8.setRepeatCount(-1);
            v2_8.start();
            mod.goggleview.HdmiWait.roll = v2_8;
            long v3_17 = new float[2];
            v3_17 = {1065353216, 1064011039};
            mod.goggleview.HdmiWait$G v2_9 = android.animation.ObjectAnimator.ofFloat(v1_0, "alpha", v3_17);
            v2_9.setDuration(140);
            v2_9.setRepeatCount(-1);
            v2_9.setRepeatMode(2);
            v2_9.start();
            mod.goggleview.HdmiWait.flick = v2_9;
            p9.addView(v1_0, (p9.indexOfChild(p10) + 1), new android.widget.FrameLayout$LayoutParams(-1, -1));
            mod.goggleview.HdmiWait$G v2_11 = new mod.goggleview.HdmiWait$G(p10);
            mod.goggleview.HdmiWait.gl = v2_11;
            p10.postDelayed(v2_11, 400);
            return;
        }
    }

    static void refresh()
    {
        try {
            android.view.View v0 = mod.goggleview.HdmiWait.cover;
        } catch (Throwable) {
            return;
        }
        if ((v0 == null) || ((!v0.isAttachedToWindow()) || (mod.goggleview.HdmiWait.hidden))) {
            return;
        } else {
            mod.goggleview.HdmiWait.sync(v0, 1);
            mod.goggleview.HdmiWait.sync(v0, 0);
            return;
        }
    }

    static void scale(int p4)
    {
        try {
            android.widget.FrameLayout v0_0 = mod.goggleview.HdmiWait.cover;
        } catch (Throwable) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            android.widget.FrameLayout v0_1 = v0_0.getParent();
            if (!(v0_1 instanceof android.widget.FrameLayout)) {
                return;
            } else {
                android.view.View v1_4 = ((android.widget.FrameLayout) v0_1).findViewWithTag("gv_hdmi_wait");
                if (!(v1_4 instanceof android.view.ViewGroup)) {
                    return;
                } else {
                    android.view.View v1_1 = ((android.view.ViewGroup) v1_4).getChildAt(0);
                    if (!(v1_1 instanceof android.widget.ImageView)) {
                        return;
                    } else {
                        float v2_4 = (((float) p4) / 1120403456);
                        v1_1.setScaleX(v2_4);
                        v1_1.setScaleY(v2_4);
                        return;
                    }
                }
            }
        }
    }

    static void stop(android.view.View p2)
    {
        try {
            android.widget.VideoView v0_0 = mod.goggleview.HdmiWait.anim;
        } catch (Throwable) {
            return;
        }
        if (v0_0 != null) {
            v0_0.cancel();
            mod.goggleview.HdmiWait.anim = 0;
        }
        if (!(p2 instanceof android.view.ViewGroup)) {
            return;
        } else {
            android.widget.VideoView v0_1 = ((android.view.ViewGroup) p2).getChildAt(0);
            if (!(v0_1 instanceof android.widget.VideoView)) {
                return;
            } else {
                ((android.widget.VideoView) v0_1).stopPlayback();
                return;
            }
        }
    }

    static void sync(android.view.View p5, boolean p6)
    {
        mod.goggleview.HdmiWait.cover = p5;
        mod.goggleview.HdmiWait.hidden = p6;
        try {
            android.widget.FrameLayout v0_0 = p5.getParent();
        } catch (Throwable) {
            return;
        }
        if (!(v0_0 instanceof android.widget.FrameLayout)) {
            return;
        } else {
            android.widget.FrameLayout v0_1 = ((android.widget.FrameLayout) v0_0);
            android.widget.FrameLayout v1_4 = v0_1.findViewWithTag("gv_hdmi_wait");
            if (!p6) {
                if (v1_4 != null) {
                    return;
                } else {
                    mod.goggleview.HdmiWait.fxOff(v0_1);
                    android.widget.FrameLayout v1_1 = mod.goggleview.HdmiWait.build(p5.getContext());
                    if (v1_1 == null) {
                        return;
                    } else {
                        v1_1.setTag("gv_hdmi_wait");
                        v0_1.addView(v1_1, (v0_1.indexOfChild(p5) + 1), new android.widget.FrameLayout$LayoutParams(-1, -1));
                        mod.goggleview.HdmiWait.fxOn(v0_1, v1_1);
                        return;
                    }
                }
            } else {
                mod.goggleview.HdmiWait.fxOff(v0_1);
                if (v1_4 == null) {
                    return;
                } else {
                    mod.goggleview.HdmiWait.stop(v1_4);
                    v0_1.removeView(v1_4);
                    return;
                }
            }
        }
    }

    static android.widget.FrameLayout textFrame(android.content.Context p6)
    {
        android.widget.FrameLayout v0_1 = new android.widget.FrameLayout(p6);
        v0_1.setBackgroundColor(-16777216);
        android.widget.TextView v1_2 = new android.widget.TextView(p6);
        v1_2.setTextColor(-23552);
        android.widget.FrameLayout$LayoutParams v2_0 = p6.getResources().getDisplayMetrics();
        v1_2.setTextSize(0, (((float) Math.min(v2_0.widthPixels, v2_0.heightPixels)) * 1032805417));
        v1_2.setTypeface(android.graphics.Typeface.DEFAULT, 1);
        v1_2.setGravity(17);
        v1_2.setText("Waiting for Video Feed...");
        v1_2.postDelayed(new mod.goggleview.HdmiWait$D(v1_2), 400);
        v0_1.addView(v1_2, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
        return v0_1;
    }
}
