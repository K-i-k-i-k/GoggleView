package mod.goggleview;
final class WaitFx$V extends android.view.View {
    int bh;
    android.graphics.Bitmap bmp;
    int bw;
    float dx;
    int ns;
    int ox;
    int oy;
    android.graphics.Paint pa;
    android.graphics.Paint pb;
    int[] sh;
    int[] so;
    int[] sy;

    WaitFx$V(android.content.Context p9)
    {
        super(p9);
        super.setWillNotDraw(0);
        android.graphics.Paint v1_2 = new int[4];
        super.sy = v1_2;
        android.graphics.Paint v1_3 = new int[4];
        super.sh = v1_3;
        android.graphics.Paint v1_4 = new int[4];
        super.so = v1_4;
        android.graphics.Paint v1_1 = new android.graphics.Paint();
        super.pa = v1_1;
        android.graphics.Paint v2_1 = new android.graphics.Paint();
        super.pb = v2_1;
        android.graphics.PorterDuffXfermode v3_1 = new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff$Mode.ADD);
        v1_1.setXfermode(v3_1);
        v2_1.setXfermode(v3_1);
        float[] v5_0 = new float[20];
        v5_0[0] = 1065353216;
        v5_0[12] = 1056964608;
        v5_0[18] = 1065353216;
        v1_1.setColorFilter(new android.graphics.ColorMatrixColorFilter(new android.graphics.ColorMatrix(v5_0)));
        float[] v5_1 = new float[20];
        v5_1[6] = 1065353216;
        v5_1[12] = 1056964608;
        v5_1[18] = 1065353216;
        v2_1.setColorFilter(new android.graphics.ColorMatrixColorFilter(new android.graphics.ColorMatrix(v5_1)));
        return;
    }

    static float rf()
    {
        return ((float) Math.random());
    }

    protected void onDraw(android.graphics.Canvas p15)
    {
        super.onDraw(p15);
        android.graphics.Bitmap v0 = this.bmp;
        if (v0 != null) {
            int v1 = this.ox;
            int v2 = this.oy;
            int v5 = (v1 + this.bw);
            float v6_6 = (v2 + this.bh);
            p15.save();
            p15.clipRect(v1, v2, v5, v6_6);
            p15.drawColor(-16777216);
            float v7_1 = this.dx;
            float v8_0 = ((float) v1);
            float v10 = ((float) v2);
            float v9 = (v8_0 - v7_1);
            float v8_1 = (v8_0 + v7_1);
            android.graphics.Paint v11 = this.pa;
            android.graphics.Paint v12 = this.pb;
            p15.drawBitmap(v0, v9, v10, v11);
            p15.drawBitmap(v0, v8_1, v10, v12);
            int v4_0 = this.ns;
            int v3_0 = 0;
            while (v3_0 < v4_0) {
                float v13_2 = (this.sy[v3_0] + v2);
                float v6_2 = (this.sh[v3_0] + v13_2);
                p15.save();
                p15.clipRect(v1, v13_2, v5, v6_2);
                p15.drawColor(-16777216);
                float v6_5 = ((float) this.so[v3_0]);
                p15.drawBitmap(v0, (v9 + v6_5), v10, v11);
                p15.drawBitmap(v0, (v8_1 + v6_5), v10, v12);
                p15.restore();
                v3_0++;
            }
            p15.restore();
            return;
        } else {
            return;
        }
    }

    void rnd()
    {
        this.dx = ((mod.goggleview.WaitFx$V.rf() * 1096810496) + 1090519040);
        int v0_3 = (((int) (mod.goggleview.WaitFx$V.rf() * 1077936128)) + 2);
        this.ns = v0_3;
        int v1_0 = 0;
        while (v1_0 < v0_3) {
            int v2_1 = (this.bh - 40);
            if (v2_1 <= 0) {
                v2_1 = 1;
            }
            this.sy[v1_0] = ((int) (mod.goggleview.WaitFx$V.rf() * ((float) v2_1)));
            this.sh[v1_0] = (((int) (mod.goggleview.WaitFx$V.rf() * 1112014848)) + 10);
            this.so[v1_0] = ((int) ((mod.goggleview.WaitFx$V.rf() - 1056964608) * 1120403456));
            v1_0++;
        }
        return;
    }

    boolean snap(android.view.View p7)
    {
        int v0_0 = p7.getWidth();
        int v1 = p7.getHeight();
        if ((v0_0 <= 0) || (v1 <= 0)) {
            return 0;
        } else {
            android.graphics.Bitmap v2 = this.bmp;
            if ((v2 == null) || ((v2.getWidth() != v0_0) || (v2.getHeight() != v1))) {
                v2 = android.graphics.Bitmap.createBitmap(v0_0, v1, android.graphics.Bitmap$Config.ARGB_8888);
                this.bmp = v2;
            }
            this.bw = v0_0;
            this.bh = v1;
            android.graphics.Canvas v3_4 = new android.graphics.Canvas(v2);
            v3_4.drawColor(-16777216);
            p7.draw(v3_4);
            int[] v4_2 = new int[2];
            p7.getLocationInWindow(v4_2);
            this.ox = v4_2[0];
            this.oy = v4_2[1];
            return 1;
        }
    }
}
