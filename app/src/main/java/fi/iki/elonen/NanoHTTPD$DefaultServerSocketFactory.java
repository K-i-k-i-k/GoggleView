package fi.iki.elonen;
public class NanoHTTPD$DefaultServerSocketFactory implements fi.iki.elonen.NanoHTTPD$ServerSocketFactory {

    public NanoHTTPD$DefaultServerSocketFactory()
    {
        return;
    }

    public java.net.ServerSocket create()
    {
        return new java.net.ServerSocket();
    }
}
