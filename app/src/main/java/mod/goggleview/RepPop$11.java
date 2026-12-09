package mod.goggleview;
 class RepPop$11 implements android.view.View$OnTouchListener {
    final synthetic android.app.Activity val$a;
    final synthetic android.app.Dialog val$d;
    final synthetic mod.goggleview.RepPop$St val$s;
    final synthetic int val$slop;
    final synthetic Runnable val$toggle;
    final synthetic android.widget.FrameLayout val$vf;

    RepPop$11(android.app.Dialog p1, mod.goggleview.RepPop$St p2, int p3, android.app.Activity p4, android.widget.FrameLayout p5, Runnable p6)
    {
        this.val$d = p1;
        this.val$s = p2;
        this.val$slop = p3;
        this.val$a = p4;
        this.val$vf = p5;
        this.val$toggle = p6;
        return;
    }

    public boolean onTouch(android.view.View p10, android.view.MotionEvent p11)
    {
        int v0_0 = 0;
        mod.goggleview.RepPop$St v2_2 = this.val$d.getWindow();
        if (v2_2 != null) {
            int v3_1 = v2_2.getAttributes();
            switch (p11.getActionMasked()) {
                case 0:
                    this.val$s.dx = p11.getRawX();
                    this.val$s.dy = p11.getRawY();
                    this.val$s.sx = v3_1.x;
                    this.val$s.sy = v3_1.y;
                    this.val$s.moved = 0;
                    v0_0 = 1;
                    break;
                case 1:
                    if ((!this.val$s.moved) && (p10 == this.val$vf)) {
                        this.val$toggle.run();
                    }
                    v0_0 = 1;
                    break;
                case 2:
                    int v4_1 = (p11.getRawX() - this.val$s.dx);
                    int v5_3 = (p11.getRawY() - this.val$s.dy);
                    if ((this.val$s.moved) || ((Math.abs(v4_1) >= ((float) this.val$slop)) || (Math.abs(v5_3) >= ((float) this.val$slop)))) {
                        this.val$s.moved = 1;
                        float v6_10 = mod.goggleview.RepPop.access$400(this.val$a, 56);
                        v3_1.x = mod.goggleview.RepPop.access$600(((int) (v4_1 + ((float) this.val$s.sx))), (v6_10 - v3_1.width), (mod.goggleview.RepPop.access$500(this.val$a) - v6_10));
                        v3_1.y = mod.goggleview.RepPop.access$600(((int) (((float) this.val$s.sy) + v5_3)), 0, (mod.goggleview.RepPop.access$700(this.val$a) - mod.goggleview.RepPop.access$400(this.val$a, 32)));
                        v2_2.setAttributes(v3_1);
                        mod.goggleview.RepPop.access$802(v3_1.x);
                        mod.goggleview.RepPop.access$902(v3_1.y);
                        v0_0 = 1;
                    } else {
                        v0_0 = 1;
                    }
                    break;
                case 3:
                    v0_0 = 1;
                    break;
                default:
                    v0_0 = 1;
            }
        }
        return v0_0;
    }
}
