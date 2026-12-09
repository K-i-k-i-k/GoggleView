package mod.goggleview;
final class RblDl$Ico extends android.view.View {
    private final android.graphics.Path arrow;
    private final android.graphics.Paint p;
    private final android.graphics.RectF r;

    RblDl$Ico(android.content.Context p8)
    {
        super(p8);
        super.p = new android.graphics.Paint(1);
        super.arrow = new android.graphics.Path();
        super.r = new android.graphics.RectF();
        super.arrow.moveTo(1094713344, 1084227584);
        super.arrow.lineTo(1094713344, 1065353216);
        super.arrow.lineTo(1088421888, 1086324736);
        super.arrow.lineTo(1094713344, 1093664768);
        super.arrow.lineTo(1094713344, 1088421888);
        super.arrow.cubicTo(1098184131, 1088421888, 1099956224, 1092291133, 1099956224, 1095761920);
        super.arrow.cubicTo(1099956224, 1099070177, 1098184131, 1100480512, 1094713344, 1100480512);
        super.arrow.cubicTo(1091242557, 1100480512, 1086324736, 1099070177, 1086324736, 1095761920);
        super.arrow.lineTo(1082130432, 1095761920);
        super.arrow.cubicTo(1082130432, 1099652137, 1089638236, 1101529088, 1094713344, 1101529088);
        super.arrow.cubicTo(1099127849, 1101529088, 1101004800, 1099652137, 1101004800, 1095761920);
        super.arrow.cubicTo(1101004800, 1091127214, 1099127849, 1084227584, 1094713344, 1084227584);
        super.arrow.close();
        return;
    }

    protected void onDraw(android.graphics.Canvas p13)
    {
        p13.scale((((float) Math.min(this.getWidth(), this.getHeight())) / 1103101952), (((float) Math.min(this.getWidth(), this.getHeight())) / 1103101952));
        this.p.setColor(-1);
        this.p.setStyle(android.graphics.Paint$Style.STROKE);
        this.p.setStrokeWidth(1070386381);
        this.r.set(1075838976, 1083179008, 1101791232, 1100742656);
        p13.drawRoundRect(this.r, 1073741824, 1073741824, this.p);
        this.p.setStrokeWidth(1065353216);
        p13.drawLine(1086324736, 1083808154, 1086324736, 1100585370, this.p);
        p13.drawLine(1099956224, 1083808154, 1099956224, 1100585370, this.p);
        this.p.setStyle(android.graphics.Paint$Style.FILL);
        android.graphics.Paint v1_3 = new float[4];
        v1_3 = {1086744166, 1092196762, 1095761920, 1099117363};
        int v9 = v1_3.length;
        android.graphics.Path v0_13 = 0;
        while (v0_13 < v9) {
            float v5_3 = v1_3[v0_13];
            p13.drawRect(1080452710, v5_3, 1084227584, (v5_3 + 1070386381), this.p);
            p13.drawRect(1100480512, v5_3, 1101214515, (v5_3 + 1070386381), this.p);
            v0_13++;
        }
        p13.save();
        p13.translate(1083808154, 1085066445);
        p13.scale(1058642330, 1058642330);
        p13.drawPath(this.arrow, this.p);
        p13.restore();
        return;
    }
}
