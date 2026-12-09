package mod.goggleview;
final class WaitDots implements java.lang.Runnable {
    private final android.widget.TextView a;
    private int b;

    public WaitDots(android.widget.TextView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.widget.TextView v0 = this.a;
        if (v0.getText().toString().startsWith("Waiting for Video Feed")) {
            long v1_1 = ((this.b + 1) & 3);
            this.b = v1_1;
            android.text.SpannableString v3_1 = new android.text.SpannableString("Waiting for Video Feed...");
            if (v1_1 < 3) {
                v3_1.setSpan(new android.text.style.ForegroundColorSpan(0), (v1_1 + 22), 25, 33);
            }
            v0.setText(v3_1);
        }
        v0.postDelayed(this, 400);
        return;
    }
}
