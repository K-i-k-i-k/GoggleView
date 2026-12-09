package mod.goggleview;
public final synthetic class o implements mod.goggleview.MainActivity$i {
    public final synthetic mod.goggleview.MainActivity a;
    public final synthetic android.hardware.usb.UsbDevice b;

    public synthetic o(mod.goggleview.MainActivity p1, android.hardware.usb.UsbDevice p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(android.app.PendingIntent p3)
    {
        mod.goggleview.MainActivity.i(this.a, this.b, p3);
        return;
    }
}
