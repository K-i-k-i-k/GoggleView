package mod.goggleview;
public final class WaitFeed {
    static mod.goggleview.MainActivity act;
    static android.graphics.Bitmap bmp;
    static android.widget.FrameLayout ov;
    static int ovMode;
    static android.widget.TextView tv;

    static void applyScale(int p3)
    {
        mod.goggleview.HdmiWait.scale(p3);
        try {
            android.view.View v0_0 = mod.goggleview.WaitFeed.ov;
        } catch (Throwable) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            android.view.View v0_1 = v0_0.getChildAt(0);
            if (!(v0_1 instanceof android.widget.ImageView)) {
                return;
            } else {
                float v1_0 = (((float) p3) / 1120403456);
                v0_1.setScaleX(v1_0);
                v0_1.setScaleY(v1_0);
                return;
            }
        }
    }

    static void buildExtras(android.app.Activity p8, android.widget.LinearLayout p9, int p10, android.app.Dialog p11)
    {
        if (p10 != 0) {
            android.content.SharedPreferences vtmp1 = p8.getSharedPreferences("goggleview_prefs", 0);
            if (p10 == 1) {
                int v2_0 = vtmp1.getInt("wait_logo_pct", 100);
                if (v2_0 < 10) {
                    v2_0 = 10;
                }
                if (v2_0 > 100) {
                    v2_0 = 100;
                }
                android.widget.TextView v3_3 = new android.widget.TextView(p8);
                v3_3.setText(mod.goggleview.WaitFeed.sizeLabel(v2_0));
                mod.goggleview.WaitFeed.dp(p8, 8);
                int v5 = 0;
                android.widget.SeekBar v4_3 = new android.widget.SeekBar(p8);
                v4_3.setMax(90);
                v4_3.setProgress((v2_0 - 10));
                v4_3.setOnSeekBarChangeListener(new mod.goggleview.WaitFeed$S(p8, v3_3, p11, p9.getChildAt(0)));
                int v5_5 = android.content.res.ColorStateList.valueOf(-23552);
                v4_3.setProgressTintList(v5_5);
                v4_3.setThumbTintList(v5_5);
                int v6_3 = new android.widget.LinearLayout$LayoutParams(-1, -2);
                v6_3.topMargin = mod.goggleview.WaitFeed.dp(p8, 14);
                p9.addView(v4_3, v6_3);
                v3_3.setPadding(v4_3.getPaddingLeft(), mod.goggleview.WaitFeed.dp(p8, 4), 0, 0);
                p9.addView(v3_3);
            }
        }
        return;
    }

    static void clearMedia(android.content.Context p6)
    {
        try {
            java.io.File v0 = p6.getFilesDir();
            int v1_2 = new String[3];
            v1_2[0] = "wait_logo.png";
            v1_2[1] = "wait_video.mp4";
            v1_2[2] = "wait_video.tmp";
            int v2_1 = 0;
        } catch (Throwable) {
            return;
        }
        while (v2_1 < 3) {
            new java.io.File(v0, v1_2[v2_1]).delete();
            v2_1++;
        }
        mod.goggleview.WaitFeed.bmp = 0;
        return;
    }

    static int dp(android.content.Context p2, int p3)
    {
        return ((int) ((p2.getResources().getDisplayMetrics().density * ((float) p3)) + 1056964608));
    }

    static boolean importLogo(android.content.Context p12, android.net.Uri p13)
    {
        try {
            int v0_0 = p12.getContentResolver();
            android.graphics.BitmapFactory$Options v1_1 = new android.graphics.BitmapFactory$Options();
            v1_1.inJustDecodeBounds = 1;
            java.io.InputStream v3_1 = v0_0.openInputStream(p13);
            android.graphics.BitmapFactory.decodeStream(v3_1, 0, v1_1);
            v3_1.close();
            int v5_0 = v1_1.outWidth;
            java.io.FileOutputStream v6_0 = v1_1.outHeight;
        } catch (int v0) {
            return 0;
        }
        if ((v5_0 > 0) && (v6_0 > null)) {
            android.graphics.Bitmap$CompressFormat v7_0 = 1;
            while (((v5_0 / v7_0) > 3840) || ((v6_0 / v7_0) > 2160)) {
                v7_0 *= 2;
            }
            v1_1.inJustDecodeBounds = 0;
            v1_1.inSampleSize = v7_0;
            java.io.InputStream v3_0 = v0_0.openInputStream(p13);
            android.graphics.Bitmap v10 = android.graphics.BitmapFactory.decodeStream(v3_0, 0, v1_1);
            v3_0.close();
            if (v10 != null) {
                int v5_1 = v10.getWidth();
                java.io.FileOutputStream v6_1 = v10.getHeight();
                if ((v5_1 > 1920) || (v6_1 > 1080)) {
                    int v11_1;
                    int v9_3;
                    int v9_2 = (v5_1 * 1080);
                    int v11_0 = (v6_1 * 1920);
                    if (v9_2 <= v11_0) {
                        v9_3 = (v9_2 / v6_1);
                        v11_1 = 1080;
                    } else {
                        v9_3 = 1920;
                        v11_1 = (v11_0 / v5_1);
                    }
                    if (v9_3 <= 0) {
                        v9_3 = 1;
                    }
                    if (v11_1 <= 0) {
                        v11_1 = 1;
                    }
                    v10 = android.graphics.Bitmap.createScaledBitmap(v10, v9_3, v11_1, 1);
                }
                java.io.FileOutputStream v6_4 = new java.io.FileOutputStream(new java.io.File(p12.getFilesDir(), "wait_logo.png"));
                v10.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v6_4);
                v6_4.close();
                return 1;
            }
        }
        return 0;
    }

    static boolean importVideo(android.content.Context p9, android.net.Uri p10)
    {
        try {
            java.io.InputStream v1 = p9.getContentResolver().openInputStream(p10);
            java.io.File v2_1 = new java.io.File(p9.getFilesDir(), "wait_video.tmp");
            java.io.FileOutputStream v3_0 = new java.io.FileOutputStream(v2_1);
            byte[] v5 = new byte[16384];
        } catch (int v0) {
            return 0;
        }
        while(true) {
            int v4_1 = v1.read(v5);
            if (v4_1 < 0) {
                break;
            }
            v3_0.write(v5, 0, v4_1);
        }
        v3_0.close();
        v1.close();
        java.io.File v6_1 = new java.io.File(p9.getFilesDir(), "wait_video.mp4");
        v6_1.delete();
        return v2_1.renameTo(v6_1);
    }

    static android.widget.FrameLayout make(android.content.Context p7, int p8)
    {
        try {
            int v0_1 = new android.widget.FrameLayout(p7);
            v0_1.setBackgroundColor(-16777216);
            java.io.File v1_3 = new java.io.File;
            android.graphics.Bitmap v2_2 = p7.getFilesDir();
        } catch (int v0) {
            return 0;
        }
        if (p8 != 1) {
            java.io.File v1_0 = v1_3(v2_2, "wait_video.mp4");
            android.widget.ImageView v3_1 = new android.widget.VideoView(p7);
            v3_1.setZOrderMediaOverlay(1);
            v0_1.addView(v3_1, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
            float v4_4 = new mod.goggleview.WaitFeed$P();
            v3_1.setOnPreparedListener(v4_4);
            v3_1.setOnErrorListener(v4_4);
            v3_1.setVideoPath(v1_0.getAbsolutePath());
            v3_1.start();
            return v0_1;
        } else {
            java.io.File v1_2 = v1_3(v2_2, "wait_logo.png");
            android.graphics.Bitmap v2_0 = mod.goggleview.WaitFeed.bmp;
            if (v2_0 == null) {
                v2_0 = android.graphics.BitmapFactory.decodeFile(v1_2.getAbsolutePath());
                mod.goggleview.WaitFeed.bmp = v2_0;
            }
            if (v2_0 != null) {
                android.widget.ImageView v3_4 = new android.widget.ImageView(p7);
                v3_4.setImageBitmap(v2_0);
                v3_4.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
                v0_1.addView(v3_4, new android.widget.FrameLayout$LayoutParams(-1, -1));
                float v4_14 = (((float) Math.min(p7.getSharedPreferences("goggleview_prefs", 0).getInt("wait_logo_pct", 100), 100)) / 1120403456);
                v3_4.setScaleX(v4_14);
                v3_4.setScaleY(v4_14);
                return v0_1;
            } else {
                return 0;
            }
        }
    }

    static int mode(android.content.Context p5)
    {
        int v0_1 = p5.getSharedPreferences("goggleview_prefs", 0).getInt("wait_mode", 0);
        if (v0_1 != 0) {
            String v3;
            if (v0_1 != 1) {
                if (v0_1 == 2) {
                    v3 = "wait_video.mp4";
                    if (new java.io.File(p5.getFilesDir(), v3).exists()) {
                        return v0_1;
                    }
                }
            } else {
                v3 = "wait_logo.png";
            }
            v0_1 = 0;
        }
        return v0_1;
    }

    static String name(int p1)
    {
        if (p1 != 0) {
            if (p1 != 1) {
                return "Video";
            } else {
                return "Logo";
            }
        } else {
            return "Text";
        }
    }

    public static void pruneOnExit(android.content.Context p6)
    {
        try {
            int v0_2 = p6.getSharedPreferences("goggleview_prefs", 0).getInt("wait_mode", 0);
            java.io.File v1_1 = p6.getFilesDir();
            new java.io.File(v1_1, "wait_video.tmp").delete();
        } catch (Throwable) {
            return;
        }
        if (v0_2 != 1) {
            new java.io.File(v1_1, "wait_logo.png").delete();
        }
        if (v0_2 == 2) {
            return;
        } else {
            new java.io.File(v1_1, "wait_video.mp4").delete();
            return;
        }
    }

    static void refresh()
    {
        mod.goggleview.HdmiWait.refresh();
        android.widget.TextView v0_0 = mod.goggleview.WaitFeed.act;
        if (v0_0 == null) {
            android.widget.TextView v0_1 = mod.goggleview.WaitFeed.tv;
            if (v0_1 != null) {
                mod.goggleview.WaitFeed.sync(v0_1, v0_1.getVisibility());
            }
            return;
        } else {
            v0_0.wfRefresh();
            return;
        }
    }

    static void remove()
    {
        Throwable v0 = mod.goggleview.WaitFeed.ov;
        if (v0 != null) {
            mod.goggleview.WaitFeed.ov = 0;
            try {
                if (v0.getChildCount() > 0) {
                    android.widget.VideoView v2_4 = v0.getChildAt(0);
                    if ((v2_4 instanceof android.widget.VideoView)) {
                        ((android.widget.VideoView) v2_4).stopPlayback();
                    }
                }
            } catch (Throwable v0) {
                return;
            }
            android.view.ViewGroup v1_1 = v0.getParent();
            if ((v1_1 instanceof android.view.ViewGroup)) {
                ((android.view.ViewGroup) v1_1).removeView(v0);
            }
            return;
        } else {
            return;
        }
    }

    static void resume()
    {
        try {
            mod.goggleview.WaitFeed.remove();
            mod.goggleview.WaitFeed.refresh();
            return;
        } catch (Throwable v0) {
            return;
        }
    }

    static void set(android.content.Context p3, int p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p3.getSharedPreferences("goggleview_prefs", 0).edit();
        v0_2.putInt("wait_mode", p4);
        v0_2.apply();
        mod.goggleview.WaitFeed.bmp = 0;
        mod.goggleview.WaitFeed.remove();
        if (p4 == 0) {
            mod.goggleview.WaitFeed.clearMedia(p3);
        }
        mod.goggleview.WaitFeed.refresh();
        return;
    }

    public static void show(android.app.Activity p10)
    {
        try {
            if ((p10 instanceof mod.goggleview.MainActivity)) {
                mod.goggleview.WaitFeed.act = ((mod.goggleview.MainActivity) p10);
            }
        } catch (android.widget.LinearLayout v0) {
            return;
        }
        android.widget.LinearLayout v0_4 = new android.widget.LinearLayout(p10);
        v0_4.setOrientation(0);
        v0_4.setGravity(17);
        v0_4.setPadding(mod.goggleview.WaitFeed.dp(p10, 20), mod.goggleview.WaitFeed.dp(p10, 12), mod.goggleview.WaitFeed.dp(p10, 20), mod.goggleview.WaitFeed.dp(p10, 12));
        android.widget.LinearLayout v1_4 = new android.widget.LinearLayout(p10);
        v1_4.setOrientation(1);
        v1_4.setPadding(mod.goggleview.WaitFeed.dp(p10, 20), 0, mod.goggleview.WaitFeed.dp(p10, 20), 0);
        v1_4.addView(v0_4);
        v0_4.setPadding(0, 0, 0, 0);
        android.app.AlertDialog v3_1 = new android.app.AlertDialog$Builder(p10);
        v3_1.setTitle("Waiting Feed");
        v3_1.setView(v1_4);
        v3_1.setPositiveButton("Close", 0);
        android.app.AlertDialog v3_2 = v3_1.create();
        android.widget.Button v4_2 = mod.goggleview.WaitFeed.mode(p10);
        int v5_3 = 0;
        while (v5_3 < 3) {
            android.widget.Button v6_2 = new android.widget.Button(p10);
            v6_2.setText(mod.goggleview.WaitFeed.name(v5_3));
            if (v4_2 != v5_3) {
                mod.goggleview.WaitFx.box(v6_2, 0);
            } else {
                mod.goggleview.WaitFx.box(v6_2, 1);
                mod.goggleview.WaitFx.whiteOnPress(v6_2);
            }
            v6_2.setAllCaps(0);
            v6_2.setTypeface(0, 1);
            v6_2.setOnClickListener(new mod.goggleview.WaitFeed$C(p10, v3_2, v5_3));
            v0_4.addView(v6_2, new android.widget.LinearLayout$LayoutParams(0, -2, 1065353216));
            v5_3++;
        }
        mod.goggleview.WaitFeed.buildExtras(p10, v1_4, mod.goggleview.WaitFeed.mode(p10), v3_2);
        mod.goggleview.WaitFx.row(p10, v1_4);
        v3_2.show();
        mod.goggleview.Sb.dlg(p10, v3_2);
        mod.goggleview.WebRtcPanel.liftTitle(v3_2);
        mod.goggleview.Sb.bold(v3_2);
        v3_2.getButton(-1).setTextColor(-23552);
        return;
    }

    static String sizeLabel(int p2)
    {
        String v0_1 = new StringBuilder("Logo size: ");
        v0_1.append(p2);
        v0_1.append("%");
        return v0_1.toString();
    }

    public static void sync(android.widget.TextView p0, int p1)
    {
        mod.goggleview.WaitFeed.sync0(p0, p1);
        try {
            mod.goggleview.WaitFx.apply(p0, p1);
        } catch (Throwable) {
        }
        return;
    }

    static void sync0(android.widget.TextView p6, int p7)
    {
        try {
            mod.goggleview.WaitFeed.tv = p6;
            android.widget.FrameLayout v0_0 = p6.getParent();
        } catch (android.widget.FrameLayout v0) {
            return;
        }
        if (v0_0 != null) {
            if ((v0_0 instanceof android.widget.FrameLayout)) {
                android.widget.FrameLayout v0_3 = ((android.widget.FrameLayout) v0_0);
                android.content.Context v1_2 = p6.getContext();
                int v2_0 = mod.goggleview.WaitFeed.mode(v1_2);
                if ((p7 != 0) || (v2_0 == 0)) {
                    mod.goggleview.WaitFeed.remove();
                    return;
                } else {
                    android.widget.FrameLayout v3_0 = mod.goggleview.WaitFeed.ov;
                    if (v3_0 != null) {
                        if ((v3_0.getParent() != v0_3) || (mod.goggleview.WaitFeed.ovMode != v2_0)) {
                            mod.goggleview.WaitFeed.remove();
                        } else {
                            return;
                        }
                    }
                    android.widget.FrameLayout v3_1 = mod.goggleview.WaitFeed.make(v1_2, v2_0);
                    if (v3_1 != null) {
                        mod.goggleview.WaitFeed.ov = v3_1;
                        mod.goggleview.WaitFeed.ovMode = v2_0;
                        v0_3.addView(v3_1, (v0_3.indexOfChild(p6) + 1), new android.widget.FrameLayout$LayoutParams(-1, -1));
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        } else {
            p6.post(new mod.goggleview.WaitFeed$R(0, 0, 0, 0));
            return;
        }
    }

    public static String text(android.widget.TextView p2)
    {
        if (mod.goggleview.WaitFeed.mode(p2.getContext()) == 0) {
            return "Waiting for Video Feed...";
        } else {
            return "";
        }
    }
}
