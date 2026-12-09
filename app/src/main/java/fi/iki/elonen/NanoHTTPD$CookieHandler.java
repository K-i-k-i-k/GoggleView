package fi.iki.elonen;
public class NanoHTTPD$CookieHandler implements java.lang.Iterable {
    private final java.util.HashMap cookies;
    private final java.util.ArrayList queue;
    final synthetic fi.iki.elonen.NanoHTTPD this$0;

    public NanoHTTPD$CookieHandler(fi.iki.elonen.NanoHTTPD p7, java.util.Map p8)
    {
        this.this$0 = p7;
        this.cookies = new java.util.HashMap();
        this.queue = new java.util.ArrayList();
        String[] v7_2 = ((String) p8.get("cookie"));
        if (v7_2 != null) {
            String[] v7_3 = v7_2.split(";");
            int v8_2 = v7_3.length;
            int v1 = 0;
            while (v1 < v8_2) {
                String v2_2 = v7_3[v1].trim().split("=");
                if (v2_2.length == 2) {
                    this.cookies.put(v2_2[0], v2_2[1]);
                }
                v1++;
            }
        }
        return;
    }

    public void delete(String p3)
    {
        this.set(p3, "-delete-", -30);
        return;
    }

    public java.util.Iterator iterator()
    {
        return this.cookies.keySet().iterator();
    }

    public String read(String p2)
    {
        return ((String) this.cookies.get(p2));
    }

    public void set(fi.iki.elonen.NanoHTTPD$Cookie p2)
    {
        this.queue.add(p2);
        return;
    }

    public void set(String p3, String p4, int p5)
    {
        this.queue.add(new fi.iki.elonen.NanoHTTPD$Cookie(p3, p4, fi.iki.elonen.NanoHTTPD$Cookie.getHTTPTime(p5)));
        return;
    }

    public void unloadQueue(fi.iki.elonen.NanoHTTPD$Response p4)
    {
        java.util.Iterator v0_1 = this.queue.iterator();
        while (v0_1.hasNext()) {
            p4.addHeader("Set-Cookie", ((fi.iki.elonen.NanoHTTPD$Cookie) v0_1.next()).getHTTPHeader());
        }
        return;
    }
}
