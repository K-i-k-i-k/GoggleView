package fi.iki.elonen;
public class NanoWSD$WebSocketException extends java.io.IOException {
    private static final long serialVersionUID = 1;
    private final fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode code;
    private final String reason;

    public NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p2, String p3)
    {
        this(p2, p3, 0);
        return;
    }

    public NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode p3, String p4, Exception p5)
    {
        super(new StringBuilder().append(p3).append(": ").append(p4).toString(), p5);
        super.code = p3;
        super.reason = p4;
        return;
    }

    public NanoWSD$WebSocketException(Exception p3)
    {
        this(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.InternalServerError, p3.toString(), p3);
        return;
    }

    public fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode getCode()
    {
        return this.code;
    }

    public String getReason()
    {
        return this.reason;
    }
}
