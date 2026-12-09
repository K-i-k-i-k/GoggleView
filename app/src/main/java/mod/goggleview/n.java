package mod.goggleview;
public final synthetic class n implements mod.goggleview.MainActivity$i {
    public final synthetic mod.goggleview.MainActivity a;
    public final synthetic android.hardware.usb.UsbAccessory b;

    public synthetic n(mod.goggleview.MainActivity p1, android.hardware.usb.UsbAccessory p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(android.app.PendingIntent p3)
    {
        mod.goggleview.MainActivity.e(this.a, this.b, p3);
        return;
    }
}
