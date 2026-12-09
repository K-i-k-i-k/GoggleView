package fi.iki.elonen;
public class NanoHTTPD$Cookie {
    private final String e;
    private final String n;
    private final String v;

    public NanoHTTPD$Cookie(String p2, String p3)
    {
        this(p2, p3, 30);
        return;
    }

    public NanoHTTPD$Cookie(String p1, String p2, int p3)
    {
        this.n = p1;
        this.v = p2;
        this.e = fi.iki.elonen.NanoHTTPD$Cookie.getHTTPTime(p3);
        return;
    }

    public NanoHTTPD$Cookie(String p1, String p2, String p3)
    {
        this.n = p1;
        this.v = p2;
        this.e = p3;
        return;
    }

    public static String getHTTPTime(int p4)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.text.SimpleDateFormat v1_1 = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", java.util.Locale.US);
        v1_1.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        v0.add(5, p4);
        return v1_1.format(v0.getTime());
    }

    public String getHTTPHeader()
    {
        return String.format("%s=%s; expires=%s", new Object[] {this.n, this.v, this.e}));
    }
}
