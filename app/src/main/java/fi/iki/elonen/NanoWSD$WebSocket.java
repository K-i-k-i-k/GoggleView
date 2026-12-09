package fi.iki.elonen;
public abstract class NanoWSD$WebSocket {
    private final java.util.List continuousFrames;
    private fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode continuousOpCode;
    private final fi.iki.elonen.NanoHTTPD$IHTTPSession handshakeRequest;
    private final fi.iki.elonen.NanoHTTPD$Response handshakeResponse;
    private final java.io.InputStream in;
    private java.io.OutputStream out;
    private fi.iki.elonen.NanoWSD$State state;

    public NanoWSD$WebSocket(fi.iki.elonen.NanoHTTPD$IHTTPSession p9)
    {
        this.continuousOpCode = 0;
        this.continuousFrames = new java.util.LinkedList();
        this.state = fi.iki.elonen.NanoWSD$State.UNCONNECTED;
        fi.iki.elonen.NanoWSD$WebSocket$1 v1_0 = new fi.iki.elonen.NanoWSD$WebSocket$1(this, fi.iki.elonen.NanoHTTPD$Response$Status.SWITCH_PROTOCOL, 0, 0, 0);
        this.handshakeResponse = v1_0;
        this.handshakeRequest = p9;
        this.in = p9.getInputStream();
        v1_0.addHeader("upgrade", "websocket");
        v1_0.addHeader("connection", "Upgrade");
        return;
    }

    static synthetic java.io.OutputStream access$002(fi.iki.elonen.NanoWSD$WebSocket p0, java.io.OutputStream p1)
    {
        p0.out = p1;
        return p1;
    }

    static synthetic fi.iki.elonen.NanoWSD$State access$102(fi.iki.elonen.NanoWSD$WebSocket p0, fi.iki.elonen.NanoWSD$State p1)
    {
        p0.state = p1;
        return p1;
    }

    static synthetic void access$200(fi.iki.elonen.NanoWSD$WebSocket p0)
    {
        p0.readWebsocket();
        return;
    }

