package mod.goggleview;
 class g$d$a implements android.view.SurfaceHolder$Callback {
    final synthetic mod.goggleview.g$d a;

    g$d$a(mod.goggleview.g$d p1)
    {
        this.a = p1;
        return;
    }

    public void surfaceChanged(android.view.SurfaceHolder p1, int p2, int p3, int p4)
    {
        mod.goggleview.g$d.b(this.a).a(this.a, p1.getSurface(), mod.goggleview.g$d.a(this.a));
        return;
    }

    public void surfaceCreated(android.view.SurfaceHolder p4)
    {
        mod.goggleview.g$d.b(this.a).a(this.a, p4.getSurface(), mod.goggleview.g$d.a(this.a));
        return;
    }

    public void surfaceDestroyed(android.view.SurfaceHolder p3)
    {
        mod.goggleview.g$d v0 = this.a;
        mod.goggleview.g$d.b(this.a).b(v0, mod.goggleview.g$d.a(v0));
        return;
    }
}
