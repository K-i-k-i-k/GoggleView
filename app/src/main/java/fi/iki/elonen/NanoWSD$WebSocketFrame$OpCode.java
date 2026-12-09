package fi.iki.elonen;
public final enum class NanoWSD$WebSocketFrame$OpCode extends java.lang.Enum {
    private static final synthetic fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[] $VALUES;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Binary;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Close;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Continuation;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Ping;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Pong;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode Text;
    private final byte code;

    static NanoWSD$WebSocketFrame$OpCode()
    {
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[] v0_1 = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Continuation", 0, 0);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Continuation = v0_1;
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Text = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Text", 1, 1);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Binary = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Binary", 2, 2);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Close", 3, 8);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Ping = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Ping", 4, 9);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode v5_3 = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode("Pong", 5, 10);
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Pong = v5_3;
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.$VALUES = new fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[] {v0_1, v5_3});
        return;
    }

    private NanoWSD$WebSocketFrame$OpCode(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.code = ((byte) p3);
        return;
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode find(byte p5)
    {
        fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[] v0 = fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.values();
        int v2 = 0;
        while (v2 < v0.length) {
            fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode v3 = v0[v2];
            if (v3.getValue() != p5) {
                v2++;
            } else {
                return v3;
            }
        }
        return 0;
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode valueOf(String p1)
    {
        return ((fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode) Enum.valueOf(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode, p1));
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[] values()
    {
        return ((fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode[]) fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.$VALUES.clone());
    }

    public byte getValue()
    {
        return this.code;
    }

    public boolean isControlFrame()
    {
        if ((this != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close) && ((this != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Ping) && (this != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Pong))) {
            return 0;
        } else {
            return 1;
        }
    }
}
