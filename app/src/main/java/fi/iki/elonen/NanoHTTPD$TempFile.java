package fi.iki.elonen;
public interface NanoHTTPD$TempFile {

    public abstract void delete();

    public abstract String getName();

    public abstract java.io.OutputStream open();
}
