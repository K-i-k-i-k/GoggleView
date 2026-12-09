package fi.iki.elonen;
public interface NanoHTTPD$AsyncRunner {

    public abstract void closeAll();

    public abstract void closed(fi.iki.elonen.NanoHTTPD$ClientHandler p0);

    public abstract void exec(fi.iki.elonen.NanoHTTPD$ClientHandler p0);
}
