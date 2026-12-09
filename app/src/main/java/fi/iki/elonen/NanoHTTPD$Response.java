package fi.iki.elonen;
public class NanoHTTPD$Response implements java.io.Closeable {
    private boolean chunkedTransfer;
    private long contentLength;
    private java.io.InputStream data;
    private boolean encodeAsGzip;
    private final java.util.Map header;
    private boolean keepAlive;
    private final java.util.Map lowerCaseHeader;
    private String mimeType;
    private fi.iki.elonen.NanoHTTPD$Method requestMethod;
    private fi.iki.elonen.NanoHTTPD$Response$IStatus status;

    protected NanoHTTPD$Response(fi.iki.elonen.NanoHTTPD$Response$IStatus p2, String p3, java.io.InputStream p4, long p5)
    {
        this.header = new fi.iki.elonen.NanoHTTPD$Response$1(this);
        this.lowerCaseHeader = new java.util.HashMap();
        this.status = p2;
        this.mimeType = p3;
        int v0_1 = 0;
        if (p4 != 0) {
            this.data = p4;
            this.contentLength = p5;
        } else {
            byte[] v5_1 = new byte[0];
            this.data = new java.io.ByteArrayInputStream(v5_1);
            this.contentLength = 0;
        }
        if (this.contentLength < 0) {
            v0_1 = 1;
        }
        this.chunkedTransfer = v0_1;
        this.keepAlive = 1;
        return;
    }

    static synthetic java.util.Map access$600(fi.iki.elonen.NanoHTTPD$Response p0)
    {
        return p0.lowerCaseHeader;
    }

    private void sendBody(java.io.OutputStream p9, long p10)
    {
        int v3_2;
        byte[] v2_1 = new byte[((int) 16384)];
        if (p10 != -1) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        while ((p10 > 0) || (v3_2 != 0)) {
            long v5_1;
            if (v3_2 == 0) {
                v5_1 = Math.min(p10, 16384);
            } else {
                v5_1 = 16384;
            }
            long v5_3 = this.data.read(v2_1, 0, ((int) v5_1));
            if (v5_3 <= 0) {
                break;
            }
            p9.write(v2_1, 0, v5_3);
            if (v3_2 == 0) {
                p10 -= ((long) v5_3);
            }
        }
        return;
    }

    private void sendBodyWithCorrectEncoding(java.io.OutputStream p3, long p4)
    {
        if (!this.encodeAsGzip) {
            this.sendBody(p3, p4);
            return;
        } else {
            java.util.zip.GZIPOutputStream v4_2 = new java.util.zip.GZIPOutputStream(p3);
            this.sendBody(v4_2, -1);
            v4_2.finish();
            return;
        }
    }

    private void sendBodyWithCorrectTransferAndEncoding(java.io.OutputStream p3, long p4)
    {
        if ((this.requestMethod == fi.iki.elonen.NanoHTTPD$Method.HEAD) || (!this.chunkedTransfer)) {
            this.sendBodyWithCorrectEncoding(p3, p4);
            return;
        } else {
            fi.iki.elonen.NanoHTTPD$Response$ChunkedOutputStream v4_2 = new fi.iki.elonen.NanoHTTPD$Response$ChunkedOutputStream(p3);
            this.sendBodyWithCorrectEncoding(v4_2, -1);
            v4_2.finish();
            return;
        }
    }

    public void addHeader(String p2, String p3)
    {
        this.header.put(p2, p3);
        return;
    }

    public void close()
    {
        java.io.InputStream v0 = this.data;
        if (v0 != null) {
            v0.close();
        }
        return;
    }

    public void closeConnection(boolean p3)
    {
        if (p3 == null) {
            this.header.remove("connection");
            return;
        } else {
            this.header.put("connection", "close");
            return;
        }
    }

    public java.io.InputStream getData()
    {
        return this.data;
    }

    public String getHeader(String p2)
    {
        return ((String) this.lowerCaseHeader.get(p2.toLowerCase()));
    }

    public String getMimeType()
    {
        return this.mimeType;
    }

    public fi.iki.elonen.NanoHTTPD$Method getRequestMethod()
    {
        return this.requestMethod;
    }

    public fi.iki.elonen.NanoHTTPD$Response$IStatus getStatus()
    {
        return this.status;
    }

    public boolean isCloseConnection()
    {
        return "close".equals(this.getHeader("connection"));
    }

