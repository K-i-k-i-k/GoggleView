package fi.iki.elonen;
 class NanoWSD$WebSocket$1 extends fi.iki.elonen.NanoHTTPD$Response {
    final synthetic fi.iki.elonen.NanoWSD$WebSocket this$0;

    NanoWSD$WebSocket$1(fi.iki.elonen.NanoWSD$WebSocket p1, fi.iki.elonen.NanoHTTPD$Response$IStatus p2, String p3, java.io.InputStream p4, long p5)
    {
        this.this$0 = p1;
        super(p2, p3, p4, p5);
        return;
    }

    protected void send(java.io.OutputStream p3)
    {
        fi.iki.elonen.NanoWSD$WebSocket.access$002(this.this$0, p3);
        fi.iki.elonen.NanoWSD$WebSocket.access$102(this.this$0, fi.iki.elonen.NanoWSD$State.CONNECTING);
        super.send(p3);
        fi.iki.elonen.NanoWSD$WebSocket.access$102(this.this$0, fi.iki.elonen.NanoWSD$State.OPEN);
        this.this$0.onOpen();
        fi.iki.elonen.NanoWSD$WebSocket.access$200(this.this$0);
        return;
    }
}
