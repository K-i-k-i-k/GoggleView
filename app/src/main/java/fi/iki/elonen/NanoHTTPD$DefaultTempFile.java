package fi.iki.elonen;
public class NanoHTTPD$DefaultTempFile implements fi.iki.elonen.NanoHTTPD$TempFile {
    private final java.io.File file;
    private final java.io.OutputStream fstream;

    public NanoHTTPD$DefaultTempFile(java.io.File p3)
    {
        java.io.File v3_1 = java.io.File.createTempFile("NanoHTTPD-", "", p3);
        this.file = v3_1;
        this.fstream = new java.io.FileOutputStream(v3_1);
        return;
    }

    public void delete()
    {
        fi.iki.elonen.NanoHTTPD.access$000(this.fstream);
        if (!this.file.delete()) {
            throw new Exception(new StringBuilder("could not delete temporary file: ").append(this.file.getAbsolutePath()).toString());
        } else {
            return;
        }
    }

    public String getName()
    {
        return this.file.getAbsolutePath();
    }

    public java.io.OutputStream open()
    {
        return this.fstream;
    }
}