    protected void printHeader(java.io.PrintWriter p1, String p2, String p3)
    {
        p1.append(p2).append(": ").append(p3).append("\r\n");
        return;
    }

    protected void send(java.io.OutputStream p7)
    {
        String v0_3 = new java.text.SimpleDateFormat("E, d MMM yyyy HH:mm:ss \'GMT\'", java.util.Locale.US);
        v0_3.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
        try {
            if (this.status == null) {
                throw new Error("sendResponse(): Status can\'t be null.");
            } else {
                java.io.PrintWriter v1_3 = new java.io.PrintWriter(new java.io.BufferedWriter(new java.io.OutputStreamWriter(p7, new fi.iki.elonen.NanoHTTPD$ContentType(this.mimeType).getEncoding())), 0);
                v1_3.append("HTTP/1.1 ").append(this.status.getDescription()).append(" \r\n");
                long v2_11 = this.mimeType;
                if (v2_11 != 0) {
                    this.printHeader(v1_3, "Content-Type", v2_11);
                }
                if (this.getHeader("date") == null) {
                    this.printHeader(v1_3, "Date", v0_3.format(new java.util.Date()));
                }
                String v0_7 = this.header.entrySet().iterator();
                while (v0_7.hasNext()) {
                    long v2_1 = ((java.util.Map$Entry) v0_7.next());
                    this.printHeader(v1_3, ((String) v2_1.getKey()), ((String) v2_1.getValue()));
                }
                if (this.getHeader("connection") == null) {
                    long v2_17;
                    if (!this.keepAlive) {
                        v2_17 = "close";
                    } else {
                        v2_17 = "keep-alive";
                    }
                    this.printHeader(v1_3, "Connection", v2_17);
                }
                if (this.getHeader("content-length") != null) {
                    this.encodeAsGzip = 0;
                }
                if (this.encodeAsGzip) {
                    this.printHeader(v1_3, "Content-Encoding", "gzip");
                    this.setChunkedTransfer(1);
                }
                long v2_19;
                if (this.data == null) {
                    v2_19 = 0;
                } else {
                    v2_19 = this.contentLength;
                }
                if ((this.requestMethod == fi.iki.elonen.NanoHTTPD$Method.HEAD) || (!this.chunkedTransfer)) {
                    if (!this.encodeAsGzip) {
                        v2_19 = this.sendContentLengthHeaderIfNotAlreadyPresent(v1_3, v2_19);
                    }
                } else {
                    this.printHeader(v1_3, "Transfer-Encoding", "chunked");
                }
                v1_3.append("\r\n");
                v1_3.flush();
                this.sendBodyWithCorrectTransferAndEncoding(p7, v2_19);
                p7.flush();
                fi.iki.elonen.NanoHTTPD.access$000(this.data);
                return;
            }
        } catch (java.io.InputStream v7_3) {
            fi.iki.elonen.NanoHTTPD.access$200().log(java.util.logging.Level.SEVERE, "Could not send response to the client", v7_3);
            return;
        }
    }

    protected long sendContentLengthHeaderIfNotAlreadyPresent(java.io.PrintWriter p5, long p6)
    {
        String v0_5 = this.getHeader("content-length");
        if (v0_5 != null) {
            try {
                p6 = Long.parseLong(v0_5);
            } catch (NumberFormatException) {
                fi.iki.elonen.NanoHTTPD.access$200().severe(new StringBuilder("content-length was no number ").append(v0_5).toString());
            }
        }
        p5.print(new StringBuilder("Content-Length: ").append(p6).append("\r\n").toString());
        return p6;
    }

    public void setChunkedTransfer(boolean p1)
    {
        this.chunkedTransfer = p1;
        return;
    }

    public void setData(java.io.InputStream p1)
    {
        this.data = p1;
        return;
    }

    public void setGzipEncoding(boolean p1)
    {
        this.encodeAsGzip = p1;
        return;
    }

    public void setKeepAlive(boolean p1)
    {
        this.keepAlive = p1;
        return;
    }

    public void setMimeType(String p1)
    {
        this.mimeType = p1;
        return;
    }

    public void setRequestMethod(fi.iki.elonen.NanoHTTPD$Method p1)
    {
        this.requestMethod = p1;
        return;
    }

    public void setStatus(fi.iki.elonen.NanoHTTPD$Response$IStatus p1)
    {
        this.status = p1;
        return;
    }
}
