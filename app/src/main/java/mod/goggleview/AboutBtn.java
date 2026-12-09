package mod.goggleview;
public final class AboutBtn implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final int b;
    public android.app.Dialog c;

    public AboutBtn(android.app.Activity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.app.Activity v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        return;
    }
}
