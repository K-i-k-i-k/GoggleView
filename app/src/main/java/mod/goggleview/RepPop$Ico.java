package mod.goggleview;
final class RepPop$Ico extends android.view.View {
    int mode;
    final android.graphics.Paint p;

    RepPop$Ico(android.app.Activity p3, int p4)
    {
        super(p3);
        super.p = new android.graphics.Paint(1);
        super.mode = p4;
        return;
    }

    protected void onDraw(android.graphics.Canvas p13)
    {
        float v7_1 = ((float) this.getWidth());
        float v8_0 = ((float) this.getHeight());
        if (this.mode != 3) {
            this.p.setStyle(android.graphics.Paint$Style.FILL);
            this.p.setColor(-1);
            int v6_0 = (Math.min(v7_1, v8_0) * 1050253722);
            float v7_0 = (v7_1 / 1073741824);
            float v8_1 = (v8_0 / 1073741824);
            if (this.mode != 0) {
                p13.drawRect((v7_0 - (v6_0 * 1063675494)), (v8_1 - v6_0), (v7_0 - (v6_0 * 1045220557)), (v8_1 + v6_0), this.p);
                p13.drawRect((v7_0 + (v6_0 * 1045220557)), (v8_1 - v6_0), (v7_0 + (v6_0 * 1063675494)), (v8_1 + v6_0), this.p);
            } else {
                int v0_12 = new android.graphics.Path();
                v0_12.moveTo((v7_0 - (v6_0 * 1060320051)), (v8_1 - v6_0));
                v0_12.lineTo(((1065353216 * v6_0) + v7_0), v8_1);
                v0_12.lineTo((v7_0 - (v6_0 * 1060320051)), (v8_1 + v6_0));
                v0_12.close();
                p13.drawPath(v0_12, this.p);
            }
        } else {
            this.p.setColor(-23296);
            this.p.setStyle(android.graphics.Paint$Style.STROKE);
            this.p.setStrokeCap(android.graphics.Paint$Cap.ROUND);
            this.p.setStrokeWidth(Math.max(1073741824, (1034147594 * v7_1)));
            float v9_1 = (v7_1 * 1043878380);
            float v10_1 = (v7_1 * 1046562734);
            int v6_1 = 1;
            while (v6_1 <= 3) {
                p13.drawLine((v7_1 - v9_1), ((v8_0 - v9_1) - (((float) v6_1) * v10_1)), ((v7_1 - v9_1) - (((float) v6_1) * v10_1)), (v8_0 - v9_1), this.p);
                v6_1++;
            }
        }
        return;
    }

    void setMode(int p2)
    {
        if (this.mode != p2) {
            this.mode = p2;
            this.invalidate();
        }
        return;
    }
}
