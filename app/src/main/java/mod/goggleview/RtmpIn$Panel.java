package mod.goggleview;
public final class RtmpIn$Panel {
    private final android.app.Activity ctx;
    private android.webkit.WebView wv;

    RtmpIn$Panel(android.app.Activity p1)
    {
        this.ctx = p1;
        return;
    }

    public void apply()
    {
        mod.goggleview.MainActivity v0_0 = this.ctx;
        mod.goggleview.RtmpTune.save(v0_0);
        android.util.Log.i("GvRtmp", "settings applied, restarting RTMP server");
        mod.goggleview.RtmpIn.stop();
        Thread.sleep(500);
        mod.goggleview.RtmpIn.access$200(v0_0, mod.goggleview.RtmpIn.uiOn);
        if ((v0_0 instanceof mod.goggleview.MainActivity)) {
            mod.goggleview.RtmpIn.start(((mod.goggleview.MainActivity) v0_0));
        }
        return;
    }

    public void bind(android.webkit.WebView p1)
    {
        this.wv = p1;
        return;
    }

    public int get(int p2)
    {
        return mod.goggleview.RtmpTune.get(p2);
    }

    public void reset()
    {
        mod.goggleview.RtmpTune.defaults();
        mod.goggleview.RtmpTune.save(this.ctx);
        android.util.Log.i("GvRtmp", "settings reset to default");
        if (mod.goggleview.RtmpIn.access$000()) {
            mod.goggleview.RtmpBoost.up(this.ctx);
        }
        return;
    }

    public void set(int p3, int p4)
    {
        mod.goggleview.RtmpTune.put(p3, p4);
        android.app.Activity v0 = this.ctx;
        mod.goggleview.RtmpTune.save(v0);
        if (p3 == 3) {
            if (p4 != 0) {
                if (mod.goggleview.RtmpIn.access$000()) {
                    mod.goggleview.RtmpBoost.up(v0);
                }
            } else {
                mod.goggleview.RtmpBoost.down();
            }
        }
        return;
    }

    public void size(int p3)
    {
        android.app.Activity v0_0 = this.wv;
        if (v0_0 != null) {
            this.ctx.runOnUiThread(new mod.goggleview.RtmpRz(v0_0, p3));
            return;
        } else {
            return;
        }
    }

    public String stat()
    {
        return mod.goggleview.RtmpTune.stat();
    }

    public String state()
    {
        String v0_5;
        String v1_1 = new StringBuilder();
        if (!mod.goggleview.RtmpIn.uiOn) {
            v0_5 = "0|";
        } else {
            v0_5 = "1|";
        }
        return v1_1.append(v0_5).append(mod.goggleview.RtmpIn.access$100()).append("|").append(mod.goggleview.RtmpIn.url()).toString();
    }

    public void toggle()
    {
        if (!mod.goggleview.RtmpIn.uiOn) {
            mod.goggleview.RtmpIn.uiOn = 1;
            mod.goggleview.RtmpIn.access$200(this.ctx, 1);
            if ((this.ctx instanceof mod.goggleview.MainActivity)) {
                mod.goggleview.RtmpIn.start(((mod.goggleview.MainActivity) this.ctx));
            }
        } else {
            mod.goggleview.RtmpIn.uiOn = 0;
            mod.goggleview.RtmpIn.access$200(this.ctx, 0);
            mod.goggleview.RtmpIn.stop();
        }
        return;
    }
}
