package fi.iki.elonen;
 class NanoHTTPD$Response$ChunkedOutputStream extends java.io.FilterOutputStream {

    public NanoHTTPD$Response$ChunkedOutputStream(java.io.OutputStream p1)
    {
        super(p1);
        return;
    }

    public void finish()
    {
        this.out.write("0\r\n\r\n".getBytes());
        return;
    }

    public void write(int p4)
    {
        byte[] v1 = new byte[1];
        v1[0] = ((byte) p4);
        this.write(v1, 0, 1);
        return;
    }

    public void write(byte[] p3)
    {
        this.write(p3, 0, p3.length);
        return;
    }

    public void write(byte[] p4, int p5, int p6)
    {
        if (p6 != 0) {
            this.out.write(String.format("%x\r\n", new Object[] {Integer.valueOf(p6)})).getBytes());
            this.out.write(p4, p5, p6);
            this.out.write("\r\n".getBytes());
            return;
        } else {
            return;
        }
    }
}
