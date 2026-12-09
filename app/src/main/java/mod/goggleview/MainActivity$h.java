package mod.goggleview;
 class MainActivity$h implements android.view.SurfaceHolder$Callback {
    final synthetic a.a a;
    final synthetic mod.goggleview.MainActivity b;

    MainActivity$h(mod.goggleview.MainActivity p1, a.a p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void surfaceChanged(android.view.SurfaceHolder p1, int p2, int p3, int p4)
    {
        if (mod.goggleview.MainActivity.A(this.b) == this.a) {
            mod.goggleview.MainActivity.S(this.b);
            mod.goggleview.MainActivity.I(this.b, p1.getSurface());
            mod.goggleview.MainActivity.g0(this.b);
            return;
        } else {
            return;
        }
    }

    public void surfaceCreated(android.view.SurfaceHolder p3)
    {
        if (mod.goggleview.MainActivity.A(this.b) == this.a) {
            mod.goggleview.MainActivity.S(this.b);
            mod.goggleview.MainActivity.I(this.b, p3.getSurface());
            mod.goggleview.MainActivity.g0(this.b);
            return;
        } else {
            return;
        }
    }

    public void surfaceDestroyed(android.view.SurfaceHolder p3)
    {
        if (mod.goggleview.MainActivity.A(this.b) == this.a) {
            if (mod.goggleview.MainActivity.z(this.b) == p3.getSurface()) {
                mod.goggleview.MainActivity.S(this.b);
                mod.goggleview.MainActivity.I(this.b, 0);
            }
            mod.goggleview.MainActivity.g0(this.b);
            return;
        } else {
            return;
        }
    }
}
