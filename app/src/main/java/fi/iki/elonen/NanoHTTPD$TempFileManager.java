package fi.iki.elonen;
public interface NanoHTTPD$TempFileManager {

    public abstract void clear();

    public abstract fi.iki.elonen.NanoHTTPD$TempFile createTempFile(String p0);
}
