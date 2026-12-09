package a;
public final class a extends android.view.SurfaceView {
    private int a;
    private int b;

    public a(android.content.Context p1)
    {
        super(p1);
        super.a = 16;
        super.b = 9;
        return;
    }

    public a(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.a = 16;
        super.b = 9;
        return;
    }

    public void a(int p1, int p2)
    {
        if ((p1 > 0) && (p2 > 0)) {
            this.a = p1;
            this.b = p2;
            this.requestLayout();
        }
        return;
    }

    protected void onMeasure(int p4, int p5)
    {
        int v0 = android.view.View$MeasureSpec.getSize(p4);
        int v1 = android.view.View$MeasureSpec.getSize(p5);
        if ((v0 != 0) && (v1 != 0)) {
            int v4_1 = this.b;
            int v2_1 = this.a;
            int v5_2 = ((v0 * v4_1) / v2_1);
            if (v5_2 <= v1) {
                v1 = v5_2;
            } else {
                v0 = ((v2_1 * v1) / v4_1);
            }
            this.setMeasuredDimension(v0, v1);
            return;
        } else {
            super.onMeasure(p4, p5);
            return;
        }
    }
}
