package fi.iki.elonen;
public class NanoHTTPD$HTTPSession implements fi.iki.elonen.NanoHTTPD$IHTTPSession {
    public static final int BUFSIZE = 8192;
    public static final int MAX_HEADER_SIZE = 1024;
    private static final int MEMORY_STORE_LIMIT = 1024;
    private static final int REQUEST_BUFFER_LEN = 512;
    private fi.iki.elonen.NanoHTTPD$CookieHandler cookies;
    private java.util.Map headers;
    private final java.io.BufferedInputStream inputStream;
    private fi.iki.elonen.NanoHTTPD$Method method;
    private final java.io.OutputStream outputStream;
    private java.util.Map parms;
    private String protocolVersion;
    private String queryParameterString;
    private String remoteHostname;
    private String remoteIp;
    private int rlen;
    private int splitbyte;
    private final fi.iki.elonen.NanoHTTPD$TempFileManager tempFileManager;
    final synthetic fi.iki.elonen.NanoHTTPD this$0;
    private String uri;

    public NanoHTTPD$HTTPSession(fi.iki.elonen.NanoHTTPD p1, fi.iki.elonen.NanoHTTPD$TempFileManager p2, java.io.InputStream p3, java.io.OutputStream p4)
    {
        this.this$0 = p1;
        this.tempFileManager = p2;
        this.inputStream = new java.io.BufferedInputStream(p3, 8192);
        this.outputStream = p4;
        return;
    }

    public NanoHTTPD$HTTPSession(fi.iki.elonen.NanoHTTPD p1, fi.iki.elonen.NanoHTTPD$TempFileManager p2, java.io.InputStream p3, java.io.OutputStream p4, java.net.InetAddress p5)
    {
        java.util.HashMap v1_3;
        this.this$0 = p1;
        this.tempFileManager = p2;
        this.inputStream = new java.io.BufferedInputStream(p3, 8192);
        this.outputStream = p4;
        if ((!p5.isLoopbackAddress()) && (!p5.isAnyLocalAddress())) {
            v1_3 = p5.getHostAddress().toString();
        } else {
            v1_3 = "127.0.0.1";
        }
        java.util.HashMap v1_7;
        this.remoteIp = v1_3;
        if ((!p5.isLoopbackAddress()) && (!p5.isAnyLocalAddress())) {
            v1_7 = p5.getHostName().toString();
        } else {
            v1_7 = "localhost";
        }
        this.remoteHostname = v1_7;
        this.headers = new java.util.HashMap();
        return;
    }

    private void decodeHeader(java.io.BufferedReader p6, java.util.Map p7, java.util.Map p8, java.util.Map p9)
    {
        try {
            String v0_0 = p6.readLine();
        } catch (String v6_6) {
            throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, new StringBuilder("SERVER INTERNAL ERROR: IOException: ").append(v6_6.getMessage()).toString(), v6_6);
        }
        if (v0_0 != null) {
            int v1_1 = new java.util.StringTokenizer(v0_0);
            if (!v1_1.hasMoreTokens()) {
                throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            } else {
                p7.put("method", v1_1.nextToken());
                if (!v1_1.hasMoreTokens()) {
                    throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                } else {
                    String v8_3;
                    String v0_3 = v1_1.nextToken();
                    String v2_2 = v0_3.indexOf(63);
                    if (v2_2 < null) {
                        v8_3 = fi.iki.elonen.NanoHTTPD.decodePercent(v0_3);
                    } else {
                        this.decodeParms(v0_3.substring((v2_2 + 1)), p8);
                        v8_3 = fi.iki.elonen.NanoHTTPD.decodePercent(v0_3.substring(0, v2_2));
                    }
                    if (!v1_1.hasMoreTokens()) {
                        this.protocolVersion = "HTTP/1.1";
                        fi.iki.elonen.NanoHTTPD.access$200().log(java.util.logging.Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                    } else {
                        this.protocolVersion = v1_1.nextToken();
                    }
                    String v0_8 = p6.readLine();
                    while ((v0_8 != null) && (!v0_8.trim().isEmpty())) {
                        int v1_6 = v0_8.indexOf(58);
                        if (v1_6 >= 0) {
                            p9.put(v0_8.substring(0, v1_6).trim().toLowerCase(java.util.Locale.US), v0_8.substring((v1_6 + 1)).trim());
                        }
                        v0_8 = p6.readLine();
                    }
                    p7.put("uri", v8_3);
                    return;
                }
            }
        } else {
            return;
        }
    }

