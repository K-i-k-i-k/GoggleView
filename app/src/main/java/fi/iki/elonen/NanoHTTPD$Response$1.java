package fi.iki.elonen;
 class NanoHTTPD$Response$1 extends java.util.HashMap {
    final synthetic fi.iki.elonen.NanoHTTPD$Response this$0;

    NanoHTTPD$Response$1(fi.iki.elonen.NanoHTTPD$Response p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object put(Object p1, Object p2)
    {
        return this.put(((String) p1), ((String) p2));
    }

    public String put(String p3, String p4)
    {
        String v1;
        java.util.Map v0_1 = fi.iki.elonen.NanoHTTPD$Response.access$600(this.this$0);
        if (p3 != null) {
            v1 = p3.toLowerCase();
        } else {
            v1 = p3;
        }
        v0_1.put(v1, p4);
        return ((String) super.put(p3, p4));
    }
}
