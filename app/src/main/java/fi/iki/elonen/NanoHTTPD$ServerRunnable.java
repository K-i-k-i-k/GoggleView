package fi.iki.elonen;
public class NanoHTTPD$ServerRunnable implements java.lang.Runnable {
    private java.io.IOException bindException;
    private boolean hasBinded;
    final synthetic fi.iki.elonen.NanoHTTPD this$0;
    private final int timeout;

    public NanoHTTPD$ServerRunnable(fi.iki.elonen.NanoHTTPD p1, int p2)
    {
        this.this$0 = p1;
        this.hasBinded = 0;
        this.timeout = p2;
        return;
    }

    static synthetic boolean access$1100(fi.iki.elonen.NanoHTTPD$ServerRunnable p0)
    {
        return p0.hasBinded;
    }

    static synthetic java.io.IOException access$1200(fi.iki.elonen.NanoHTTPD$ServerRunnable p0)
    {
        return p0.bindException;
    }

    public void run()
    {
        try {
            java.io.InputStream v1_0;
            boolean v0_1 = fi.iki.elonen.NanoHTTPD.access$900(this.this$0);
        } catch (boolean v0_3) {
            this.bindException = v0_3;
            return;
        }
        if (fi.iki.elonen.NanoHTTPD.access$700(this.this$0) == null) {
            v1_0 = new java.net.InetSocketAddress(fi.iki.elonen.NanoHTTPD.access$800(this.this$0));
        } else {
            v1_0 = new java.net.InetSocketAddress(fi.iki.elonen.NanoHTTPD.access$700(this.this$0), fi.iki.elonen.NanoHTTPD.access$800(this.this$0));
        }
        v0_1.bind(v1_0);
        this.hasBinded = 1;
        try {
            do {
                boolean v0_6 = fi.iki.elonen.NanoHTTPD.access$900(this.this$0).accept();
                java.io.InputStream v1_3 = this.timeout;
            } while(!fi.iki.elonen.NanoHTTPD.access$900(this.this$0).isClosed());
            return;
        } catch (boolean v0_7) {
            fi.iki.elonen.NanoHTTPD.access$200().log(java.util.logging.Level.FINE, "Communication with the client broken", v0_7);
            if (fi.iki.elonen.NanoHTTPD.access$900(this.this$0).isClosed()) {
            }
            return;
        }
        if (v1_3 > null) {
            v0_6.setSoTimeout(v1_3);
        }
        this.this$0.asyncRunner.exec(this.this$0.createClientHandler(v0_6, v0_6.getInputStream()));
    }
}
