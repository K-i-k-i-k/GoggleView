package fi.iki.elonen;
public class NanoWSD$WebSocketFrame$CloseFrame extends fi.iki.elonen.NanoWSD$WebSocketFrame {
    static final synthetic boolean $assertionsDisabled;
    private fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode _closeCode;
    private String _closeReason;

    static NanoWSD$WebSocketFrame$CloseFrame()
    {
        return;
    }

    public NanoWSD$WebSocketFrame$CloseFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p3, String p4)
    {
        super(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close, 1, fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame.generatePayload(p3, p4));
        return;
    }

    private NanoWSD$WebSocketFrame$CloseFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p4)
    {
        super(p4);
        if (p4.getBinaryPayload().length >= 2) {
            super._closeCode = fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.find(((p4.getBinaryPayload()[1] & 255) | ((p4.getBinaryPayload()[0] & 255) << 8)));
            super._closeReason = fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame.binary2Text(super.getBinaryPayload(), 2, (super.getBinaryPayload().length - 2));
        }
        return;
    }

    synthetic NanoWSD$WebSocketFrame$CloseFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p1, fi.iki.elonen.NanoWSD$1 p2)
    {
        this(p1);
        return;
    }

    private static byte[] generatePayload(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p4, String p5)
    {
        if (p4 == null) {
            byte[] v4_4 = new byte[0];
            return v4_4;
        } else {
            byte[] v5_1 = fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame.text2Binary(p5);
            byte[] v1_2 = new byte[(v5_1.length + 2)];
            v1_2[0] = ((byte) ((p4.getValue() >> 8) & 255));
            v1_2[1] = ((byte) (p4.getValue() & 255));
            System.arraycopy(v5_1, 0, v1_2, 2, v5_1.length);
            return v1_2;
        }
    }

    public fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode getCloseCode()
    {
        return this._closeCode;
    }

    public String getCloseReason()
    {
        return this._closeReason;
    }
}
