package fi.iki.elonen;
public class NanoHTTPD$DefaultAsyncRunner implements fi.iki.elonen.NanoHTTPD$AsyncRunner {
    private long requestCount;
    private final java.util.List running;

    public NanoHTTPD$DefaultAsyncRunner()
    {
        this.running = java.util.Collections.synchronizedList(new java.util.ArrayList());
        return;
    }

    public void closeAll()
    {
        java.util.Iterator v0_2 = new java.util.ArrayList(this.running).iterator();
        while (v0_2.hasNext()) {
            ((fi.iki.elonen.NanoHTTPD$ClientHandler) v0_2.next()).close();
        }
        return;
    }

    public void closed(fi.iki.elonen.NanoHTTPD$ClientHandler p2)
    {
        this.running.remove(p2);
        return;
    }

    public void exec(fi.iki.elonen.NanoHTTPD$ClientHandler p5)
    {
        this.requestCount = (this.requestCount + 1);
        Thread v0_3 = new Thread(p5);
        v0_3.setDaemon(1);
        v0_3.setName(new StringBuilder("NanoHttpd Request Processor (#").append(this.requestCount).append(")").toString());
        this.running.add(p5);
        v0_3.start();
        return;
    }

    public java.util.List getRunning()
    {
        return this.running;
    }
}