    private void doClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p5, String p6, boolean p7)
    {
        if (this.state != fi.iki.elonen.NanoWSD$State.CLOSED) {
            java.io.IOException v0_4 = this.in;
            if (v0_4 != null) {
                try {
                    v0_4.close();
                } catch (java.io.IOException v0_5) {
                    fi.iki.elonen.NanoWSD.access$300().log(java.util.logging.Level.FINE, "close failed", v0_5);
                }
            }
            java.io.IOException v0_1 = this.out;
            if (v0_1 != null) {
                try {
                    v0_1.close();
                } catch (java.io.IOException v0_2) {
                    fi.iki.elonen.NanoWSD.access$300().log(java.util.logging.Level.FINE, "close failed", v0_2);
                }
            }
            this.state = fi.iki.elonen.NanoWSD$State.CLOSED;
            this.onClose(p5, p6, p7);
            return;
        } else {
            return;
        }
    }

    private void handleCloseFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p4)
    {
        String v4_1;
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v0 = fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.NormalClosure;
        if (!(p4 instanceof fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame)) {
            v4_1 = "";
        } else {
            v0 = ((fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame) p4).getCloseCode();
            v4_1 = ((fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame) p4).getCloseReason();
        }
        if (this.state != fi.iki.elonen.NanoWSD$State.CLOSING) {
            this.close(v0, v4_1, 1);
            return;
        } else {
            this.doClose(v0, v4_1, 0);
            return;
        }
    }

    private void handleFrameFragment(fi.iki.elonen.NanoWSD$WebSocketFrame p3)
    {
        if (p3.getOpCode() == fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Continuation) {
            if (!p3.isFin()) {
                if (this.continuousOpCode == null) {
                    throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Continuous frame sequence was not started.");
                } else {
                    this.continuousFrames.add(p3);
                    return;
                }
            } else {
                if (this.continuousOpCode == null) {
                    throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Continuous frame sequence was not started.");
                } else {
                    this.continuousFrames.add(p3);
                    this.onMessage(new fi.iki.elonen.NanoWSD$WebSocketFrame(this.continuousOpCode, this.continuousFrames));
                    this.continuousOpCode = 0;
                    this.continuousFrames.clear();
                    return;
                }
            }
        } else {
            if (this.continuousOpCode != null) {
                throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Previous continuous frame sequence not completed.");
            } else {
                this.continuousOpCode = p3.getOpCode();
                this.continuousFrames.clear();
                this.continuousFrames.add(p3);
                return;
            }
        }
    }

    private void handleWebsocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p4)
    {
        this.debugFrameReceived(p4);
        if (p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close) {
            if (p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Ping) {
                if (p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Pong) {
                    if ((p4.isFin()) && (p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Continuation)) {
                        if (this.continuousOpCode != null) {
                            throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Continuous frame sequence not completed.");
                        } else {
                            if ((p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Text) && (p4.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Binary)) {
                                throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Non control or continuous frame expected.");
                            } else {
                                this.onMessage(p4);
                                return;
                            }
                        }
                    } else {
                        this.handleFrameFragment(p4);
                        return;
                    }
                } else {
                    this.onPong(p4);
                    return;
                }
            } else {
                this.sendFrame(new fi.iki.elonen.NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Pong, 1, p4.getBinaryPayload()));
                return;
            }
        } else {
            this.handleCloseFrame(p4);
            return;
        }
    }

    private void readWebsocket()
    {
        try {
            while (this.state == fi.iki.elonen.NanoWSD$State.OPEN) {
                this.handleWebsocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame.read(this.in));
            }
        } catch (String v2_2) {
            this.onException(v2_2);
            this.doClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InvalidFramePayloadData, v2_2.toString(), 0);
            this.doClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InternalServerError, "Handler terminated without closing the connection.", 0);
            return;
        } catch (String v2_10) {
            this.onException(v2_10);
            if ((v2_10 instanceof fi.iki.elonen.NanoWSD$WebSocketException)) {
                this.doClose(((fi.iki.elonen.NanoWSD$WebSocketException) v2_10).getCode(), ((fi.iki.elonen.NanoWSD$WebSocketException) v2_10).getReason(), 0);
            }
        } catch (String v2_5) {
            this.doClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InternalServerError, "Handler terminated without closing the connection.", 0);
            throw v2_5;
        }
        this.doClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InternalServerError, "Handler terminated without closing the connection.", 0);
        return;
    }

    public void close(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p3, String p4, boolean p5)
    {
        fi.iki.elonen.NanoWSD$State v0 = this.state;
        this.state = fi.iki.elonen.NanoWSD$State.CLOSING;
        if (v0 != fi.iki.elonen.NanoWSD$State.OPEN) {
            this.doClose(p3, p4, p5);
            return;
        } else {
            this.sendFrame(new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame(p3, p4));
            return;
        }
    }

    protected void debugFrameReceived(fi.iki.elonen.NanoWSD$WebSocketFrame p1)
    {
        return;
    }

    protected void debugFrameSent(fi.iki.elonen.NanoWSD$WebSocketFrame p1)
    {
        return;
    }

    public fi.iki.elonen.NanoHTTPD$IHTTPSession getHandshakeRequest()
    {
        return this.handshakeRequest;
    }

    public fi.iki.elonen.NanoHTTPD$Response getHandshakeResponse()
    {
        return this.handshakeResponse;
    }

    public boolean isOpen()
    {
        if (this.state != fi.iki.elonen.NanoWSD$State.OPEN) {
            return 0;
        } else {
            return 1;
        }
    }

    protected abstract void onClose(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p0, String p1, boolean p2);

    protected abstract void onException(java.io.IOException p0);

    protected abstract void onMessage(fi.iki.elonen.NanoWSD$WebSocketFrame p0);

    protected abstract void onOpen();

    protected abstract void onPong(fi.iki.elonen.NanoWSD$WebSocketFrame p0);

    public void ping(byte[] p4)
    {
        this.sendFrame(new fi.iki.elonen.NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Ping, 1, p4));
        return;
    }

    public void send(String p4)
    {
        this.sendFrame(new fi.iki.elonen.NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Text, 1, p4));
        return;
    }

    public void send(byte[] p4)
    {
        this.sendFrame(new fi.iki.elonen.NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Binary, 1, p4));
        return;
    }

    public declared_synchronized void sendFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p2)
    {
        this.debugFrameSent(p2);
        p2.write(this.out);
        return;
    }
}
