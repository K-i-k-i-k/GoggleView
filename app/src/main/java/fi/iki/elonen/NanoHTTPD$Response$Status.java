package fi.iki.elonen;
public final enum class NanoHTTPD$Response$Status extends java.lang.Enum implements fi.iki.elonen.NanoHTTPD$Response$IStatus {
    private static final synthetic fi.iki.elonen.NanoHTTPD$Response$Status[] $VALUES;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status ACCEPTED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status BAD_REQUEST;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status CONFLICT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status CREATED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status EXPECTATION_FAILED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status FORBIDDEN;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status FOUND;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status GONE;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status INTERNAL_ERROR;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status LENGTH_REQUIRED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status METHOD_NOT_ALLOWED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status MULTI_STATUS;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status NOT_ACCEPTABLE;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status NOT_FOUND;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status NOT_IMPLEMENTED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status NOT_MODIFIED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status NO_CONTENT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status OK;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status PARTIAL_CONTENT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status PAYLOAD_TOO_LARGE;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status PRECONDITION_FAILED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status RANGE_NOT_SATISFIABLE;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status REDIRECT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status REDIRECT_SEE_OTHER;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status REQUEST_TIMEOUT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status SERVICE_UNAVAILABLE;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status SWITCH_PROTOCOL;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status TEMPORARY_REDIRECT;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status TOO_MANY_REQUESTS;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status UNAUTHORIZED;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status UNSUPPORTED_HTTP_VERSION;
    public static final enum fi.iki.elonen.NanoHTTPD$Response$Status UNSUPPORTED_MEDIA_TYPE;
    private final String description;
    private final int requestStatus;

