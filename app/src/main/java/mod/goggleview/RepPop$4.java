package mod.goggleview;
 class RepPop$4 implements java.lang.Runnable {
    final synthetic android.content.Context val$c;

    RepPop$4(android.content.Context p1)
    {
        this.val$c = p1;
        return;
    }

    private static void w(java.io.File p2, String p3)
    {
        try {
            mod.goggleview.RepPop.access$100(new java.io.File(p2, p3), 1);
        } catch (Throwable v0) {
        }
        return;
    }

    private static void x(android.content.Context p4)
    {
        try {
            mod.goggleview.RepPop.access$100(p4.getCodeCacheDir(), 0);
            Throwable v0_2 = p4.getDir("webview", 0);
            mod.goggleview.RepPop$4.w(v0_2, "GPUCache");
            mod.goggleview.RepPop$4.w(v0_2, "ShaderCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/GPUCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/Code Cache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/Cache");
            mod.goggleview.RepPop$4.w(v0_2, "GrShaderCache");
            mod.goggleview.RepPop$4.w(v0_2, "DawnCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/GrShaderCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/DawnCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/Service Worker/CacheStorage");
            mod.goggleview.RepPop$4.w(v0_2, "Default/Service Worker/ScriptCache");
            mod.goggleview.RepPop$4.w(v0_2, "Default/blob_storage");
        } catch (Throwable v0) {
        }
        return;
    }

    public void run()
    {
        try {
            mod.goggleview.RepPop.access$100(this.val$c.getCacheDir(), 0);
            try {
                android.content.Context v0_10 = this.val$c.getExternalCacheDir();
            } catch (android.content.Context v0) {
                try {
                    android.content.Context v0_3 = new java.io.File(new java.io.File(this.val$c.getFilesDir(), "gvrec"), "clip_tmp.mp4");
                } catch (android.content.Context v0) {
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_probe.log"));
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_session.log"));
                    mod.goggleview.RepPop$4.x(this.val$c);
                    System.runFinalization();
                    System.gc();
                    return;
                }
                if ((!v0_3.exists()) || ((System.currentTimeMillis() - v0_3.lastModified()) <= 60000)) {
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_probe.log"));
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_session.log"));
                    mod.goggleview.RepPop$4.x(this.val$c);
                    System.runFinalization();
                    System.gc();
                    return;
                } else {
                    v0_3.delete();
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_probe.log"));
                    mod.goggleview.RepPop.access$200(new java.io.File(this.val$c.getFilesDir(), "gv_session.log"));
                    mod.goggleview.RepPop$4.x(this.val$c);
                    System.runFinalization();
                    System.gc();
                    return;
                }
            }
            if (v0_10 == null) {
            } else {
                mod.goggleview.RepPop.access$100(v0_10, 0);
            }
        } catch (android.content.Context v0) {
        }
    }
}
