package mod.goggleview;
public final class Sb implements android.content.DialogInterface$OnDismissListener {
    private static int n;
    private final android.app.Activity a;

    Sb(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    public static void bold(android.app.AlertDialog p5)
    {
        mod.goggleview.Sb.round(p5);
        android.graphics.Typeface v0 = android.graphics.Typeface.DEFAULT_BOLD;
        android.content.res.Resources v1_2 = p5.getButton(-1);
        if (v1_2 != null) {
            v1_2.setTypeface(v0);
        }
        android.widget.TextView v2_1 = p5.getContext().getResources().getIdentifier("alertTitle", "id", "android");
        if (v2_1 != null) {
            android.widget.TextView v2_2 = p5.findViewById(v2_1);
            if ((v2_2 instanceof android.widget.TextView)) {
                ((android.widget.TextView) v2_2).setTypeface(v0);
            }
        }
        return;
    }

    public static void dlg(android.app.Activity p2, android.app.Dialog p3)
    {
        try {
            mod.goggleview.Sb.n = (mod.goggleview.Sb.n + 1);
            mod.goggleview.Sb.set(p2, 1);
            p3.setOnDismissListener(new mod.goggleview.Sb(p2));
            mod.goggleview.Sb.round(p3);
            android.view.Window v0_2 = p3.getWindow();
        } catch (Throwable) {
            return;
        }
        if (v0_2 == null) {
            return;
        } else {
            v0_2.clearFlags(1024);
            return;
        }
    }

    public static void round(android.app.Dialog p5)
    {
        try {
            android.view.View v0_0 = p5.getWindow();
        } catch (Throwable) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            android.view.View v0_1 = v0_0.getDecorView();
            android.graphics.drawable.GradientDrawable v1_0 = v0_1.getBackground();
            if ((v1_0 instanceof android.graphics.drawable.InsetDrawable)) {
                v1_0 = ((android.graphics.drawable.InsetDrawable) v1_0).getDrawable();
            }
            if (!(v1_0 instanceof android.graphics.drawable.GradientDrawable)) {
                return;
            } else {
                ((android.graphics.drawable.GradientDrawable) v1_0.mutate()).setCornerRadius((v0_1.getResources().getDisplayMetrics().density * 1096810496));
                v0_1.invalidate();
                return;
            }
        }
    }

    public static void set(android.app.Activity p2, boolean p3)
    {
        try {
            android.view.Window v0 = p2.getWindow();
        } catch (Throwable) {
            return;
        }
        if (p3) {
            v0.clearFlags(1024);
            return;
        } else {
            if (!mod.goggleview.GvMap.fsOn) {
                v0.addFlags(1024);
                return;
            } else {
                return;
            }
        }
    }

    public void onDismiss(android.content.DialogInterface p3)
    {
        android.app.Activity v0_1 = (mod.goggleview.Sb.n - 1);
        if (v0_1 < null) {
            v0_1 = 0;
        }
        mod.goggleview.Sb.n = v0_1;
        if (v0_1 <= null) {
            mod.goggleview.Sb.set(this.a, 0);
        }
        return;
    }
}