    private void decodeMultipartFormData(fi.iki.elonen.NanoHTTPD$ContentType p21, java.nio.ByteBuffer p22, java.util.Map p23, java.util.Map p24)
    {
        try {
            int[] v4_2 = this.getBoundaryPositions(p22, p21.getBoundary().getBytes());
            String v6_2 = 2;
        } catch (fi.iki.elonen.NanoHTTPD$ResponseException v0_5) {
            throw v0_5;
        } catch (fi.iki.elonen.NanoHTTPD$ResponseException v0_3) {
            throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, v0_3.toString());
        }
        if (v4_2.length < 2) {
            throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
        } else {
            int v5_3 = 1024;
            byte[] v7 = new byte[1024];
            int v8_0 = 0;
            int v9 = 0;
            int v10_0 = 0;
            while(true) {
                StringBuilder v12_1 = 1;
                if (v9 >= (v4_2.length - 1)) {
                    return;
                } else {
                    StringBuilder v11_14;
                    p22.position(v4_2[v9]);
                    if (p22.remaining() >= v5_3) {
                        v11_14 = v5_3;
                    } else {
                        v11_14 = p22.remaining();
                    }
                    p22.get(v7, v8_0, v11_14);
                    java.io.BufferedReader v13_1 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.ByteArrayInputStream(v7, v8_0, v11_14), java.nio.charset.Charset.forName(p21.getEncoding())), v11_14);
                    int v5_10 = v13_1.readLine();
                    if ((v5_10 == 0) || (!v5_10.contains(p21.getBoundary()))) {
                        break;
                    }
                    int v5_8 = v13_1.readLine();
                    String v14_1 = 0;
                    int v17 = v6_2;
                    int v15_1 = 0;
                    String v16_0 = 0;
                    while ((v5_8 != 0) && (v5_8.trim().length() > 0)) {
                        int v8_2 = fi.iki.elonen.NanoHTTPD.access$300().matcher(v5_8);
                        if (v8_2.matches()) {
                            String v6_8 = fi.iki.elonen.NanoHTTPD.access$400().matcher(v8_2.group(v6_2));
                            while (v6_8.find()) {
                                int v8_5 = v6_8.group(v12_1);
                                if (!"name".equalsIgnoreCase(v8_5)) {
                                    if ("filename".equalsIgnoreCase(v8_5)) {
                                        int v8_7 = v6_8.group(2);
                                        if (!v8_7.isEmpty()) {
                                            if (v10_0 <= 0) {
                                                v10_0++;
                                            } else {
                                                v14_1 = new StringBuilder().append(v14_1).append(String.valueOf(v10_0)).toString();
                                                v10_0++;
                                            }
                                        }
                                        v15_1 = v8_7;
                                    }
                                } else {
                                    v14_1 = v6_8.group(2);
                                }
                                v12_1 = 1;
                            }
                        }
                        StringBuilder v12_0;
                        int v5_5 = fi.iki.elonen.NanoHTTPD.access$500().matcher(v5_8);
                        if (!v5_5.matches()) {
                            v12_0 = 2;
                        } else {
                            v12_0 = 2;
                            v16_0 = v5_5.group(2).trim();
                        }
                        v5_8 = v13_1.readLine();
                        v17++;
                        v6_2 = v12_0;
                        v12_1 = 1;
                    }
                    StringBuilder v12_11 = v6_2;
                    int v5_4 = 0;
                    while(true) {
                        String v6_11 = (v17 - 1);
                        if (v17 <= 0) {
                            break;
                        }
                        v5_4 = this.scipOverNewLine(v7, v5_4);
                        v17 = v6_11;
                    }
                    if (v5_4 >= (v11_14 - 4)) {
                        throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    } else {
                        String v6_13 = (v4_2[v9] + v5_4);
                        v9++;
                        int v5_13 = (v4_2[v9] - 4);
                        p22.position(v6_13);
                        int v8_10 = ((java.util.List) p23.get(v14_1));
                        if (v8_10 == 0) {
                            v8_10 = new java.util.ArrayList();
                            p23.put(v14_1, v8_10);
                        }
                        if (v16_0 != null) {
                            int v5_15 = this.saveTmpFile(p22, v6_13, (v5_13 - v6_13), v15_1);
                            if (p24.containsKey(v14_1)) {
                                String v6_1 = v12_11;
                                while (p24.containsKey(new StringBuilder().append(v14_1).append(v6_1).toString())) {
                                    v6_1++;
                                }
                                p24.put(new StringBuilder().append(v14_1).append(v6_1).toString(), v5_15);
                            } else {
                                p24.put(v14_1, v5_15);
                            }
                            v8_10.add(v15_1);
                        } else {
                            int v5_2 = new byte[(v5_13 - v6_13)];
                            p22.get(v5_2);
                            v8_10.add(new String(v5_2, p21.getEncoding()));
                        }
                        v6_2 = v12_11;
                        v5_3 = 1024;
                        v8_0 = 0;
                    }
                }
            }
            throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
        }
    }

    private void decodeParms(String p5, java.util.Map p6)
    {
        if (p5 != null) {
            this.queryParameterString = p5;
            java.util.StringTokenizer v1_1 = new java.util.StringTokenizer(p5, "&");
            while (v1_1.hasMoreTokens()) {
                String v5_3;
                String v3_0;
                String v5_1 = v1_1.nextToken();
                java.util.ArrayList v2_1 = v5_1.indexOf(61);
                if (v2_1 < null) {
                    v3_0 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1).trim();
                    v5_3 = "";
                } else {
                    v3_0 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1.substring(0, v2_1)).trim();
                    v5_3 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1.substring((v2_1 + 1)));
                }
                java.util.ArrayList v2_4 = ((java.util.List) p6.get(v3_0));
                if (v2_4 == null) {
                    v2_4 = new java.util.ArrayList();
                    p6.put(v3_0, v2_4);
                }
                v2_4.add(v5_3);
            }
            return;
        } else {
            this.queryParameterString = "";
            return;
        }
    }

    private int findHeaderEnd(byte[] p9, int p10)
    {
        int v1_0 = 0;
        while(true) {
            int v2 = (v1_0 + 1);
            if (v2 >= p10) {
                return 0;
            } else {
                byte v3_1 = p9[v1_0];
                if ((v3_1 == 13) && (p9[v2] == 10)) {
                    int v6_0 = (v1_0 + 3);
                    if ((v6_0 < p10) && ((p9[(v1_0 + 2)] == 13) && (p9[v6_0] == 10))) {
                        break;
                    }
                }
                if ((v3_1 != 10) || (p9[v2] != 10)) {
                    v1_0 = v2;
                } else {
                    return (v1_0 + 2);
                }
            }
        }
        return (v1_0 + 4);
    }

    private int[] getBoundaryPositions(java.nio.ByteBuffer p11, byte[] p12)
    {
        int[] v1_0 = new int[0];
        if (p11.remaining() >= p12.length) {
            int v4_1;
            int v2_2 = (p12.length + 4096);
            byte[] v3_1 = new byte[v2_2];
            if (p11.remaining() >= v2_2) {
                v4_1 = v2_2;
            } else {
                v4_1 = p11.remaining();
            }
            p11.get(v3_1, 0, v4_1);
            int v4_2 = (v4_1 - p12.length);
            int v5_1 = 0;
            while(true) {
                int v6_0 = 0;
                if (v6_0 >= v4_2) {
                    break;
                }
                int v7 = 0;
                while ((v7 < p12.length) && (v3_1[(v6_0 + v7)] == p12[v7])) {
                    if (v7 == (p12.length - 1)) {
                        int[] v8_7 = new int[(v1_0.length + 1)];
                        System.arraycopy(v1_0, 0, v8_7, 0, v1_0.length);
                        v8_7[v1_0.length] = (v5_1 + v6_0);
                        v1_0 = v8_7;
                    }
                    v7++;
                }
                v6_0++;
                while (v6_0 < v4_2) {
                }
            }
            v5_1 += v4_2;
            System.arraycopy(v3_1, (v2_2 - p12.length), v3_1, 0, p12.length);
            v4_2 = (v2_2 - p12.length);
            if (p11.remaining() < v4_2) {
                v4_2 = p11.remaining();
            }
            p11.get(v3_1, p12.length, v4_2);
            if (v4_2 > 0) {
            } else {
                return v1_0;
            }
        } else {
            return v1_0;
        }
    }

    private java.io.RandomAccessFile getTmpBucket()
    {
        try {
            return new java.io.RandomAccessFile(this.tempFileManager.createTempFile(0).getName(), "rw");
        } catch (Exception v0_1) {
            throw new Error(v0_1);
        }
    }

    private String saveTmpFile(java.nio.ByteBuffer p4, int p5, int p6, String p7)
    {
        if (p6 <= 0) {
            return "";
        } else {
            java.io.FileOutputStream v0_1 = 0;
            try {
                fi.iki.elonen.NanoHTTPD$TempFile v7_1 = this.tempFileManager.createTempFile(p7);
                Throwable v4_6 = p4.duplicate();
                java.io.FileOutputStream v1_0 = new java.io.FileOutputStream(v7_1.getName());
                try {
                    java.io.FileOutputStream v0_0 = v1_0.getChannel();
                    v4_6.position(p5).limit((p5 + p6));
                    v0_0.write(v4_6.slice());
                    Throwable v4_4 = v7_1.getName();
                    fi.iki.elonen.NanoHTTPD.access$000(v1_0);
                    return v4_4;
                } catch (Throwable v4_2) {
                    v0_1 = v1_0;
                    throw new Error(v4_2);
                } catch (Throwable v4_5) {
                    v0_1 = v1_0;
                    fi.iki.elonen.NanoHTTPD.access$000(v0_1);
                    throw v4_5;
                }
            } catch (Throwable v4_2) {
            } catch (Throwable v4_5) {
            }
            v0_0 = v1_0.getChannel();
            v4_6.position(p5).limit((p5 + p6));
            v0_0.write(v4_6.slice());
            v4_4 = v7_1.getName();
            fi.iki.elonen.NanoHTTPD.access$000(v1_0);
            return v4_4;
        }
    }

    private int scipOverNewLine(byte[] p3, int p4)
    {
        while (p3[p4] != 10) {
            p4++;
        }
        return (p4 + 1);
    }

    public void execute()
    {
        fi.iki.elonen.NanoHTTPD$Response v4 = 0;
        try {
            String v5_6 = new byte[8192];
            String v6_0 = 0;
            this.splitbyte = 0;
            this.rlen = 0;
            this.inputStream.mark(8192);
        } catch (fi.iki.elonen.NanoHTTPD$TempFileManager v0_26) {
            fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, "text/plain", new StringBuilder().append("SERVER INTERNAL ERROR: IOException: ").append(v0_26.getMessage()).toString()).send(this.outputStream);
            fi.iki.elonen.NanoHTTPD.access$000(this.outputStream);
            fi.iki.elonen.NanoHTTPD.access$000(v4);
            this.tempFileManager.clear();
            return;
        } catch (fi.iki.elonen.NanoHTTPD$TempFileManager v0_21) {
            fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(v0_21.getStatus(), "text/plain", v0_21.getMessage()).send(this.outputStream);
            fi.iki.elonen.NanoHTTPD.access$000(this.outputStream);
        } catch (fi.iki.elonen.NanoHTTPD$TempFileManager v0_44) {
            fi.iki.elonen.NanoHTTPD.access$000(v4);
            this.tempFileManager.clear();
            throw v0_44;
        }
        boolean v3_4 = this.inputStream.read(v5_6, 0, 8192);
        if (v3_4 == -1) {
            fi.iki.elonen.NanoHTTPD.access$000(this.inputStream);
            fi.iki.elonen.NanoHTTPD.access$000(this.outputStream);
            throw new java.net.SocketException("NanoHttpd Shutdown");
        }
        while (v3_4) {
            String v7_9 = (this.rlen + v3_4);
            this.rlen = v7_9;
            boolean v3_20 = this.findHeaderEnd(v5_6, v7_9);
            this.splitbyte = v3_20;
            if (v3_20) {
                String v7_10 = this.rlen;
                v3_4 = this.inputStream.read(v5_6, v7_10, (8192 - v7_10));
            } else {
                break;
            }
        }
        if (this.splitbyte < this.rlen) {
            this.inputStream.reset();
            this.inputStream.skip(((long) this.splitbyte));
        }
        this.parms = new java.util.HashMap();
        boolean v3_27 = this.headers;
        if (v3_27) {
            v3_27.clear();
        } else {
            this.headers = new java.util.HashMap();
        }
        boolean v3_31 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.ByteArrayInputStream(v5_6, 0, this.rlen)));
        String v5_8 = new java.util.HashMap();
        this.decodeHeader(v3_31, v5_8, this.parms, this.headers);
        boolean v3_32 = this.remoteIp;
        if (v3_32) {
            this.headers.put("remote-addr", v3_32);
            this.headers.put("http-client-ip", this.remoteIp);
        }
        boolean v3_36 = fi.iki.elonen.NanoHTTPD$Method.lookup(((String) v5_8.get("method")));
        this.method = v3_36;
        if (!v3_36) {
            throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, new StringBuilder().append("BAD REQUEST: Syntax error. HTTP verb ").append(((String) v5_8.get("method"))).append(" unhandled.").toString());
        } else {
            fi.iki.elonen.NanoHTTPD$TempFileManager v0_14;
            this.uri = ((String) v5_8.get("uri"));
            this.cookies = new fi.iki.elonen.NanoHTTPD$CookieHandler(this.this$0, this.headers);
            fi.iki.elonen.NanoHTTPD$TempFileManager v0_12 = ((String) this.headers.get("connection"));
            if ((!"HTTP/1.1".equals(this.protocolVersion)) || ((v0_12 != null) && (v0_12.matches("(?i).*close.*")))) {
                v0_14 = 0;
            } else {
                v0_14 = 1;
            }
            v4 = this.this$0.serve(this);
            if (v4 == null) {
                throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
            } else {
                boolean v3_10 = ((String) this.headers.get("accept-encoding"));
                this.cookies.unloadQueue(v4);
                v4.setRequestMethod(this.method);
                if ((this.this$0.useGzipWhenAccepted(v4)) && ((v3_10) && (v3_10.contains("gzip")))) {
                    v6_0 = 1;
                }
                v4.setGzipEncoding(v6_0);
                v4.setKeepAlive(v0_14);
                v4.send(this.outputStream);
                if ((v0_14 == null) || (v4.isCloseConnection())) {
                    throw new java.net.SocketException("NanoHttpd Shutdown");
                } else {
                    fi.iki.elonen.NanoHTTPD.access$000(v4);
                    this.tempFileManager.clear();
                    return;
                }
            }
        }
    }

    public long getBodySize()
    {
        if (!this.headers.containsKey("content-length")) {
            long v0_7 = this.splitbyte;
            int v1_2 = this.rlen;
            if (v0_7 >= v1_2) {
                return 0;
            } else {
                return ((long) (v1_2 - v0_7));
            }
        } else {
            return Long.parseLong(((String) this.headers.get("content-length")));
        }
    }

    public fi.iki.elonen.NanoHTTPD$CookieHandler getCookies()
    {
        return this.cookies;
    }

    public final java.util.Map getHeaders()
    {
        return this.headers;
    }

    public final java.io.InputStream getInputStream()
    {
        return this.inputStream;
    }

    public final fi.iki.elonen.NanoHTTPD$Method getMethod()
    {
        return this.method;
    }

    public final java.util.Map getParameters()
    {
        return this.parms;
    }

    public final java.util.Map getParms()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        java.util.Iterator v1_2 = this.parms.keySet().iterator();
        while (v1_2.hasNext()) {
            String v2_1 = ((String) v1_2.next());
            v0_1.put(v2_1, ((java.util.List) this.parms.get(v2_1)).get(0));
        }
        return v0_1;
    }

    public String getQueryParameterString()
    {
        return this.queryParameterString;
    }

    public String getRemoteHostName()
    {
        return this.remoteHostname;
    }

    public String getRemoteIpAddress()
    {
        return this.remoteIp;
    }

    public final String getUri()
    {
        return this.uri;
    }

    public void parseBody(java.util.Map p20)
    {
        String v2_0 = 0;
        try {
            java.io.RandomAccessFile v6_2;
            java.io.RandomAccessFile v7;
            int v5_0;
            String v3_0 = this.getBodySize();
        } catch (java.util.Map v0_1) {
            fi.iki.elonen.NanoHTTPD.access$000(v2_0);
            throw v0_1;
        }
        if (v3_0 >= 1024) {
            v6_2 = this.getTmpBucket();
            v5_0 = 0;
            v7 = v6_2;
        } else {
            v5_0 = new java.io.ByteArrayOutputStream();
            v7 = new java.io.DataOutputStream(v5_0);
            v6_2 = 0;
        }
        try {
            byte[] v8_1 = new byte[512];
        } catch (java.util.Map v0_1) {
            v2_0 = v6_2;
        }
        while ((this.rlen >= 0) && (v3_0 > 0)) {
            int v9_1 = this.inputStream.read(v8_1, 0, ((int) Math.min(v3_0, 512)));
            this.rlen = v9_1;
            v3_0 -= ((long) v9_1);
            if (v9_1 > 0) {
                v7.write(v8_1, 0, v9_1);
            }
        }
        String v3_1;
        if (v5_0 == 0) {
            v3_1 = v6_2.getChannel().map(java.nio.channels.FileChannel$MapMode.READ_ONLY, 0, v6_2.length());
            v6_2.seek(0);
        } else {
            v3_1 = java.nio.ByteBuffer.wrap(v5_0.toByteArray(), 0, v5_0.size());
        }
        if (!fi.iki.elonen.NanoHTTPD$Method.POST.equals(this.method)) {
            if (fi.iki.elonen.NanoHTTPD$Method.PUT.equals(this.method)) {
                p20.put("content", this.saveTmpFile(v3_1, 0, v3_1.limit(), 0));
            }
        } else {
            String v2_3 = new fi.iki.elonen.NanoHTTPD$ContentType(((String) this.headers.get("content-type")));
            if (!v2_3.isMultipart()) {
                java.util.Map v4_12 = new byte[v3_1.remaining()];
                v3_1.get(v4_12);
                String v3_5 = new String(v4_12, v2_3.getEncoding()).trim();
                if (!"application/x-www-form-urlencoded".equalsIgnoreCase(v2_3.getContentType())) {
                    if (v3_5.length() != 0) {
                        p20.put("postData", v3_5);
                    }
                } else {
                    this.decodeParms(v3_5, this.parms);
                }
            } else {
                if (v2_3.getBoundary() == null) {
                    throw new fi.iki.elonen.NanoHTTPD$ResponseException(fi.iki.elonen.NanoHTTPD$Response$Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                } else {
                    this.decodeMultipartFormData(v2_3, v3_1, this.parms, p20);
                }
            }
        }
        fi.iki.elonen.NanoHTTPD.access$000(v6_2);
        return;
    }
}
