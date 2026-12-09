package fi.iki.elonen;
public final enum class NanoWSD$State extends java.lang.Enum {
    private static final synthetic fi.iki.elonen.NanoWSD$State[] $VALUES;
    public static final enum fi.iki.elonen.NanoWSD$State CLOSED;
    public static final enum fi.iki.elonen.NanoWSD$State CLOSING;
    public static final enum fi.iki.elonen.NanoWSD$State CONNECTING;
    public static final enum fi.iki.elonen.NanoWSD$State OPEN;
    public static final enum fi.iki.elonen.NanoWSD$State UNCONNECTED;

    static NanoWSD$State()
    {
        fi.iki.elonen.NanoWSD$State[] v0_2 = new fi.iki.elonen.NanoWSD$State("UNCONNECTED", 0);
        fi.iki.elonen.NanoWSD$State.UNCONNECTED = v0_2;
        fi.iki.elonen.NanoWSD$State v1_2 = new fi.iki.elonen.NanoWSD$State("CONNECTING", 1);
        fi.iki.elonen.NanoWSD$State.CONNECTING = v1_2;
        fi.iki.elonen.NanoWSD$State v2_1 = new fi.iki.elonen.NanoWSD$State("OPEN", 2);
        fi.iki.elonen.NanoWSD$State.OPEN = v2_1;
        fi.iki.elonen.NanoWSD$State v3_2 = new fi.iki.elonen.NanoWSD$State("CLOSING", 3);
        fi.iki.elonen.NanoWSD$State.CLOSING = v3_2;
        fi.iki.elonen.NanoWSD$State v4_3 = new fi.iki.elonen.NanoWSD$State("CLOSED", 4);
        fi.iki.elonen.NanoWSD$State.CLOSED = v4_3;
        fi.iki.elonen.NanoWSD$State.$VALUES = new fi.iki.elonen.NanoWSD$State[] {v0_2, v1_2, v2_1, v3_2, v4_3});
        return;
    }

    private NanoWSD$State(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static fi.iki.elonen.NanoWSD$State valueOf(String p1)
    {
        return ((fi.iki.elonen.NanoWSD$State) Enum.valueOf(fi.iki.elonen.NanoWSD$State, p1));
    }

    public static fi.iki.elonen.NanoWSD$State[] values()
    {
        return ((fi.iki.elonen.NanoWSD$State[]) fi.iki.elonen.NanoWSD$State.$VALUES.clone());
    }
}
