package fi.iki.elonen;
public abstract class NanoHTTPD {
    private static final java.util.regex.Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = None;
    private static final String CONTENT_DISPOSITION_ATTRIBUTE_REGEX = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|"]([^"^']*)['|"]";
    private static final java.util.regex.Pattern CONTENT_DISPOSITION_PATTERN = None;
    private static final String CONTENT_DISPOSITION_REGEX = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";
    private static final java.util.regex.Pattern CONTENT_TYPE_PATTERN = None;
    private static final String CONTENT_TYPE_REGEX = "([ |\t]*content-type[ |\t]*:)(.*)";
    private static final java.util.logging.Logger LOG = None;
    public static final String MIME_HTML = "text/html";
    public static final String MIME_PLAINTEXT = "text/plain";
    protected static java.util.Map MIME_TYPES = None;
    private static final String QUERY_STRING_PARAMETER = "NanoHttpd.QUERY_STRING";
    public static final int SOCKET_READ_TIMEOUT = 5000;
    protected fi.iki.elonen.NanoHTTPD$AsyncRunner asyncRunner;
    private final String hostname;
    private final int myPort;
    private volatile java.net.ServerSocket myServerSocket;
    private Thread myThread;
    private fi.iki.elonen.NanoHTTPD$ServerSocketFactory serverSocketFactory;
    private fi.iki.elonen.NanoHTTPD$TempFileManagerFactory tempFileManagerFactory;

