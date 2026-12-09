package mod.goggleview;
 class MainActivity$b extends android.content.BroadcastReceiver {
    final synthetic mod.goggleview.MainActivity a;

    MainActivity$b(mod.goggleview.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if ((!mod.goggleview.MainActivity.t(this.a)) && (p5 != null)) {
            mod.goggleview.MainActivity v4_9 = p5.getAction();
            if (!"mod.goggleview.USB_PERMISSION".equals(v4_9)) {
                if (!"android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(v4_9)) {
                    if (!"android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(v4_9)) {
                        if (!"android.hardware.usb.action.USB_DEVICE_DETACHED".equals(v4_9)) {
                            if ("android.hardware.usb.action.USB_ACCESSORY_DETACHED".equals(v4_9)) {
                                mod.goggleview.MainActivity v4_3 = this.a;
                                mod.goggleview.MainActivity.M(v4_3, mod.goggleview.MainActivity.U(v4_3, p5));
                            }
                        } else {
                            mod.goggleview.MainActivity v4_4 = this.a;
                            mod.goggleview.MainActivity.N(v4_4, mod.goggleview.MainActivity.V(v4_4, p5));
                            return;
                        }
                    } else {
                        mod.goggleview.MainActivity v4_6 = mod.goggleview.MainActivity.U(this.a, p5);
                        if (mod.goggleview.k.n(v4_6)) {
                            mod.goggleview.MainActivity.H(this.a, 0);
                            mod.goggleview.MainActivity.Y(this.a, v4_6);
                            return;
                        }
                    }
                } else {
                    mod.goggleview.MainActivity v4_8 = mod.goggleview.MainActivity.V(this.a, p5);
                    if ((mod.goggleview.k.p(v4_8)) && (mod.goggleview.k.j(v4_8))) {
                        mod.goggleview.MainActivity.H(this.a, 0);
                        mod.goggleview.MainActivity.Z(this.a, v4_8);
                        return;
                    }
                }
            } else {
                mod.goggleview.MainActivity.O(this.a, p5);
                return;
            }
        }
        return;
    }
}
