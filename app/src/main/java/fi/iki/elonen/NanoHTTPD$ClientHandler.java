package fi.iki.elonen;
public class NanoHTTPD$ClientHandler implements java.lang.Runnable {
    private final java.net.Socket acceptSocket;
    private final java.io.InputStream inputStream;
    final synthetic fi.iki.elonen.NanoHTTPD this$0;

    public NanoHTTPD$ClientHandler(fi.iki.elonen.NanoHTTPD p1, java.io.InputStream p2, java.net.Socket p3)
    {
        this.this$0 = p1;
        this.inputStream = p2;
        this.acceptSocket = p3;
        return;
    }

    public void close()
    {
        fi.iki.elonen.NanoHTTPD.access$000(this.inputStream);
        fi.iki.elonen.NanoHTTPD.access$000(this.acceptSocket);
        return;
    }

    public void run()
    {
        java.io.OutputStream v1_0 = 0;
        try {
            java.io.OutputStream v6 = this.acceptSocket.getOutputStream();
            try {
                java.util.logging.Logger v2_1 = new fi.iki.elonen.NanoHTTPD$HTTPSession(this.this$0, fi.iki.elonen.NanoHTTPD.access$100(this.this$0).create(), this.inputStream, v6, this.acceptSocket.getInetAddress());
            } catch (fi.iki.elonen.NanoHTTPD$AsyncRunner v0_5) {
                v1_0 = v6;
                if (!(v0_5 instanceof java.net.SocketException)) {
                    if (!(v0_5 instanceof java.net.SocketTimeoutException)) {
                        fi.iki.elonen.NanoHTTPD.access$200().log(java.util.logging.Level.SEVERE, "Communication with the client broken, or an bug in the handler code", v0_5);
                    }
                } else {
                    if (!"NanoHttpd Shutdown".equals(v0_5.getMessage())) {
                    }
                }
                fi.iki.elonen.NanoHTTPD.access$000(v1_0);
                fi.iki.elonen.NanoHTTPD.access$000(this.inputStream);
                fi.iki.elonen.NanoHTTPD.access$000(this.acceptSocket);
                this.this$0.asyncRunner.closed(this);
                return;
            } catch (fi.iki.elonen.NanoHTTPD$AsyncRunner v0_4) {
                v1_0 = v6;
                fi.iki.elonen.NanoHTTPD.access$000(v1_0);
                fi.iki.elonen.NanoHTTPD.access$000(this.inputStream);
                fi.iki.elonen.NanoHTTPD.access$000(this.acceptSocket);
                this.this$0.asyncRunner.closed(this);
                throw v0_4;
            }
            while (!this.acceptSocket.isClosed()) {
                v2_1.execute();
            }
            fi.iki.elonen.NanoHTTPD.access$000(v6);
            fi.iki.elonen.NanoHTTPD.access$000(this.inputStream);
            fi.iki.elonen.NanoHTTPD.access$000(this.acceptSocket);
            this.this$0.asyncRunner.closed(this);
            return;
        } catch (fi.iki.elonen.NanoHTTPD$AsyncRunner v0_5) {
        } catch (fi.iki.elonen.NanoHTTPD$AsyncRunner v0_4) {
        }
    }
}