    static NanoHTTPD$Response$Status()
    {
        fi.iki.elonen.NanoHTTPD$Response$Status v1_28 = new fi.iki.elonen.NanoHTTPD$Response$Status("SWITCH_PROTOCOL", 0, 101, "Switching Protocols");
        fi.iki.elonen.NanoHTTPD$Response$Status.SWITCH_PROTOCOL = v1_28;
        fi.iki.elonen.NanoHTTPD$Response$Status.OK = new fi.iki.elonen.NanoHTTPD$Response$Status("OK", 1, 200, "OK");
        fi.iki.elonen.NanoHTTPD$Response$Status v3_11 = new fi.iki.elonen.NanoHTTPD$Response$Status("CREATED", 2, 201, "Created");
        fi.iki.elonen.NanoHTTPD$Response$Status.CREATED = v3_11;
        fi.iki.elonen.NanoHTTPD$Response$Status v4_20 = new fi.iki.elonen.NanoHTTPD$Response$Status("ACCEPTED", 3, 202, "Accepted");
        fi.iki.elonen.NanoHTTPD$Response$Status.ACCEPTED = v4_20;
        fi.iki.elonen.NanoHTTPD$Response$Status.NO_CONTENT = new fi.iki.elonen.NanoHTTPD$Response$Status("NO_CONTENT", 4, 204, "No Content");
        fi.iki.elonen.NanoHTTPD$Response$Status.PARTIAL_CONTENT = new fi.iki.elonen.NanoHTTPD$Response$Status("PARTIAL_CONTENT", 5, 206, "Partial Content");
        fi.iki.elonen.NanoHTTPD$Response$Status.MULTI_STATUS = new fi.iki.elonen.NanoHTTPD$Response$Status("MULTI_STATUS", 6, 207, "Multi-Status");
        fi.iki.elonen.NanoHTTPD$Response$Status.REDIRECT = new fi.iki.elonen.NanoHTTPD$Response$Status("REDIRECT", 7, 301, "Moved Permanently");
        fi.iki.elonen.NanoHTTPD$Response$Status.FOUND = new fi.iki.elonen.NanoHTTPD$Response$Status("FOUND", 8, 302, "Found");
        fi.iki.elonen.NanoHTTPD$Response$Status.REDIRECT_SEE_OTHER = new fi.iki.elonen.NanoHTTPD$Response$Status("REDIRECT_SEE_OTHER", 9, 303, "See Other");
        fi.iki.elonen.NanoHTTPD$Response$Status.NOT_MODIFIED = new fi.iki.elonen.NanoHTTPD$Response$Status("NOT_MODIFIED", 10, 304, "Not Modified");
        fi.iki.elonen.NanoHTTPD$Response$Status.TEMPORARY_REDIRECT = new fi.iki.elonen.NanoHTTPD$Response$Status("TEMPORARY_REDIRECT", 11, 307, "Temporary Redirect");
        fi.iki.elonen.NanoHTTPD$Response$Status v16 = v1_28;
        fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST = new fi.iki.elonen.NanoHTTPD$Response$Status("BAD_REQUEST", 12, 400, "Bad Request");
        fi.iki.elonen.NanoHTTPD$Response$Status.UNAUTHORIZED = new fi.iki.elonen.NanoHTTPD$Response$Status("UNAUTHORIZED", 13, 401, "Unauthorized");
        fi.iki.elonen.NanoHTTPD$Response$Status v18 = v3_11;
        fi.iki.elonen.NanoHTTPD$Response$Status.FORBIDDEN = new fi.iki.elonen.NanoHTTPD$Response$Status("FORBIDDEN", 14, 403, "Forbidden");
        fi.iki.elonen.NanoHTTPD$Response$Status v19 = v4_20;
        fi.iki.elonen.NanoHTTPD$Response$Status.NOT_FOUND = new fi.iki.elonen.NanoHTTPD$Response$Status("NOT_FOUND", 15, 404, "Not Found");
        fi.iki.elonen.NanoHTTPD$Response$Status v1_4 = new fi.iki.elonen.NanoHTTPD$Response$Status("METHOD_NOT_ALLOWED", 16, 405, "Method Not Allowed");
        fi.iki.elonen.NanoHTTPD$Response$Status.METHOD_NOT_ALLOWED = v1_4;
        fi.iki.elonen.NanoHTTPD$Response$Status v21 = v1_4;
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_6 = new fi.iki.elonen.NanoHTTPD$Response$Status("NOT_ACCEPTABLE", 17, 406, "Not Acceptable");
        fi.iki.elonen.NanoHTTPD$Response$Status.NOT_ACCEPTABLE = v0_6;
        fi.iki.elonen.NanoHTTPD$Response$Status v22 = v0_6;
        fi.iki.elonen.NanoHTTPD$Response$Status.REQUEST_TIMEOUT = new fi.iki.elonen.NanoHTTPD$Response$Status("REQUEST_TIMEOUT", 18, 408, "Request Timeout");
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_10 = new fi.iki.elonen.NanoHTTPD$Response$Status("CONFLICT", 19, 409, "Conflict");
        fi.iki.elonen.NanoHTTPD$Response$Status.CONFLICT = v0_10;
        fi.iki.elonen.NanoHTTPD$Response$Status v24 = v0_10;
        fi.iki.elonen.NanoHTTPD$Response$Status v1_10 = new fi.iki.elonen.NanoHTTPD$Response$Status("GONE", 20, 410, "Gone");
        fi.iki.elonen.NanoHTTPD$Response$Status.GONE = v1_10;
        fi.iki.elonen.NanoHTTPD$Response$Status v25 = v1_10;
        fi.iki.elonen.NanoHTTPD$Response$Status.LENGTH_REQUIRED = new fi.iki.elonen.NanoHTTPD$Response$Status("LENGTH_REQUIRED", 21, 411, "Length Required");
        fi.iki.elonen.NanoHTTPD$Response$Status v1_13 = new fi.iki.elonen.NanoHTTPD$Response$Status("PRECONDITION_FAILED", 22, 412, "Precondition Failed");
        fi.iki.elonen.NanoHTTPD$Response$Status.PRECONDITION_FAILED = v1_13;
        fi.iki.elonen.NanoHTTPD$Response$Status v27 = v1_13;
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_16 = new fi.iki.elonen.NanoHTTPD$Response$Status("PAYLOAD_TOO_LARGE", 23, 413, "Payload Too Large");
        fi.iki.elonen.NanoHTTPD$Response$Status.PAYLOAD_TOO_LARGE = v0_16;
        fi.iki.elonen.NanoHTTPD$Response$Status v28 = v0_16;
        fi.iki.elonen.NanoHTTPD$Response$Status.UNSUPPORTED_MEDIA_TYPE = new fi.iki.elonen.NanoHTTPD$Response$Status("UNSUPPORTED_MEDIA_TYPE", 24, 415, "Unsupported Media Type");
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_19 = new fi.iki.elonen.NanoHTTPD$Response$Status("RANGE_NOT_SATISFIABLE", 25, 416, "Requested Range Not Satisfiable");
        fi.iki.elonen.NanoHTTPD$Response$Status.RANGE_NOT_SATISFIABLE = v0_19;
        fi.iki.elonen.NanoHTTPD$Response$Status v30 = v0_19;
        fi.iki.elonen.NanoHTTPD$Response$Status v1_19 = new fi.iki.elonen.NanoHTTPD$Response$Status("EXPECTATION_FAILED", 26, 417, "Expectation Failed");
        fi.iki.elonen.NanoHTTPD$Response$Status.EXPECTATION_FAILED = v1_19;
        fi.iki.elonen.NanoHTTPD$Response$Status v31 = v1_19;
        fi.iki.elonen.NanoHTTPD$Response$Status.TOO_MANY_REQUESTS = new fi.iki.elonen.NanoHTTPD$Response$Status("TOO_MANY_REQUESTS", 27, 429, "Too Many Requests");
        fi.iki.elonen.NanoHTTPD$Response$Status v1_22 = new fi.iki.elonen.NanoHTTPD$Response$Status("INTERNAL_ERROR", 28, 500, "Internal Server Error");
        fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR = v1_22;
        fi.iki.elonen.NanoHTTPD$Response$Status v33 = v1_22;
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_26 = new fi.iki.elonen.NanoHTTPD$Response$Status("NOT_IMPLEMENTED", 29, 501, "Not Implemented");
        fi.iki.elonen.NanoHTTPD$Response$Status.NOT_IMPLEMENTED = v0_26;
        fi.iki.elonen.NanoHTTPD$Response$Status v34 = v0_26;
        fi.iki.elonen.NanoHTTPD$Response$Status.SERVICE_UNAVAILABLE = new fi.iki.elonen.NanoHTTPD$Response$Status("SERVICE_UNAVAILABLE", 30, 503, "Service Unavailable");
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0_29 = new fi.iki.elonen.NanoHTTPD$Response$Status("UNSUPPORTED_HTTP_VERSION", 31, 505, "HTTP Version Not Supported");
        fi.iki.elonen.NanoHTTPD$Response$Status.UNSUPPORTED_HTTP_VERSION = v0_29;
        fi.iki.elonen.NanoHTTPD$Response$Status v3 = v18;
        fi.iki.elonen.NanoHTTPD$Response$Status v4 = v19;
        fi.iki.elonen.NanoHTTPD$Response$Status v17 = v21;
        v18 = v22;
        fi.iki.elonen.NanoHTTPD$Response$Status v20 = v24;
        v21 = v25;
        fi.iki.elonen.NanoHTTPD$Response$Status v23 = v27;
        v24 = v28;
        fi.iki.elonen.NanoHTTPD$Response$Status v26 = v30;
        v27 = v31;
        fi.iki.elonen.NanoHTTPD$Response$Status v29 = v33;
        v30 = v34;
        fi.iki.elonen.NanoHTTPD$Response$Status.$VALUES = new fi.iki.elonen.NanoHTTPD$Response$Status[] {v16, v0_29});
        return;
    }

    private NanoHTTPD$Response$Status(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.requestStatus = p3;
        super.description = p4;
        return;
    }

    public static fi.iki.elonen.NanoHTTPD$Response$Status lookup(int p5)
    {
        fi.iki.elonen.NanoHTTPD$Response$Status[] v0 = fi.iki.elonen.NanoHTTPD$Response$Status.values();
        int v2 = 0;
        while (v2 < v0.length) {
            fi.iki.elonen.NanoHTTPD$Response$Status v3 = v0[v2];
            if (v3.getRequestStatus() != p5) {
                v2++;
            } else {
                return v3;
            }
        }
        return 0;
    }

    public static fi.iki.elonen.NanoHTTPD$Response$Status valueOf(String p1)
    {
        return ((fi.iki.elonen.NanoHTTPD$Response$Status) Enum.valueOf(fi.iki.elonen.NanoHTTPD$Response$Status, p1));
    }

    public static fi.iki.elonen.NanoHTTPD$Response$Status[] values()
    {
        return ((fi.iki.elonen.NanoHTTPD$Response$Status[]) fi.iki.elonen.NanoHTTPD$Response$Status.$VALUES.clone());
    }

    public String getDescription()
    {
        return new StringBuilder("").append(this.requestStatus).append(" ").append(this.description).toString();
    }

    public int getRequestStatus()
    {
        return this.requestStatus;
    }
}
