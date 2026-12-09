package mod.goggleview;
 class RepPop$12 implements android.view.View$OnTouchListener {
    final synthetic android.app.Activity val$a;
    final synthetic android.app.Dialog val$d;
    final synthetic mod.goggleview.RepPop$St val$s;

    RepPop$12(android.app.Dialog p1, mod.goggleview.RepPop$St p2, android.app.Activity p3)
    {
        this.val$d = p1;
        this.val$s = p2;
        this.val$a = p3;
        return;
    }

    public boolean onTouch(android.view.View p10, android.view.MotionEvent p11)
    {
        int v0 = 1;
        int v1_1 = this.val$d.getWindow();
        if (v1_1 != 0) {
            int v2_0 = v1_1.getAttributes();
            switch (p11.getActionMasked()) {
                case 0:
                    this.val$s.dx = p11.getRawX();
                    this.val$s.dy = p11.getRawY();
                    this.val$s.sw0 = v2_0.width;
                    this.val$s.sh0 = v2_0.height;
                    break;
                case 1:
                default:
                    break;
                case 2:
                    int v3_1 = mod.goggleview.RepPop.access$400(this.val$a, 230);
                    int v4_2 = mod.goggleview.RepPop.access$400(this.val$a, 150);
                    int v6_6 = ((int) (((float) this.val$s.sh0) + (p11.getRawY() - this.val$s.dy)));
                    v2_0.width = mod.goggleview.RepPop.access$600(((int) (((float) this.val$s.sw0) + (p11.getRawX() - this.val$s.dx))), v3_1, Math.max(v3_1, (mod.goggleview.RepPop.access$500(this.val$a) - v2_0.x)));
                    v2_0.height = mod.goggleview.RepPop.access$600(v6_6, v4_2, Math.max(v4_2, (mod.goggleview.RepPop.access$700(this.val$a) - v2_0.y)));
                    v1_1.setAttributes(v2_0);
                    mod.goggleview.RepPop.access$1002(v2_0.width);
                    mod.goggleview.RepPop.access$1102(v2_0.height);
                    break;
            }
        } else {
            v0 = 0;
        }
        return v0;
    }
}