    static NanoHTTPD()
    {
        fi.iki.elonen.NanoHTTPD.CONTENT_DISPOSITION_PATTERN = java.util.regex.Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
        fi.iki.elonen.NanoHTTPD.CONTENT_TYPE_PATTERN = java.util.regex.Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
        fi.iki.elonen.NanoHTTPD.CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = java.util.regex.Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*[\'|\"]([^\"^\']*)[\'|\"]");
        fi.iki.elonen.NanoHTTPD.LOG = java.util.logging.Logger.getLogger(fi.iki.elonen.NanoHTTPD.getName());
        return;
    }

    public NanoHTTPD(int p2)
    {
        this(0, p2);
        return;
    }

    public NanoHTTPD(String p2, int p3)
    {
        this.serverSocketFactory = new fi.iki.elonen.NanoHTTPD$DefaultServerSocketFactory();
        this.hostname = p2;
        this.myPort = p3;
        this.setTempFileManagerFactory(new fi.iki.elonen.NanoHTTPD$DefaultTempFileManagerFactory(this, 0));
        this.setAsyncRunner(new fi.iki.elonen.NanoHTTPD$DefaultAsyncRunner());
        return;
    }

    static synthetic void access$000(Object p0)
    {
        fi.iki.elonen.NanoHTTPD.safeClose(p0);
        return;
    }

    static synthetic fi.iki.elonen.NanoHTTPD$TempFileManagerFactory access$100(fi.iki.elonen.NanoHTTPD p0)
    {
        return p0.tempFileManagerFactory;
    }

    static synthetic java.util.logging.Logger access$200()
    {
        return fi.iki.elonen.NanoHTTPD.LOG;
    }

    static synthetic java.util.regex.Pattern access$300()
    {
        return fi.iki.elonen.NanoHTTPD.CONTENT_DISPOSITION_PATTERN;
    }

    static synthetic java.util.regex.Pattern access$400()
    {
        return fi.iki.elonen.NanoHTTPD.CONTENT_DISPOSITION_ATTRIBUTE_PATTERN;
    }

    static synthetic java.util.regex.Pattern access$500()
    {
        return fi.iki.elonen.NanoHTTPD.CONTENT_TYPE_PATTERN;
    }

    static synthetic String access$700(fi.iki.elonen.NanoHTTPD p0)
    {
        return p0.hostname;
    }

    static synthetic int access$800(fi.iki.elonen.NanoHTTPD p0)
    {
        return p0.myPort;
    }

    static synthetic java.net.ServerSocket access$900(fi.iki.elonen.NanoHTTPD p0)
    {
        return p0.myServerSocket;
    }

    protected static java.util.Map decodeParameters(String p5)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        if (p5 != 0) {
            java.util.StringTokenizer v1_1 = new java.util.StringTokenizer(p5, "&");
            while (v1_1.hasMoreTokens()) {
                String v3_0;
                int v5_1 = v1_1.nextToken();
                java.util.List v2_1 = v5_1.indexOf(61);
                if (v2_1 < null) {
                    v3_0 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1);
                } else {
                    v3_0 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1.substring(0, v2_1));
                }
                String v3_3 = v3_0.trim();
                if (!v0_1.containsKey(v3_3)) {
                    v0_1.put(v3_3, new java.util.ArrayList());
                }
                int v5_2;
                if (v2_1 < null) {
                    v5_2 = 0;
                } else {
                    v5_2 = fi.iki.elonen.NanoHTTPD.decodePercent(v5_1.substring((v2_1 + 1)));
                }
                if (v5_2 != 0) {
                    ((java.util.List) v0_1.get(v3_3)).add(v5_2);
                }
            }
        }
        return v0_1;
    }

    protected static java.util.Map decodeParameters(java.util.Map p1)
    {
        return fi.iki.elonen.NanoHTTPD.decodeParameters(((String) p1.get("NanoHttpd.QUERY_STRING")));
    }

    protected static String decodePercent(String p3)
    {
        try {
            return java.net.URLDecoder.decode(p3, "UTF8");
        } catch (int v3_2) {
            fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.WARNING, "Encoding not supported, ignored", v3_2);
            return 0;
        }
    }

    public static String getMimeTypeForFile(String p2)
    {
        String v2_3;
        int v0_1 = p2.lastIndexOf(46);
        if (v0_1 < 0) {
            v2_3 = 0;
        } else {
            v2_3 = ((String) fi.iki.elonen.NanoHTTPD.mimeTypes().get(p2.substring((v0_1 + 1)).toLowerCase()));
        }
        if (v2_3 == null) {
            v2_3 = "application/octet-stream";
        }
        return v2_3;
    }

    private static void loadMimeTypes(java.util.Map p9, String p10)
    {
        try {
            java.util.logging.Level v0_3 = fi.iki.elonen.NanoHTTPD.getClassLoader().getResources(p10);
        } catch (java.io.IOException) {
            fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.INFO, new StringBuilder("no mime types available at ").append(p10).toString());
            return;
        }
        while (v0_3.hasMoreElements()) {
            String v1_0 = ((java.net.URL) v0_3.nextElement());
            java.util.Properties v2_1 = new java.util.Properties();
            try {
                java.io.InputStream v3 = v1_0.openStream();
                v2_1.load(v3);
            } catch (java.io.IOException v4) {
                fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.SEVERE, new StringBuilder().append("could not load mimetypes from ").append(v1_0).toString(), v4);
            } catch (Throwable v9_1) {
                fi.iki.elonen.NanoHTTPD.safeClose(v3);
                throw v9_1;
            }
            fi.iki.elonen.NanoHTTPD.safeClose(v3);
            p9.putAll(v2_1);
        }
        return;
    }

    public static javax.net.ssl.SSLServerSocketFactory makeSSLSocketFactory(String p3, char[] p4)
    {
        try {
            StringBuilder v1_3 = java.security.KeyStore.getInstance(java.security.KeyStore.getDefaultType());
            java.io.InputStream v2_1 = fi.iki.elonen.NanoHTTPD.getResourceAsStream(p3);
        } catch (String v3_6) {
            throw new java.io.IOException(v3_6.getMessage());
        }
        if (v2_1 == null) {
            throw new java.io.IOException(new StringBuilder("Unable to load keystore from classpath: ").append(p3).toString());
        } else {
            v1_3.load(v2_1, p4);
            String v3_4 = javax.net.ssl.KeyManagerFactory.getInstance(javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm());
            v3_4.init(v1_3, p4);
            return fi.iki.elonen.NanoHTTPD.makeSSLSocketFactory(v1_3, v3_4);
        }
    }

    public static javax.net.ssl.SSLServerSocketFactory makeSSLSocketFactory(java.security.KeyStore p0, javax.net.ssl.KeyManagerFactory p1)
    {
        try {
            return fi.iki.elonen.NanoHTTPD.makeSSLSocketFactory(p0, p1.getKeyManagers());
        } catch (String v0_2) {
            throw new java.io.IOException(v0_2.getMessage());
        }
    }

    public static javax.net.ssl.SSLServerSocketFactory makeSSLSocketFactory(java.security.KeyStore p2, javax.net.ssl.KeyManager[] p3)
    {
        try {
            javax.net.ssl.TrustManager[] v0_1 = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
            v0_1.init(p2);
            String v2_5 = javax.net.ssl.SSLContext.getInstance("TLS");
            v2_5.init(p3, v0_1.getTrustManagers(), 0);
            return v2_5.getServerSocketFactory();
        } catch (String v2_2) {
            throw new java.io.IOException(v2_2.getMessage());
        }
    }

    public static java.util.Map mimeTypes()
    {
        if (fi.iki.elonen.NanoHTTPD.MIME_TYPES == null) {
            java.util.logging.Logger v0_6 = new java.util.HashMap();
            fi.iki.elonen.NanoHTTPD.MIME_TYPES = v0_6;
            fi.iki.elonen.NanoHTTPD.loadMimeTypes(v0_6, "META-INF/nanohttpd/default-mimetypes.properties");
            fi.iki.elonen.NanoHTTPD.loadMimeTypes(fi.iki.elonen.NanoHTTPD.MIME_TYPES, "META-INF/nanohttpd/mimetypes.properties");
            if (fi.iki.elonen.NanoHTTPD.MIME_TYPES.isEmpty()) {
                fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return fi.iki.elonen.NanoHTTPD.MIME_TYPES;
    }

    public static fi.iki.elonen.NanoHTTPD$Response newChunkedResponse(fi.iki.elonen.NanoHTTPD$Response$IStatus p6, String p7, java.io.InputStream p8)
    {
        return new fi.iki.elonen.NanoHTTPD$Response(p6, p7, p8, -1);
    }

    public static fi.iki.elonen.NanoHTTPD$Response newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$IStatus p6, String p7, java.io.InputStream p8, long p9)
    {
        return new fi.iki.elonen.NanoHTTPD$Response(p6, p7, p8, p9);
    }

    public static fi.iki.elonen.NanoHTTPD$Response newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$IStatus p4, String p5, String p6)
    {
        java.io.ByteArrayInputStream v0_1 = new fi.iki.elonen.NanoHTTPD$ContentType(p5);
        if (p6 != null) {
            try {
                if (java.nio.charset.Charset.forName(v0_1.getEncoding()).newEncoder().canEncode(p6)) {
                    int v5_3 = p6.getBytes(v0_1.getEncoding());
                } else {
                    v0_1 = v0_1.tryUTF8();
                }
            } catch (int v5_2) {
                fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.SEVERE, "encoding problem, responding nothing", v5_2);
                v5_3 = new byte[0];
            }
            return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(p4, v0_1.getContentTypeHeader(), new java.io.ByteArrayInputStream(v5_3), ((long) v5_3.length));
        } else {
            java.io.ByteArrayInputStream v0_4 = new byte[0];
            return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(p4, p5, new java.io.ByteArrayInputStream(v0_4), 0);
        }
    }

    public static fi.iki.elonen.NanoHTTPD$Response newFixedLengthResponse(String p2)
    {
        return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.OK, "text/html", p2);
    }

    private static final void safeClose(Object p3)
    {
        if (p3 != null) {
            try {
                if (!(p3 instanceof java.io.Closeable)) {
                    if (!(p3 instanceof java.net.Socket)) {
                        if (!(p3 instanceof java.net.ServerSocket)) {
                            throw new IllegalArgumentException("Unknown object to close");
                        } else {
                            ((java.net.ServerSocket) p3).close();
                            return;
                        }
                    } else {
                        ((java.net.Socket) p3).close();
                        return;
                    }
                } else {
                    ((java.io.Closeable) p3).close();
                    return;
                }
            } catch (IllegalArgumentException v3_4) {
                fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.SEVERE, "Could not close", v3_4);
            }
        }
        return;
    }

    public declared_synchronized void closeAllConnections()
    {
        this.stop();
        return;
    }

    protected fi.iki.elonen.NanoHTTPD$ClientHandler createClientHandler(java.net.Socket p2, java.io.InputStream p3)
    {
        return new fi.iki.elonen.NanoHTTPD$ClientHandler(this, p3, p2);
    }

    protected fi.iki.elonen.NanoHTTPD$ServerRunnable createServerRunnable(int p2)
    {
        return new fi.iki.elonen.NanoHTTPD$ServerRunnable(this, p2);
    }

    public String getHostname()
    {
        return this.hostname;
    }

    public final int getListeningPort()
    {
        if (this.myServerSocket != null) {
            return this.myServerSocket.getLocalPort();
        } else {
            return -1;
        }
    }

    public fi.iki.elonen.NanoHTTPD$ServerSocketFactory getServerSocketFactory()
    {
        return this.serverSocketFactory;
    }

    public fi.iki.elonen.NanoHTTPD$TempFileManagerFactory getTempFileManagerFactory()
    {
        return this.tempFileManagerFactory;
    }

    public final boolean isAlive()
    {
        if ((!this.wasStarted()) || ((this.myServerSocket.isClosed()) || (!this.myThread.isAlive()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public void makeSecure(javax.net.ssl.SSLServerSocketFactory p2, String[] p3)
    {
        this.serverSocketFactory = new fi.iki.elonen.NanoHTTPD$SecureServerSocketFactory(p2, p3);
        return;
    }

    public fi.iki.elonen.NanoHTTPD$Response serve(fi.iki.elonen.NanoHTTPD$IHTTPSession p9)
    {
        java.util.HashMap v7_1 = new java.util.HashMap();
        fi.iki.elonen.NanoHTTPD$Method v4 = p9.getMethod();
        if ((fi.iki.elonen.NanoHTTPD$Method.PUT.equals(v4)) || (fi.iki.elonen.NanoHTTPD$Method.POST.equals(v4))) {
            try {
                p9.parseBody(v7_1);
            } catch (fi.iki.elonen.NanoHTTPD$Response$Status v0_3) {
                return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.INTERNAL_ERROR, "text/plain", new StringBuilder("SERVER INTERNAL ERROR: IOException: ").append(v0_3.getMessage()).toString());
            } catch (fi.iki.elonen.NanoHTTPD$Response$Status v0_1) {
                fi.iki.elonen.NanoHTTPD$Response v9_1 = v0_1;
                return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(v9_1.getStatus(), "text/plain", v9_1.getMessage());
            }
        }
        java.util.Map v6 = p9.getParms();
        v6.put("NanoHttpd.QUERY_STRING", p9.getQueryParameterString());
        return this.serve(p9.getUri(), v4, p9.getHeaders(), v6, v7_1);
    }

    public fi.iki.elonen.NanoHTTPD$Response serve(String p1, fi.iki.elonen.NanoHTTPD$Method p2, java.util.Map p3, java.util.Map p4, java.util.Map p5)
    {
        return fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(fi.iki.elonen.NanoHTTPD$Response$Status.NOT_FOUND, "text/plain", "Not Found");
    }

    public void setAsyncRunner(fi.iki.elonen.NanoHTTPD$AsyncRunner p1)
    {
        this.asyncRunner = p1;
        return;
    }

    public void setServerSocketFactory(fi.iki.elonen.NanoHTTPD$ServerSocketFactory p1)
    {
        this.serverSocketFactory = p1;
        return;
    }

    public void setTempFileManagerFactory(fi.iki.elonen.NanoHTTPD$TempFileManagerFactory p1)
    {
        this.tempFileManagerFactory = p1;
        return;
    }

    public void start()
    {
        this.start(5000);
        return;
    }

    public void start(int p2)
    {
        this.start(p2, 1);
        return;
    }

    public void start(int p3, boolean p4)
    {
        this.myServerSocket = this.getServerSocketFactory().create();
        this.myServerSocket.setReuseAddress(1);
        java.io.IOException v3_2 = this.createServerRunnable(p3);
        long v0_2 = new Thread(v3_2);
        this.myThread = v0_2;
        v0_2.setDaemon(p4);
        this.myThread.setName("NanoHttpd Main Listener");
        this.myThread.start();
        while ((!fi.iki.elonen.NanoHTTPD$ServerRunnable.access$1100(v3_2)) && (fi.iki.elonen.NanoHTTPD$ServerRunnable.access$1200(v3_2) == null)) {
            Thread.sleep(10);
        }
        if (fi.iki.elonen.NanoHTTPD$ServerRunnable.access$1200(v3_2) != null) {
            throw fi.iki.elonen.NanoHTTPD$ServerRunnable.access$1200(v3_2);
        } else {
            return;
        }
    }

    public void stop()
    {
        try {
            fi.iki.elonen.NanoHTTPD.safeClose(this.myServerSocket);
            this.asyncRunner.closeAll();
            Exception v0_2 = this.myThread;
        } catch (Exception v0_3) {
            fi.iki.elonen.NanoHTTPD.LOG.log(java.util.logging.Level.SEVERE, "Could not stop all connections", v0_3);
            return;
        }
        if (v0_2 != null) {
            v0_2.join();
        }
        return;
    }

    protected boolean useGzipWhenAccepted(fi.iki.elonen.NanoHTTPD$Response p3)
    {
        if ((p3.getMimeType() == null) || ((!p3.getMimeType().toLowerCase().contains("text/")) && (!p3.getMimeType().toLowerCase().contains("/json")))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean wasStarted()
    {
        if ((this.myServerSocket == null) || (this.myThread == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
