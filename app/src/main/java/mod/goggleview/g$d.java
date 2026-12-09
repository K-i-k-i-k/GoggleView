package mod.goggleview;
final class g$d extends android.app.Presentation {
    private final mod.goggleview.g$d$b a;
    private final String b;
    private a.a c;
    private int d;
    private int e;
    private android.view.View f;
    private boolean g;

    g$d(android.content.Context p1, android.view.Display p2, mod.goggleview.g$d$b p3)
    {
        super(p1, p2);
        super.d = 16;
        super.e = 9;
        super.a = p3;
        super.b = p2.getName();
        return;
    }

    static bridge synthetic String a(mod.goggleview.g$d p0)
    {
        return p0.b;
    }

    static bridge synthetic mod.goggleview.g$d$b b(mod.goggleview.g$d p0)
    {
        return p0.a;
    }

    void c(boolean p2)
    {
        this.g = p2;
        android.view.View v0 = this.f;
        if (v0 != null) {
            int v2_1;
            mod.goggleview.HdmiWait.sync(v0, p2);
            if (p2 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = 8;
            }
            v0.setVisibility(v2_1);
        }
        return;
    }

    void d(int p2, int p3)
    {
        if ((p2 > 0) && (p3 > 0)) {
            this.d = p2;
            this.e = p3;
            a.a v0 = this.c;
            if (v0 != null) {
                v0.a(p2, p3);
            }
        }
        return;
    }

    protected void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        android.widget.FrameLayout v6_2 = this.getWindow();
        if (v6_2 != null) {
            v6_2.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(-16777216));
        }
        boolean v1_9;
        android.widget.FrameLayout v6_1 = new android.widget.FrameLayout(this.getContext());
        v6_1.setBackgroundColor(-16777216);
        boolean v1_2 = new a.a(this.getContext());
        this.c = v1_2;
        v1_2.a(this.d, this.e);
        this.c.getHolder().addCallback(new mod.goggleview.g$d$a(this));
        v6_1.addView(this.c, new android.widget.FrameLayout$LayoutParams(-1, -1, 17));
        boolean v1_7 = new android.view.View(this.getContext());
        this.f = v1_7;
        v1_7.setBackgroundColor(-16777216);
        if (!this.g) {
            v1_9 = 0;
        } else {
            v1_9 = 8;
        }
        this.f.setVisibility(v1_9);
        v6_1.addView(this.f, new android.widget.FrameLayout$LayoutParams(-1, -1));
        this.setContentView(v6_1);
        mod.goggleview.HdmiWait.sync(this.f, this.g);
        return;
    }
}
