package fi.iki.elonen;
public interface NanoHTTPD$IHTTPSession {

    public abstract void execute();

    public abstract fi.iki.elonen.NanoHTTPD$CookieHandler getCookies();

    public abstract java.util.Map getHeaders();

    public abstract java.io.InputStream getInputStream();

    public abstract fi.iki.elonen.NanoHTTPD$Method getMethod();

    public abstract java.util.Map getParameters();

    public abstract java.util.Map getParms();

    public abstract String getQueryParameterString();

    public abstract String getRemoteHostName();

    public abstract String getRemoteIpAddress();

    public abstract String getUri();

    public abstract void parseBody(java.util.Map p0);
}
