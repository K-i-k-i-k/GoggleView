package fi.iki.elonen;
public final enum class NanoHTTPD$Method extends java.lang.Enum {
    private static final synthetic fi.iki.elonen.NanoHTTPD$Method[] $VALUES;
    public static final enum fi.iki.elonen.NanoHTTPD$Method CONNECT;
    public static final enum fi.iki.elonen.NanoHTTPD$Method COPY;
    public static final enum fi.iki.elonen.NanoHTTPD$Method DELETE;
    public static final enum fi.iki.elonen.NanoHTTPD$Method GET;
    public static final enum fi.iki.elonen.NanoHTTPD$Method HEAD;
    public static final enum fi.iki.elonen.NanoHTTPD$Method LOCK;
    public static final enum fi.iki.elonen.NanoHTTPD$Method MKCOL;
    public static final enum fi.iki.elonen.NanoHTTPD$Method MOVE;
    public static final enum fi.iki.elonen.NanoHTTPD$Method OPTIONS;
    public static final enum fi.iki.elonen.NanoHTTPD$Method PATCH;
    public static final enum fi.iki.elonen.NanoHTTPD$Method POST;
    public static final enum fi.iki.elonen.NanoHTTPD$Method PROPFIND;
    public static final enum fi.iki.elonen.NanoHTTPD$Method PROPPATCH;
    public static final enum fi.iki.elonen.NanoHTTPD$Method PUT;
    public static final enum fi.iki.elonen.NanoHTTPD$Method TRACE;
    public static final enum fi.iki.elonen.NanoHTTPD$Method UNLOCK;

    static NanoHTTPD$Method()
    {
        fi.iki.elonen.NanoHTTPD$Method v1_1 = new fi.iki.elonen.NanoHTTPD$Method("GET", 0);
        fi.iki.elonen.NanoHTTPD$Method.GET = v1_1;
        fi.iki.elonen.NanoHTTPD$Method.PUT = new fi.iki.elonen.NanoHTTPD$Method("PUT", 1);
        fi.iki.elonen.NanoHTTPD$Method.POST = new fi.iki.elonen.NanoHTTPD$Method("POST", 2);
        fi.iki.elonen.NanoHTTPD$Method.DELETE = new fi.iki.elonen.NanoHTTPD$Method("DELETE", 3);
        fi.iki.elonen.NanoHTTPD$Method.HEAD = new fi.iki.elonen.NanoHTTPD$Method("HEAD", 4);
        fi.iki.elonen.NanoHTTPD$Method.OPTIONS = new fi.iki.elonen.NanoHTTPD$Method("OPTIONS", 5);
        fi.iki.elonen.NanoHTTPD$Method.TRACE = new fi.iki.elonen.NanoHTTPD$Method("TRACE", 6);
        fi.iki.elonen.NanoHTTPD$Method.CONNECT = new fi.iki.elonen.NanoHTTPD$Method("CONNECT", 7);
        fi.iki.elonen.NanoHTTPD$Method.PATCH = new fi.iki.elonen.NanoHTTPD$Method("PATCH", 8);
        fi.iki.elonen.NanoHTTPD$Method.PROPFIND = new fi.iki.elonen.NanoHTTPD$Method("PROPFIND", 9);
        fi.iki.elonen.NanoHTTPD$Method.PROPPATCH = new fi.iki.elonen.NanoHTTPD$Method("PROPPATCH", 10);
        fi.iki.elonen.NanoHTTPD$Method.MKCOL = new fi.iki.elonen.NanoHTTPD$Method("MKCOL", 11);
        fi.iki.elonen.NanoHTTPD$Method.MOVE = new fi.iki.elonen.NanoHTTPD$Method("MOVE", 12);
        fi.iki.elonen.NanoHTTPD$Method.COPY = new fi.iki.elonen.NanoHTTPD$Method("COPY", 13);
        fi.iki.elonen.NanoHTTPD$Method v16_0 = v1_1;
        fi.iki.elonen.NanoHTTPD$Method.LOCK = new fi.iki.elonen.NanoHTTPD$Method("LOCK", 14);
        fi.iki.elonen.NanoHTTPD$Method[] v0_16 = new fi.iki.elonen.NanoHTTPD$Method("UNLOCK", 15);
        fi.iki.elonen.NanoHTTPD$Method.UNLOCK = v0_16;
        fi.iki.elonen.NanoHTTPD$Method.$VALUES = new fi.iki.elonen.NanoHTTPD$Method[] {v16_0, v0_16});
        return;
    }

    private NanoHTTPD$Method(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    static fi.iki.elonen.NanoHTTPD$Method lookup(String p1)
    {
        if (p1 != null) {
            try {
                return fi.iki.elonen.NanoHTTPD$Method.valueOf(p1);
            } catch (IllegalArgumentException) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static fi.iki.elonen.NanoHTTPD$Method valueOf(String p1)
    {
        return ((fi.iki.elonen.NanoHTTPD$Method) Enum.valueOf(fi.iki.elonen.NanoHTTPD$Method, p1));
    }

    public static fi.iki.elonen.NanoHTTPD$Method[] values()
    {
        return ((fi.iki.elonen.NanoHTTPD$Method[]) fi.iki.elonen.NanoHTTPD$Method.$VALUES.clone());
    }
}
