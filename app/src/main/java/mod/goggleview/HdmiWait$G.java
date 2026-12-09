package mod.goggleview;
final class HdmiWait$G implements java.lang.Runnable {
    int n;
    final android.view.View t;

    HdmiWait$G(android.view.View p1)
    {
        this.t = p1;
        return;
    }

    public void run()
    {
        try {
            if (mod.goggleview.HdmiWait.gl == this) {
                mod.goggleview.WaitFx$V v0_1 = mod.goggleview.HdmiWait.gv;
                if (v0_1 != null) {
                    long v4_0;
                    int v1_1 = this.n;
                    if (v1_1 <= 0) {
                        if ((mod.goggleview.WaitFx$V.rf() >= 1050253722) || (!v0_1.snap(this.t))) {
                            v4_0 = (((long) (mod.goggleview.WaitFx$V.rf() * 1140457472)) + 150);
                        } else {
                            this.n = (((int) (mod.goggleview.WaitFx$V.rf() * 1077936128)) + 3);
                            v0_1.setVisibility(0);
                            v0_1.rnd();
                            v0_1.invalidate();
                            v4_0 = 50;
                        }
                    } else {
                        int v1_0 = (v1_1 - 1);
                        this.n = v1_0;
                        v0_1.rnd();
                        v0_1.invalidate();
                        if (v1_0 != 0) {
                            v4_0 = 50;
                        } else {
                            v0_1.setVisibility(4);
                        }
                    }
                    this.t.postDelayed(this, v4_0);
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (Throwable) {
            return;
        }
    }
}
