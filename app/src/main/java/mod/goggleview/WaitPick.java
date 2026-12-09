package mod.goggleview;
public class WaitPick extends android.app.Activity implements android.content.DialogInterface$OnCancelListener, android.content.DialogInterface$OnClickListener {
    static mod.goggleview.WaitPick cur;
    java.util.ArrayList acts;
    int kind;
    java.util.ArrayList lst;
    String type;

    public WaitPick()
    {
        return;
    }

    private void collect(String p11, android.content.pm.PackageManager p12, java.util.HashSet p13, java.util.ArrayList p14)
    {
        java.util.List v0_1 = new android.content.Intent(p11);
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType(this.type);
        java.util.List v0_2 = p12.queryIntentActivities(v0_1, 0);
        if (v0_2 != null) {
            int v1_0 = v0_2.size();
            int v2 = 0;
            while (v2 < v1_0) {
                android.content.pm.ResolveInfo v3_1 = ((android.content.pm.ResolveInfo) v0_2.get(v2));
                v2++;
                android.content.pm.ActivityInfo v4 = v3_1.activityInfo;
                if (v4 != null) {
                    CharSequence v5_1 = new StringBuilder();
                    v5_1.append(v4.packageName);
                    v5_1.append("/");
                    v5_1.append(v4.name);
                    if (p13.add(v5_1.toString())) {
                        CharSequence v5_5;
                        CharSequence v5_4 = v4.applicationInfo;
                        if (v5_4 == null) {
                            v5_5 = v3_1.loadLabel(p12);
                        } else {
                            v5_5 = v5_4.loadLabel(p12);
                        }
                        this.lst.add(v3_1);
                        this.acts.add(p11);
                        p14.add(v5_5);
                    }
                }
            }
        }
        return;
    }

    private boolean gallery()
    {
        try {
            android.net.Uri v2;
            int v0_0 = this.kind;
        } catch (int v0) {
            return 0;
        }
        if (v0_0 != 1) {
            v2 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
        } else {
            v2 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
        }
        android.content.Intent v3_0 = new android.content.Intent("android.intent.action.PICK", v2);
        v3_0.setPackage("com.android.gallery3d");
        this.startActivityForResult(v3_0, v0_0);
        return 1;
    }

    protected void onActivityResult(int p6, int p7, android.content.Intent p8)
    {
        super.onActivityResult(p6, p7, p8);
        if ((p7 == -1) && (p8 != null)) {
            android.net.Uri v0_1 = p8.getData();
            if (v0_1 != null) {
                android.content.Context v1 = this.getApplicationContext();
                android.widget.Toast.makeText(v1, "Loading...", 0).show();
                new Thread(new mod.goggleview.WaitFeed$R(1, v1, v0_1, p6)).start();
                return;
            }
        }
        this.finish();
        return;
    }

    public void onCancel(android.content.DialogInterface p1)
    {
        this.finish();
        return;
    }

    public void onClick(android.content.DialogInterface p7, int p8)
    {
        try {
            Throwable v0_3 = ((android.content.pm.ResolveInfo) this.lst.get(p8)).activityInfo;
            android.content.Intent v2_0 = new android.content.Intent(((String) this.acts.get(p8)));
            v2_0.addCategory("android.intent.category.OPENABLE");
            v2_0.setType(this.type);
            v2_0.setComponent(new android.content.ComponentName(v0_3.packageName, v0_3.name));
            this.startActivityForResult(v2_0, this.kind);
            return;
        } catch (Throwable v0) {
            this.finish();
            return;
        }
    }

    protected void onCreate(android.os.Bundle p11)
    {
        super.onCreate(p11);
        if (p11 == null) {
            mod.goggleview.WaitPick.cur = this;
            try {
                android.content.Intent v1_0;
                android.content.Intent v0_4 = this.getIntent().getIntExtra("kind", 1);
                this.kind = v0_4;
            } catch (android.content.Intent v0) {
                this.finish();
                return;
            }
            if (v0_4 != 1) {
                v1_0 = "video/*";
            } else {
                v1_0 = "image/*";
            }
            this.type = v1_0;
            if (!this.gallery()) {
                this.lst = new java.util.ArrayList();
                this.acts = new java.util.ArrayList();
                int v3_1 = new java.util.ArrayList();
                String v4_1 = new java.util.HashSet();
                int v5_0 = this.getPackageManager();
                this.collect("android.intent.action.GET_CONTENT", v5_0, v4_1, v3_1);
                this.collect("android.intent.action.OPEN_DOCUMENT", v5_0, v4_1, v3_1);
                android.content.Intent v0_2 = new android.content.Intent("android.intent.action.GET_CONTENT");
                v0_2.addCategory("android.intent.category.OPENABLE");
                v0_2.setType(this.type);
                java.util.ArrayList v2_1 = new java.util.ArrayList();
                String v4_3 = this.lst.size();
                int v5_1 = 0;
                while (v5_1 < v4_3) {
                    if (((String) this.acts.get(v5_1)).equals("android.intent.action.OPEN_DOCUMENT")) {
                        android.content.pm.ActivityInfo v6_9 = ((android.content.pm.ResolveInfo) this.lst.get(v5_1)).activityInfo;
                        android.content.Intent v1_12 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
                        v1_12.addCategory("android.intent.category.OPENABLE");
                        v1_12.setType(this.type);
                        v1_12.setComponent(new android.content.ComponentName(v6_9.packageName, v6_9.name));
                        v2_1.add(v1_12);
                    }
                    v5_1++;
                }
                android.content.Intent v1_9 = android.content.Intent.createChooser(v0_2, "Complete action using");
                int v3_2 = v2_1.size();
                if (v3_2 != 0) {
                    int v3_3 = new android.content.Intent[v3_2];
                    v1_9.putExtra("android.intent.extra.INITIAL_INTENTS", ((android.content.Intent[]) v2_1.toArray(v3_3)));
                }
                this.startActivityForResult(v1_9, this.kind);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }
}
