package fi.iki.elonen;
public class NanoHTTPD$ContentType {
    private static final String ASCII_ENCODING = "US-ASCII";
    private static final java.util.regex.Pattern BOUNDARY_PATTERN = None;
    private static final String BOUNDARY_REGEX = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|"]?([^"^'^;^,]*)['|"]?";
    private static final java.util.regex.Pattern CHARSET_PATTERN = None;
    private static final String CHARSET_REGEX = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|"]?([^"^'^;^,]*)['|"]?";
    private static final String CONTENT_REGEX = "[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)";
    private static final java.util.regex.Pattern MIME_PATTERN = None;
    private static final String MULTIPART_FORM_DATA_HEADER = "multipart/form-data";
    private final String boundary;
    private final String contentType;
    private final String contentTypeHeader;
    private final String encoding;

    static NanoHTTPD$ContentType()
    {
        fi.iki.elonen.NanoHTTPD$ContentType.MIME_PATTERN = java.util.regex.Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
        fi.iki.elonen.NanoHTTPD$ContentType.CHARSET_PATTERN = java.util.regex.Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*[\'|\"]?([^\"^\'^;^,]*)[\'|\"]?", 2);
        fi.iki.elonen.NanoHTTPD$ContentType.BOUNDARY_PATTERN = java.util.regex.Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*[\'|\"]?([^\"^\'^;^,]*)[\'|\"]?", 2);
        return;
    }

    public NanoHTTPD$ContentType(String p6)
    {
        this.contentTypeHeader = p6;
        if (p6 == null) {
            this.contentType = "";
            this.encoding = "UTF-8";
        } else {
            this.contentType = this.getDetailFromContentHeader(p6, fi.iki.elonen.NanoHTTPD$ContentType.MIME_PATTERN, "", 1);
            this.encoding = this.getDetailFromContentHeader(p6, fi.iki.elonen.NanoHTTPD$ContentType.CHARSET_PATTERN, 0, 2);
        }
        if (!"multipart/form-data".equalsIgnoreCase(this.contentType)) {
            this.boundary = 0;
            return;
        } else {
            this.boundary = this.getDetailFromContentHeader(p6, fi.iki.elonen.NanoHTTPD$ContentType.BOUNDARY_PATTERN, 0, 2);
            return;
        }
    }

    private String getDetailFromContentHeader(String p1, java.util.regex.Pattern p2, String p3, int p4)
    {
        String v1_1 = p2.matcher(p1);
        if (!v1_1.find()) {
            return p3;
        } else {
            return v1_1.group(p4);
        }
    }

    public String getBoundary()
    {
        return this.boundary;
    }

    public String getContentType()
    {
        return this.contentType;
    }

    public String getContentTypeHeader()
    {
        return this.contentTypeHeader;
    }

    public String getEncoding()
    {
        String v0 = this.encoding;
        if (v0 == null) {
            v0 = "US-ASCII";
        }
        return v0;
    }

    public boolean isMultipart()
    {
        return "multipart/form-data".equalsIgnoreCase(this.contentType);
    }

    public fi.iki.elonen.NanoHTTPD$ContentType tryUTF8()
    {
        if (this.encoding != null) {
            return this;
        } else {
            return new fi.iki.elonen.NanoHTTPD$ContentType(new StringBuilder().append(this.contentTypeHeader).append("; charset=UTF-8").toString());
        }
    }
}
