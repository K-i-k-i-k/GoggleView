package fi.iki.elonen;
public final class NanoHTTPD$ResponseException extends java.lang.Exception {
    private static final long serialVersionUID = 6569838532917408380;
    private final fi.iki.elonen.NanoHTTPD$Response$Status status;

    public NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status p1, String p2)
    {
        super(p2);
        super.status = p1;
        return;
    }

    public NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status p1, String p2, Exception p3)
    {
        super(p2, p3);
        super.status = p1;
        return;
    }

    public fi.iki.elonen.NanoHTTPD$Response$Status getStatus()
    {
        return this.status;
    }
}
