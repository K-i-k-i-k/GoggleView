package fi.iki.elonen;
public final enum class NanoWSD$WebSocketFrame$CloseCode extends java.lang.Enum {
    private static final synthetic fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[] $VALUES;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode AbnormalClosure;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode GoingAway;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode InternalServerError;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode InvalidFramePayloadData;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode MandatoryExt;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode MessageTooBig;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode NoStatusRcvd;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode NormalClosure;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode PolicyViolation;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode ProtocolError;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode TLSHandshake;
    public static final enum fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode UnsupportedData;
    private final int code;

    static NanoWSD$WebSocketFrame$CloseCode()
    {
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[] v0_1 = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("NormalClosure", 0, 1000);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.NormalClosure = v0_1;
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.GoingAway = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("GoingAway", 1, 1001);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("ProtocolError", 2, 1002);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.UnsupportedData = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("UnsupportedData", 3, 1003);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.NoStatusRcvd = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("NoStatusRcvd", 4, 1005);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.AbnormalClosure = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("AbnormalClosure", 5, 1006);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InvalidFramePayloadData = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("InvalidFramePayloadData", 6, 1007);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.PolicyViolation = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("PolicyViolation", 7, 1008);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.MessageTooBig = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("MessageTooBig", 8, 1009);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.MandatoryExt = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("MandatoryExt", 9, 1010);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InternalServerError = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("InternalServerError", 10, 1011);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v11_4 = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode("TLSHandshake", 11, 1015);
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.TLSHandshake = v11_4;
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.$VALUES = new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[] {v0_1, v11_4});
        return;
    }

    private NanoWSD$WebSocketFrame$CloseCode(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.code = p3;
        return;
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode find(int p5)
    {
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[] v0 = fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.values();
        int v2 = 0;
        while (v2 < v0.length) {
            fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v3 = v0[v2];
            if (v3.getValue() != p5) {
                v2++;
            } else {
                return v3;
            }
        }
        return 0;
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode valueOf(String p1)
    {
        return ((fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode) Enum.valueOf(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode, p1));
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[] values()
    {
        return ((fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode[]) fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.$VALUES.clone());
    }

    public int getValue()
    {
        return this.code;
    }
}
