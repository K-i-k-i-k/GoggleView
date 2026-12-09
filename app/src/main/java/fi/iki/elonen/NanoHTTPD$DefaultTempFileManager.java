package fi.iki.elonen;
public class NanoHTTPD$DefaultTempFileManager implements fi.iki.elonen.NanoHTTPD$TempFileManager {
    private final java.util.List tempFiles;
    private final java.io.File tmpdir;

    public NanoHTTPD$DefaultTempFileManager()
    {
        java.util.ArrayList v0_3 = new java.io.File(System.getProperty("java.io.tmpdir"));
        this.tmpdir = v0_3;
        if (!v0_3.exists()) {
            v0_3.mkdirs();
        }
        this.tempFiles = new java.util.ArrayList();
        return;
    }

    public void clear()
    {
        java.util.List v0_1 = this.tempFiles.iterator();
        while (v0_1.hasNext()) {
            try {
                ((fi.iki.elonen.NanoHTTPD$TempFile) v0_1.next()).delete();
            } catch (Exception v1_2) {
                fi.iki.elonen.NanoHTTPD.access$200().log(java.util.logging.Level.WARNING, "could not delete file ", v1_2);
            }
        }
        this.tempFiles.clear();
        return;
    }

    public fi.iki.elonen.NanoHTTPD$TempFile createTempFile(String p2)
    {
        fi.iki.elonen.NanoHTTPD$DefaultTempFile v2_1 = new fi.iki.elonen.NanoHTTPD$DefaultTempFile(this.tmpdir);
        this.tempFiles.add(v2_1);
        return v2_1;
    }
}
