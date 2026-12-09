package fi.iki.elonen;
public abstract class NanoWSD extends fi.iki.elonen.NanoHTTPD {
    private static final char[] ALPHABET = None;
    public static final String HEADER_CONNECTION = "connection";
    public static final String HEADER_CONNECTION_VALUE = "Upgrade";
    public static final String HEADER_UPGRADE = "upgrade";
    public static final String HEADER_UPGRADE_VALUE = "websocket";
    public static final String HEADER_WEBSOCKET_ACCEPT = "sec-websocket-accept";
    public static final String HEADER_WEBSOCKET_KEY = "sec-websocket-key";
    public static final String HEADER_WEBSOCKET_PROTOCOL = "sec-websocket-protocol";
    public static final String HEADER_WEBSOCKET_VERSION = "sec-websocket-version";
    public static final String HEADER_WEBSOCKET_VERSION_VALUE = "13";
    private static final java.util.logging.Logger LOG = None;
    private static final String WEBSOCKET_KEY_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    static NanoWSD()
    {
        fi.iki.elonen.NanoWSD.LOG = java.util.logging.Logger.getLogger(fi.iki.elonen.NanoWSD.getName());
        fi.iki.elonen.NanoWSD.ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        return;
    }

    public NanoWSD(int p1)
    {
        super(p1);
        return;
    }

    public NanoWSD(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    static synthetic java.util.logging.Logger access$300()
    {
        return fi.iki.elonen.NanoWSD.LOG;
    }

    private static String encodeBase64(byte[] p13)
    {
        int v0_0 = p13.length;
        char[] v1_3 = new char[(((v0_0 + 2) / 3) * 4)];
        int v3_4 = 0;
        int v4_0 = 0;
        while (v3_4 < v0_0) {
            int v6_1;
            int v3_0;
            int v6_0 = (v3_4 + 1);
            int v7_0 = p13[v3_4];
            if (v6_0 >= v0_0) {
                v3_0 = v6_0;
                v6_1 = 0;
            } else {
                v3_0 = (v3_4 + 2);
                v6_1 = p13[v6_0];
            }
            int v8;
            int v3_1;
            if (v3_0 >= v0_0) {
                v8 = v3_0;
                v3_1 = 0;
            } else {
                v8 = (v3_0 + 1);
                v3_1 = p13[v3_0];
            }
            int v9 = (v4_0 + 1);
            char[] v10 = fi.iki.elonen.NanoWSD.ALPHABET;
            v1_3[v4_0] = v10[((v7_0 >> 2) & 63)];
            int v11_3 = (v4_0 + 2);
            v1_3[v9] = v10[(((v7_0 << 4) | ((v6_1 & 255) >> 4)) & 63)];
            int v7_5 = (v4_0 + 3);
            v1_3[v11_3] = v10[(((v6_1 << 2) | ((v3_1 & 255) >> 6)) & 63)];
            v4_0 += 4;
            v1_3[v7_5] = v10[(v3_1 & 63)];
            v3_4 = v8;
        }
        int v0_1 = (v0_0 % 3);
        if (v0_1 == 1) {
            v4_0--;
            v1_3[v4_0] = 61;
            v1_3[(v4_0 - 1)] = 61;
        } else {
            if (v0_1 == 2) {
            }
        }
        return new String(v1_3);
    }

    private boolean isWebSocketConnectionHeader(java.util.Map p2)
    {
        int v2_5 = ((String) p2.get("connection"));
        if ((v2_5 == 0) || (!v2_5.toLowerCase().contains("Upgrade".toLowerCase()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String makeAcceptKey(String p3)
    {
        java.security.MessageDigest v0_1 = java.security.MessageDigest.getInstance("SHA-1");
        String v3_1 = new StringBuilder().append(p3).append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11").toString();
        v0_1.update(v3_1.getBytes(), 0, v3_1.length());
        return fi.iki.elonen.NanoWSD.encodeBase64(v0_1.digest());
    }

    protected boolean isWebsocketRequested(fi.iki.elonen.NanoHTTPD$IHTTPSession p3)
    {
        int v3_1 = p3.getHeaders();
        boolean v0_3 = ((String) v3_1.get("upgrade"));
        int v3_4 = this.isWebSocketConnectionHeader(v3_1);
        if ((!"websocket".equalsIgnoreCase(v0_3)) || (v3_4 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    protected abstract fi.iki.elonen.NanoWSD$WebSocket openWebSocket(fi.iki.elonen.NanoHTTPD$IHTTPSession p0);

    public fi.iki.elonen.NanoHTTPD$Response serve(fi.iki.elonen.NanoHTTPD$IHTTPSession p6)
    {
        String v0_0 = p6.getHeaders();
        if (!this.isWebsocketRequested(p6)) {
            return this.serveHttp(p6);
        } else {
            if ("13".equalsIgnoreCase(((String) v0_0.get("sec-websocket-version")))) {
                if (v0_0.containsKey("sec-websocket-key")) {
                    fi.iki.elonen.NanoHTTPD$Response v6_2 = this.openWebSocket(p6).getHandshakeResponse();
                    try {
                        v6_2.addHeader("sec-websocket-accept", fi.iki.elonen.NanoWSD.makeAcceptKey(((String) v0_0.get("sec-websocket-key"))));
                    } catch (java.security.NoSuchAlgorithmException) {
                        return fi.iki.elonen.NanoWSD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, "text/plain", "The SHA-1 Algorithm required for websockets is not available on the server.");
                    }
                    if (v0_0.containsKey("sec-websocket-protocol")) {
                        v6_2.addHeader("sec-websocket-protocol", ((String) v0_0.get("sec-websocket-protocol")).split(",")[0]);
                    }
                    return v6_2;
                } else {
                    return fi.iki.elonen.NanoWSD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "text/plain", "Missing Websocket-Key");
                }
            } else {
                return fi.iki.elonen.NanoWSD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "text/plain", new StringBuilder("Invalid Websocket-Version ").append(((String) v0_0.get("sec-websocket-version"))).toString());
            }
        }
    }

    protected fi.iki.elonen.NanoHTTPD$Response serveHttp(fi.iki.elonen.NanoHTTPD$IHTTPSession p1)
    {
        return super.serve(p1);
    }

    protected boolean useGzipWhenAccepted(fi.iki.elonen.NanoHTTPD$Response p1)
    {
        return 0;
    }
}
