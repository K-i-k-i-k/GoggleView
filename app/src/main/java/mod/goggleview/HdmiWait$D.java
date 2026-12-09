package mod.goggleview;
final class HdmiWait$D implements java.lang.Runnable {
    int n;
    final android.widget.TextView t;

    HdmiWait$D(android.widget.TextView p1)
    {
        this.t = p1;
        return;
    }

    public void run()
    {
        android.widget.TextView v0 = this.t;
        if (v0.isAttachedToWindow()) {
            int v1_4 = ((this.n + 1) & 3);
            this.n = v1_4;
            android.text.SpannableString v2_0 = new android.text.SpannableString("Waiting for Video Feed...");
            if (v1_4 < 3) {
                v2_0.setSpan(new android.text.style.ForegroundColorSpan(0), (v1_4 + 22), 25, 33);
            }
            v0.setText(v2_0);
            v0.postDelayed(this, 400);
        }
        return;
    }
}
