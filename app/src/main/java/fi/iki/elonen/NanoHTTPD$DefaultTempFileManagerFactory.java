package fi.iki.elonen;
 class NanoHTTPD$DefaultTempFileManagerFactory implements fi.iki.elonen.NanoHTTPD$TempFileManagerFactory {
    final synthetic fi.iki.elonen.NanoHTTPD this$0;

    private NanoHTTPD$DefaultTempFileManagerFactory(fi.iki.elonen.NanoHTTPD p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic NanoHTTPD$DefaultTempFileManagerFactory(fi.iki.elonen.NanoHTTPD p1, fi.iki.elonen.NanoHTTPD$1 p2)
    {
        this(p1);
        return;
    }

    public fi.iki.elonen.NanoHTTPD$TempFileManager create()
    {
        return new fi.iki.elonen.NanoHTTPD$DefaultTempFileManager();
    }
}
