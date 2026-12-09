package fi.iki.elonen;
public class NanoHTTPD$SecureServerSocketFactory implements fi.iki.elonen.NanoHTTPD$ServerSocketFactory {
    private String[] sslProtocols;
    private javax.net.ssl.SSLServerSocketFactory sslServerSocketFactory;

    public NanoHTTPD$SecureServerSocketFactory(javax.net.ssl.SSLServerSocketFactory p1, String[] p2)
    {
        this.sslServerSocketFactory = p1;
        this.sslProtocols = p2;
        return;
    }

    public java.net.ServerSocket create()
    {
        javax.net.ssl.SSLServerSocket v0_2 = ((javax.net.ssl.SSLServerSocket) this.sslServerSocketFactory.createServerSocket());
        int v1_1 = this.sslProtocols;
        if (v1_1 == 0) {
            v0_2.setEnabledProtocols(v0_2.getSupportedProtocols());
        } else {
            v0_2.setEnabledProtocols(v1_1);
        }
        v0_2.setUseClientMode(0);
        v0_2.setWantClientAuth(0);
        v0_2.setNeedClientAuth(0);
        return v0_2;
    }
}
